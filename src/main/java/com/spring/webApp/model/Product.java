package com.spring.webApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;

@Component
@Entity
public class Product {
    @Id
    private int prodId;
    private String prodName;
    private int price;

    public Product(){}
    public int getPrice(){
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public int getProdId() {
        return prodId;
    }
    public void setProdId(int prodId){
        this.prodId=prodId;
    }
    public String getProdName(){
        return prodName;
    }
    public void setProdName(String prodName){
        this.prodName = prodName;
    }
}
