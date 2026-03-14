package com.portfolio.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "investments")
public class Investment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public Investment() {}


    private String    symbol;
    private int       quantity;
    private double    buyPrice;
    private LocalDate purchaseDate;

    public Long   getId()                         { return id; }

    public String getSymbol()                     { return symbol; }
    public void   setSymbol(String symbol)        { this.symbol = symbol; }

    public int    getQuantity()                   { return quantity; }
    public void   setQuantity(int quantity)       { this.quantity = quantity; }

    public double getBuyPrice()                   { return buyPrice; }
    public void   setBuyPrice(double buyPrice)    { this.buyPrice = buyPrice; }

    public LocalDate getPurchaseDate()            { return purchaseDate; }
    public void setPurchaseDate(LocalDate d)      { this.purchaseDate = d; }
}
