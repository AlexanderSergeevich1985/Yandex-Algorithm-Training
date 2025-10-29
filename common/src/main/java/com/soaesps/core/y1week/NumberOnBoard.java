package com.soaesps.core.y1week;

import java.io.*;

class NumberOnBoard {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String[] values = reader.readLine().split(" ");
            int n = Integer.parseInt(values[0]);
            int k = Integer.parseInt(values[1]);
            if (n == 0 || k == 0) {
                print("" + n);
                return;
            }
            int last = n % 10;
            if (last == 0) {
                print("" + n);
                return;
            }
            if (last == 5) {
                print("" + (n + 5));
                return;
            }
            int num_cycles = 0;
            int rest_cycles = 0;
            if ((last & 1) == 1) {
                num_cycles = (k-1) >> 2;
                rest_cycles = (k-1) % 4;
            } else {
                num_cycles = k >> 2;
                rest_cycles = k % 4;
            }
            print("" + (n + 20L * num_cycles + getRest(rest_cycles, last)));
        }
    }
    private static int getRest(int rest, int value) {
        int result = 0;
        int[] values = {2, 4, 8, 6};
        int index = getStartIndx(value);
        if ((value & 1) == 1) {
            result += value;
        }
        while (rest > 0) {
            result += values[index];
            index = ++index > 3 ? 0 : index;
            --rest;
        }
        return result;
    }
    private static int getStartIndx(int value) {
        switch (value) {
            case 1, 2:
                return 0;
            case 3, 6:
                return 3;
            case 4, 7:
                return 1;
            case 8, 9:
                return 2;
        }
        return 0;
    }
    private static void print(String value) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {
            writer.write(value);
        }
    }
}