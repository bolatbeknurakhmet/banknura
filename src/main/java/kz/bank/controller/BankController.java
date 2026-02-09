package kz.bank.controller;

import io.javalin.Javalin;
import kz.bank.dto.*;
import kz.bank.exception.*;
import kz.bank.service.BankService;

public class BankController {
    public static void register(Javalin app, BankService service) {

        app.exception(InvalidInputException.class, (e, ctx) -> ctx.status(400).json(new ApiError(e.getMessage())));
        app.exception(NotFoundException.class, (e, ctx) -> ctx.status(404).json(new ApiError(e.getMessage())));
        app.exception(InsufficientFundsException.class, (e, ctx) -> ctx.status(409).json(new ApiError(e.getMessage())));

        app.post("/api/customers", ctx -> {
            CreateCustomerRequest req = ctx.bodyAsClass(CreateCustomerRequest.class);
            ctx.json(service.createCustomer(req.fullName, req.phone));
        });

        app.get("/api/customers", ctx -> ctx.json(service.customers()));

        app.post("/api/accounts", ctx -> {
            CreateAccountRequest req = ctx.bodyAsClass(CreateAccountRequest.class);
            ctx.json(service.openAccount(req.customerId));
        });

        app.get("/api/customers/{id}/accounts", ctx -> {
            long id = Long.parseLong(ctx.pathParam("id"));
            ctx.json(service.accountsByCustomer(id));
        });

        app.post("/api/transfer", ctx -> {
            TransferRequest req = ctx.bodyAsClass(TransferRequest.class);
            service.transfer(req.fromIban, req.toIban, req.amount);
            ctx.json(new ApiOk("Transfer done"));
        });
    }

    public record ApiError(String error) {}
    public record ApiOk(String ok) {}
}
