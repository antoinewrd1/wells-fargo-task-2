package com.wellsfargo.counselor.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Client {

    @Id
    @GeneratedValue
    private long clientId;

    @ManyToOne
    @JoinColumn(name = "advisorId")
    private FinancialAdvisor advisor;

    @Column(nullable = false)
    private String name;

    @Column(unique = true)
    private String email;

    @Column()
    private String phone;

    @Column()
    private String address;

    @Column()
    private LocalDate dateOnboarded;

    protected Client() {
    }

    public Client(FinancialAdvisor advisor, String name, String email, String phone,
                  String address, LocalDate dateOnboarded) {
        this.advisor = advisor;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.dateOnboarded = dateOnboarded;
    }

    public long getClientId() {
        return clientId;
    }

    public FinancialAdvisor getAdvisor() {
        return advisor;
    }

    public void setAdvisor(FinancialAdvisor advisor) {
        this.advisor = advisor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDateOnboarded() {
        return dateOnboarded;
    }

    public void setDateOnboarded(LocalDate dateOnboarded) {
        this.dateOnboarded = dateOnboarded;
    }
}
