package kz.bank;

import io.javalin.Javalin;
import kz.bank.config.DbConfig;
import kz.bank.controller.BankController;
import kz.bank.repository.AccountRepository;
import kz.bank.repository.CustomerRepository;
import kz.bank.repository.jdbc.JdbcAccountRepository;
import kz.bank.repository.jdbc.JdbcCustomerRepository;
import kz.bank.service.BankService;
import kz.bank.service.BankServiceImpl;
import kz.bank.service.DataPool;

public class App {

    public static void main(String[] args) {

        DbConfig db = new DbConfig(
                "jdbc:postgresql://localhost:5432/bankdb",
                "postgres",
                "2007"
        );

        CustomerRepository customerRepo = new JdbcCustomerRepository(db);
        AccountRepository accountRepo = new JdbcAccountRepository(db);
        DataPool pool = new DataPool();

        BankService service = new BankServiceImpl(customerRepo, accountRepo, pool);

        Javalin app = Javalin.create().start(7070);
        BankController.register(app, service);

        System.out.println("API running on http://localhost:7070");
    }
}
