package com.soaesps.core.y1week;

import java.io.*;

class Navigator {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String[] values = reader.readLine().split(" ");
            int x = Integer.parseInt(values[0]);
            int y = Integer.parseInt(values[1]);
            values = reader.readLine().split(" ");
            int f = Integer.parseInt(values[0]);
            int g = Integer.parseInt(values[1]);
            int deltaV = Math.abs(x - f);
            int deltaH = Math.abs(y - g);
            long totalSteps = deltaV + deltaH;
            if (totalSteps == 0) {
                print("0");
            } else {
                if (deltaV != 0 && deltaH != 0) {
                    print("" + (3*(totalSteps - 2) +1));
                } else {
                    print("" + (3L*(totalSteps - 1)));
                }
            }
        }
    }
    private static void print(String value) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {
            writer.write(value);
        }
    }
}