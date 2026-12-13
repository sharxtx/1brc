package dev.morling.onebrc;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class CalculateAverage_sharxtx {

    static class Measurements {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE, count = 0;
        long sum = 0;

        @Override
        public String toString() {
            return round(min) / 10 + "/" + round(((double) sum / count) / 10) + "/" + round(max) / 10;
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
                // String[] entries = line.split(";");
                int colonIdx = line.indexOf(";");
                String station = line.substring(0, colonIdx);
                int temp = parseTemp(line.substring(colonIdx+1));

                Measurements m = map.get(station);

                if (m == null) {
                    m = new Measurements();
                    map.put(station, m);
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

    private static int parseTemp(String temp) {
        int res = 0;
        boolean isNegative = false;

        for(char ch: temp.toCharArray()) {
            if(ch == '-') isNegative = true;
            else if(ch == '.') continue;
            else res = res * 10 + (ch - '0');
        }

        return isNegative ? res * -1 : res;
    }
}

