package com.liftup.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Donation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false)
    private AppUser donor;
    @NotBlank private String category; // FOOD, CLOTHES, BOOKS, CASH
    @NotBlank private String description;
    @Min(1) private int quantity;
    private int matchedQty = 0;

    public Donation() {}
    public Donation(AppUser donor, String category, String description, int quantity){
        this.donor=donor;this.category=category;this.description=description;this.quantity=quantity;
    }
    public Long getId(){return id;}
    public AppUser getDonor(){return donor;}
    public void setDonor(AppUser d){this.donor=d;}
    public String getCategory(){return category;}
    public void setCategory(String c){this.category=c;}
    public String getDescription(){return description;}
    public void setDescription(String d){this.description=d;}
    public int getQuantity(){return quantity;}
    public void setQuantity(int q){this.quantity=q;}
    public int getMatchedQty(){return matchedQty;}
    public void setMatchedQty(int m){this.matchedQty=m;}
    public int getRemaining(){return Math.max(0, quantity - matchedQty);}    
}
