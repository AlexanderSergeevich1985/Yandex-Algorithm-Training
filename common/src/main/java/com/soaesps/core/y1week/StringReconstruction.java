package com.soaesps.core.y1week;

import java.io.*;
import java.util.*;

class StringReconstruction {
    public interface IndexI {
        void add(int index);
        int next();
    }
    private static abstract class QueueIndex implements IndexI {
        protected final String value;
        protected Queue<Integer> indexes;
        public QueueIndex(String value) {
            this.value = value;
        }
        @Override
        public void add(int index) {
            this.indexes.add(index);
        }
        @Override
        public int next() {
            Integer result = indexes.poll();
            return result != null ? result : -1;
        }
        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
    }
    public static class IndexesForStore extends QueueIndex {
        public IndexesForStore(String value, int index) {
            super(value);
            this.indexes = new LinkedList<>();
            this.add(index);
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof IndexesForStore other)) return false;
            if (this.value.equals(other.value)) {
                other.add(this.next());
                this.indexes = other.indexes;
                return true;
            }
            return false;
        }
    }
    public static class IndxsForLoad extends QueueIndex {
        public IndxsForLoad(String value) {
            super(value);
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof IndexesForStore other)) return false;
            if (this.value.equals(other.value)) {
                this.indexes = other.indexes;
                return true;
            }
            return false;
        }
    }
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String[] values = reader.readLine().split(" ");
            int n = Integer.parseInt(values[0]);
            int m = Integer.parseInt(values[1]);
            int step = n / m;
            String strValue = reader.readLine();
            HashSet<IndexesForStore> setStr = new HashSet<>(m+1);
            for (int i = 0; i < m; ++i) {
                IndexesForStore nv = new IndexesForStore(strValue.substring(i*step, (i+1)*step), i);
                setStr.add(nv);
            }
            int[] result = new int[m];
            for (int i = 0; i < m; ++i) {
                IndxsForLoad ifl = new IndxsForLoad(reader.readLine());
                setStr.contains(ifl);
                result[ifl.next()] = i+1;
            }
            StringBuilder sb = new StringBuilder();
            for (int index: result) {
                sb.append(index).append(" ");
            }
            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {
                writer.write(sb.toString());
            }
        }
    }
}