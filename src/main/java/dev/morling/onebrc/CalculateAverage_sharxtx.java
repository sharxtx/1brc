package dev.morling.onebrc;

import java.io.*;
import java.nio.file.Path;
import java.util.Map;
import java.util.TreeMap;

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

        Map<String, Measurements> map = new TreeMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] entires = line.split(";");

                if (!map.containsKey(entires[0])) {
                    map.put(entires[0], new Measurements());
                }

                map.get(entires[0]).sum += Double.parseDouble(entires[1]) * 10;
                map.get(entires[0]).count += 1;
                map.get(entires[0]).min = Math.min(map.get(entires[0]).min, Double.parseDouble(entires[1]) * 10);
                map.get(entires[0]).max = Math.max(map.get(entires[0]).max, Double.parseDouble(entires[1]) * 10);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println(map);
    }
}

