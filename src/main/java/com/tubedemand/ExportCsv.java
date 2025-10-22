package com.tubedemand;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public final class ExportCsv {
  public static void writeMapInt(Map<String,Integer> map, File out) throws IOException {
    try (PrintWriter w = new PrintWriter(new OutputStreamWriter(new FileOutputStream(out), StandardCharsets.UTF_8))) {
      w.println("key,value");
      for (Map.Entry<String,Integer> e : map.entrySet()) {
        w.println(e.getKey() + "," + e.getValue());
      }
    }
  }
}
