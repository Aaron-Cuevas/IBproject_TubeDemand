package com.tubedemand;
import java.time.LocalDate;
public class Order {
  private final String id, customer;
  private final Product product;
  private final int quantity;
  private final LocalDate date;
  public Order(String id, String customer, Product product, int quantity, LocalDate date){
    this.id=id; this.customer=customer; this.product=product; this.quantity=quantity; this.date=date;
  }
  public String id(){ return id; }
  public String customer(){ return customer; }
  public Product product(){ return product; }
  public int quantity(){ return quantity; }
  public LocalDate date(){ return date; }
}
