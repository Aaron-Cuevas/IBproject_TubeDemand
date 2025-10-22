package com.tubedemand;
import org.knowm.xchart.BitmapEncoder;
import org.knowm.xchart.CategoryChart;
import org.knowm.xchart.CategoryChartBuilder;
import org.knowm.xchart.style.Styler;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class Charts {
  public static void demandBySkuBar(Map<String,Integer> bySku, File pngOut) throws Exception {
    List<String> keys = new ArrayList<>(bySku.keySet());
    Collections.sort(keys);
    List<Number> vals = new ArrayList<>();
    for (String k : keys) vals.add(bySku.get(k));

    CategoryChart chart = new CategoryChartBuilder()
        .width(900).height(480).title("Demand by SKU")
        .xAxisTitle("SKU").yAxisTitle("Units").build();
    chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNE);
    chart.addSeries("units", keys, vals);
    BitmapEncoder.saveBitmap(chart, pngOut.getAbsolutePath(), BitmapEncoder.BitmapFormat.PNG);
  }
}
