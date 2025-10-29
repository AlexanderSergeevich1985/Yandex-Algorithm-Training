package com.soaesps.core.y1week;

import java.io.*;
import java.util.*;

class ContestSelection {
    public static class MutableInt {
        private final int value;
        private int frequency = 1;
        private int numUsed;
        public MutableInt(int value) {
            this.value = value;
        }
        public void increment() {
            ++frequency;
        }
        public void decrement() {
            ++numUsed;
            --frequency;
        }
        @Override
        public int hashCode() {
            return value;
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof MutableInt other)) return false;
            if (this.value == other.value) {
                other.increment();
                return true;
            }
            return false;
        }
    }
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String[] values = reader.readLine().split(" ");
            int n = Integer.parseInt(values[0]);
            int k = Integer.parseInt(values[1]);
            Set<MutableInt> ut = new HashSet<>();
            StringTokenizer tokenizer = new StringTokenizer(reader.readLine(), " ");
            for (int i = 0; i < n; ++i) {
                ut.add(new MutableInt(Integer.parseInt(tokenizer.nextToken())));
            }
            TreeSet<MutableInt> uts = new TreeSet<>((v1, v2) -> {
                if (v1.numUsed == v2.numUsed) {
                    return Integer.compare(v1.value, v2.value);
                }
                return Integer.compare(v1.numUsed, v2.numUsed);
            });
            uts.addAll(ut);
            StringBuilder sb = new StringBuilder();
            while (k > 0) {
                MutableInt value = uts.pollFirst();
                assert value != null;
                value.decrement();
                sb.append(value.value).append(" ");
                if (value.frequency > 0) {
                    uts.add(value);
                }
                --k;
            }
            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {
                writer.write(sb.toString());
            }
        }
    }
}

record Task4() {
    public static final String t = """
            Вася составляет отборочный контест на стажировку. Сотрудники компании подготовили n n задач, для каждой из задач определена тема, к которой она относится. Отборочный контест состоит ровно из k k задач. Помогите Васе выбрать k k задач из n n так, чтобы они покрывали как можно больше различных тем. Формат ввода В первой строке вводится два целых числа n , k n,k ( 1 ≤ k ≤ n ≤ 100 000 1≤k≤n≤100000) — количество задач, придуманных сотрудниками, и количество задач в контесте. В следующей строке записано n n чисел a i a i ​ ( 1 ≤ a i ≤ 1 0 9 1≤a i ​ ≤10 9 ) — тема, к которой относится задача с номером i i. Формат вывода Выведите ровно k k целых чисел через пробел — темы задач, которые нужно взять в контест. Если правильных ответов несколько — выведите любой из них.
            """;
}