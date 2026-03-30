package com.wellsfargo.counselor.entity;

import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Portfolio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long portfolioId; // Changed to Long wrapper
    
    @Column(nullable = false)
    private long clientId; // Keeping as long per your request, but Object reference is better

    @Column(nullable = false)
    private Date creationDate;

    // Inside Portfolio.java

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false) // This creates the FK column
    private Client client;


    

    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL)
    private List<Security> securities;

    public List<Security> getSecurities() {
        return securities;
    }

    public void setSecurities(List<Security> securities) {
        this.securities = securities;
    }


    // Update your Constructor
    public Portfolio(Client client, Date creationDate) {
        this.client = client;
        this.creationDate = creationDate;
    }

    // Getter and Setter
    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }


    // 1. REQUIRED: No-args constructor for JPA
    protected Portfolio() {}

    // 2. FIXED: Only one parameterized constructor
    public Portfolio(long clientId, Date creationDate) {
        this.clientId = clientId;
        this.creationDate = creationDate;
    }

    // Getters and Setters
    public Long getPortfolioId() {
        return portfolioId;
    }

    public long getClientId() {
        return clientId;
    }

    public void setClientId(long clientId) {
        this.clientId = clientId;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }
}
