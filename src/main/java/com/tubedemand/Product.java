package com.tubedemand;
public class Product {
  private final String sku, description, material;
  private final double lengthMm, diameterMm;
  public Product(String sku, String description, String material, double lengthMm, double diameterMm){
    this.sku=sku; this.description=description; this.material=material;
    this.lengthMm=lengthMm; this.diameterMm=diameterMm;
  }
  public String sku(){ return sku; }
  public String description(){ return description; }
  public String material(){ return material; }
  public double lengthMm(){ return lengthMm; }
  public double diameterMm(){ return diameterMm; }
}
