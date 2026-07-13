package com.wellsfargo.counselor.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue
    private long portfolioId;

    @OneToOne
    @JoinColumn(name = "clientId", unique = true)
    private Client client;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal totalValue;

    @Column(nullable = false)
    private LocalDateTime lastUpdated;

    protected Portfolio() {
    }

    public Portfolio(Client client, BigDecimal totalValue, LocalDateTime lastUpdated) {
        this.client = client;
        this.totalValue = totalValue;
        this.lastUpdated = lastUpdated;
    }

    public long getPortfolioId() {
        return portfolioId;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
