package com.soaesps.core.y1week;

import java.io.*;
import java.util.*;

class TicTacToeChecker {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String[] values = reader.readLine().split(" ");
            int n = Integer.parseInt(values[0]);
            int m = Integer.parseInt(values[1]);
            HashMap<Integer, char[]> board = new HashMap<>(5);
            for (int i = 0; i < n; ++i) {
                int maxix = 0;
                int maxiy = 0;
                String line = reader.readLine();
                char[] row = new char[m];
                for (int j = 0; j < m; ++j) {
                    char symbol = line.charAt(j);
                    row[j] = symbol;
                    switch (symbol) {
                        case 'X':
                            ++maxix;
                            maxiy = 0;
                            break;
                        case 'O':
                            ++maxiy;
                            maxix = 0;
                            break;
                        default:
                            maxix = 0;
                            maxiy = 0;
                            continue;
                    }
                    if (maxix == 5 || maxiy == 5) {
                        print("Yes");
                        return;
                    }
                    if (i > 3) {
                        if (board.get(i-1)[j] == symbol && board.get(i-2)[j] == symbol
                                && board.get(i-3)[j] == symbol && board.get(i-4)[j] == symbol) {
                            print("Yes");
                            return;
                        }
                        if (j > 3) {
                            if (board.get(i-1)[j-1] == symbol && board.get(i-2)[j-2] == symbol
                                    && board.get(i-3)[j-3] == symbol && board.get(i-4)[j-4] == symbol) {
                                print("Yes");
                                return;
                            }
                        }
                        if (j < m-4) {
                            if (board.get(i-1)[j+1] == symbol && board.get(i-2)[j+2] == symbol
                                    && board.get(i-3)[j+3] == symbol && board.get(i-4)[j+4] == symbol) {
                                print("Yes");
                                return;
                            }
                        }
                    }
                }
                board.remove(i-4);
                board.put(i, row);
            }
            print("No");
        }
    }
    private static void print(String value) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {
            writer.write(value);
        }
    }
}