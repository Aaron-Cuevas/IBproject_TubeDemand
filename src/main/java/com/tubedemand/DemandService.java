package com.tubedemand;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public final class DemandService {
  public static Map<String,Integer> demandBySku(List<Order> orders){
    return orders.stream().collect(Collectors.groupingBy(
      o -> o.product().sku(),
      Collectors.summingInt(Order::quantity)
    ));
  }
  public static Map<LocalDate,Integer> dailyDemand(List<Order> orders){
    return orders.stream().collect(Collectors.groupingBy(
      Order::date, TreeMap::new, Collectors.summingInt(Order::quantity)
    ));
  }
}
