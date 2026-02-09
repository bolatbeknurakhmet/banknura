package kz.bank.domain;

import java.util.Objects;

public abstract class Person { // Abstraction
    protected Long id;
    protected String fullName;
    protected String phone;

    protected Person(Long id, String fullName, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override public String toString() {
        return "Person{id=" + id + ", fullName='" + fullName + "', phone='" + phone + "'}";
    }
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person person)) return false;
        return Objects.equals(id, person.id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
}
