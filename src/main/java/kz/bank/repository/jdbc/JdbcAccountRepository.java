package kz.bank.repository.jdbc;

import kz.bank.config.DbConfig;
import kz.bank.domain.BankAccount;
import kz.bank.repository.AccountRepository;

import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class JdbcAccountRepository implements AccountRepository {
    private final DbConfig db;

    public JdbcAccountRepository(DbConfig db) { this.db = db; }

    @Override
    public BankAccount create(BankAccount a) {
        String sql = "insert into accounts(customer_id, iban, balance, status) values(?, ?, ?, ?) returning id";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, a.getCustomerId());
            ps.setString(2, a.getIban());
            ps.setBigDecimal(3, a.getBalance());
            ps.setString(4, a.getStatus().name());
            ResultSet rs = ps.executeQuery();
            rs.next();
            return new BankAccount.Builder()
                    .id(rs.getLong(1))
                    .customerId(a.getCustomerId())
                    .iban(a.getIban())
                    .balance(a.getBalance())
                    .status(a.getStatus())
                    .build();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Optional<BankAccount> findById(Long id) {
        String sql = "select id, customer_id, iban, balance, status from accounts where id=?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return Optional.empty();
            return Optional.of(map(rs));
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Optional<BankAccount> findByIban(String iban) {
        String sql = "select id, customer_id, iban, balance, status from accounts where iban=?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, iban);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return Optional.empty();
            return Optional.of(map(rs));
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public List<BankAccount> findByCustomerId(Long customerId) {
        String sql = "select id, customer_id, iban, balance, status from accounts where customer_id=? order by id";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, customerId);
            ResultSet rs = ps.executeQuery();
            List<BankAccount> list = new ArrayList<>();
            while (rs.next()) list.add(map(rs));
            return list;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public List<BankAccount> findAll() {
        String sql = "select id, customer_id, iban, balance, status from accounts order by id";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            List<BankAccount> list = new ArrayList<>();
            while (rs.next()) list.add(map(rs));
            return list;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public BankAccount update(BankAccount a) {
        String sql = "update accounts set balance=?, status=? where id=?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBigDecimal(1, a.getBalance());
            ps.setString(2, a.getStatus().name());
            ps.setLong(3, a.getId());
            ps.executeUpdate();
            return a;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public void deleteById(Long id) {
        String sql = "delete from accounts where id=?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    private BankAccount map(ResultSet rs) throws SQLException {
        return new BankAccount.Builder()
                .id(rs.getLong("id"))
                .customerId(rs.getLong("customer_id"))
                .iban(rs.getString("iban"))
                .balance(rs.getBigDecimal("balance"))
                .status(BankAccount.Status.valueOf(rs.getString("status")))
                .build();
    }
}

