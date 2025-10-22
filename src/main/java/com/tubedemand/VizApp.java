package com.tubedemand;
import java.io.File;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class VizApp {
  public static void main(String[] args) throws Exception {
    Product p = new Product("TUBE-001","Steel tube","steel",1000,25.4);
    List<Order> orders = Arrays.asList(
      new Order("O1","ACME",p,120, LocalDate.parse("2025-10-01")),
      new Order("O2","ACME",p, 80, LocalDate.parse("2025-10-02"))
    );

    Map<String,Integer> bySku = DemandService.demandBySku(orders);
    ExportCsv.writeMapInt(bySku, new File("demand_by_sku.csv"));
    Charts.demandBySkuBar(bySku, new File("demand_by_sku.png"));
    System.out.println("OK → demand_by_sku.csv & demand_by_sku.png");
  }
}
