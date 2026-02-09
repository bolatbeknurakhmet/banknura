package kz.bank.repository.jdbc;

import kz.bank.config.DbConfig;
import kz.bank.domain.Customer;
import kz.bank.repository.CustomerRepository;

import java.sql.*;
import java.util.*;

public class JdbcCustomerRepository implements CustomerRepository {
    private final DbConfig db;

    public JdbcCustomerRepository(DbConfig db) { this.db = db; }

    @Override
    public Customer create(Customer c) {
        String sql = "insert into customers(full_name, phone) values(?, ?) returning id";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getFullName());
            ps.setString(2, c.getPhone());
            ResultSet rs = ps.executeQuery();
            rs.next();
            return new Customer(rs.getLong(1), c.getFullName(), c.getPhone());
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Optional<Customer> findById(Long id) {
        String sql = "select id, full_name, phone from customers where id=?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return Optional.empty();
            return Optional.of(new Customer(rs.getLong("id"), rs.getString("full_name"), rs.getString("phone")));
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Optional<Customer> findByPhone(String phone) {
        String sql = "select id, full_name, phone from customers where phone=?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, phone);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return Optional.empty();
            return Optional.of(new Customer(rs.getLong("id"), rs.getString("full_name"), rs.getString("phone")));
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public List<Customer> findAll() {
        String sql = "select id, full_name, phone from customers order by id";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            List<Customer> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Customer(rs.getLong("id"), rs.getString("full_name"), rs.getString("phone")));
            }
            return list;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Customer update(Customer c) {
        String sql = "update customers set full_name=?, phone=? where id=?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getFullName());
            ps.setString(2, c.getPhone());
            ps.setLong(3, c.getId());
            ps.executeUpdate();
            return c;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public void deleteById(Long id) {
        String sql = "delete from customers where id=?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
