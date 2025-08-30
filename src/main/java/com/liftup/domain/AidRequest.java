package com.liftup.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class AidRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false)
    private AppUser recipient;
    @NotBlank private String category;
    @NotBlank private String description;
    @Min(1) private int quantity;
    private int fulfilledQty = 0;

    public AidRequest() {}
    public AidRequest(AppUser r, String category, String description, int quantity){
        this.recipient=r;this.category=category;this.description=description;this.quantity=quantity;
    }
    public Long getId(){return id;}
    public AppUser getRecipient(){return recipient;}
    public void setRecipient(AppUser r){this.recipient=r;}
    public String getCategory(){return category;}
    public void setCategory(String c){this.category=c;}
    public String getDescription(){return description;}
    public void setDescription(String d){this.description=d;}
    public int getQuantity(){return quantity;}
    public void setQuantity(int q){this.quantity=q;}
    public int getFulfilledQty(){return fulfilledQty;}
    public void setFulfilledQty(int f){this.fulfilledQty=f;}
    public int getRemaining(){return Math.max(0, quantity - fulfilledQty);}    
}
