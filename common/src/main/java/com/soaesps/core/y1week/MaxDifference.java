package com.soaesps.core.y1week;

import java.io.*;
import java.util.*;

class MaxDifference {
    public static class Sums {
        private final int i;
        private final int sum;
        private final int question;
        private final int hasCode;
        public Sums(int i, int sum, int question) {
            this.i = i;
            this.sum = sum;
            this.question = question;
            this.hasCode = 31 * sum + 16 * question;
        }
        public int getFullSum() {
            return sum + question;
        }
        public int getFullDiff() {
            return sum - question;
        }
        @Override
        public int hashCode() {
            return hasCode;
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Sums other)) return false;
            return this.sum == other.sum && this.question == other.question;
        }
    }
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String[] parts = reader.readLine().split(" ");
            int n = Integer.parseInt(parts[0]);
            int m = Integer.parseInt(parts[1]);
            int[] columnValue = new int[m];
            int[] columnValueT = new int[m];
            boolean[][] table = new boolean[n][m];
            Sums maxRow = new Sums(-1, Integer.MIN_VALUE, Integer.MIN_VALUE);
            for (int i = 0; i < n; ++i) {
                int rowValue = 0;
                int rowValueT = 0;
                String line = reader.readLine();
                for (int j = 0; j < m; ++j) {
                    char symbol = line.charAt(j);
                    switch (symbol) {
                        case '+':
                            rowValue += 1;
                            columnValue[j] += 1;
                            break;
                        case '-':
                            rowValue -= 1;
                            columnValue[j] -= 1;
                            break;
                        default:
                            table[i][j] = true;
                            rowValueT += 1;
                            columnValueT[j] += 1;
                            break;
                    }
                }
                if (maxRow.getFullSum() < rowValue + rowValueT) {
                    maxRow = new Sums(i, rowValue, rowValueT);
                } else if (maxRow.getFullSum() == rowValue + rowValueT && maxRow.sum < rowValue) {
                    maxRow = new Sums(i, rowValue, rowValueT);
                }
            }
            TreeSet<Sums> columns = new TreeSet<>((v1, v2) -> {
                if (v1.getFullDiff() == v2.getFullDiff()) {
                    return Long.compare(v1.sum, v2.sum);
                }
                return Long.compare(v1.getFullDiff(), v2.getFullDiff());
            });
            for (int j = 0; j < m; ++j) {
                columns.add(new Sums(j, columnValue[j], columnValueT[j]));
            }
            Sums minColumn = columns.pollFirst();
            assert minColumn != null;
            int result = maxRow.getFullSum() - minColumn.getFullDiff();
            if (table[maxRow.i][minColumn.i]) {
                result -= 2;
            }
            print(String.valueOf(result));
        }
    }
    private static void print(String value) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {
            writer.write(value);
        }
    }
}