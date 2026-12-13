package dev.morling.onebrc;

import java.io.*;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import dev.morling.onebrc.CalculateAverage_sharxtx.Measurements;

public class CalculateAverage_sharxtx {

    static class Measurements {
        double min = Integer.MAX_VALUE, max = Integer.MIN_VALUE, sum = 0;
        int count = 0;

        @Override
        public String toString() {
            return round(min) / 10 + "/" + round((sum / count) / 10) + "/" + round(max) / 10;
        }

        private Double round(double value) {
            return Math.round(value * 10.0) / 10.0;
        }

    }

    public static void main(String[] args) {

        String filePath = args.length > 0 ? args[0] : "./measurements.txt";

        Map<String, Measurements> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] entries = line.split(";");
                double temp = Double.parseDouble(entries[1]) * 10;

                Measurements m = map.get(entries[0]);

                if (m == null) {
                    m = new Measurements();
                    map.put(entries[0], m);
                }

                m.sum += temp;
                m.count += 1;
                m.min = Math.min(m.min, temp);
                m.max = Math.max(m.max, temp);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println(new TreeMap<>(map));
    }
}

