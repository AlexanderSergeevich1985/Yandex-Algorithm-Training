package com.soaesps.core.y1week;

import java.io.*;
import java.util.*;

public class Dictionary2 {
    static class Word {
        final String word;
        final int si;
        final int ei;
        Word prev;
        Word(String word, int si, int ei, Word prev) {
            this.word = word;
            this.si = si;
            this.ei = ei;
            this.prev = prev;
        }
    }
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line = reader.readLine();
            int n = Integer.parseInt(reader.readLine());
            LinkedHashSet<String> dict = new LinkedHashSet<>();
            for (int i = 0; i < n; ++i) {
                dict.add(reader.readLine());
            }
            LinkedList<Word> words = new LinkedList<>();
            findNextWordSet(dict, line, 0, null, words);
            Word word;
            while (((word = words.poll()) != null)) {
                if (word.ei == line.length()) {
                    print(getPhrase(word));
                    break;
                }
                findNextWordSet(dict, line, word.ei, word, words);
            }
        }
    }
    private static String getPhrase(Word word) {
        StringBuilder result = new StringBuilder(word.word);
        while (word.si > 0) {
            word = word.prev;
            result.insert(0, word.word + " ");
        }
        return result.toString();
    }
    private static void findNextWordSet(Set<String> dict, String str, int si, Word prev, LinkedList<Word> queue) {
        int length = Math.min(str.length() +1, 21);
        for (int ei = si+1; ei < length; ++ei) {
            String word = str.substring(si, ei);
            if (dict.contains(word)) {
                queue.offerLast(new Word(word, si, ei, prev));
            }
        }
    }
    private static void print(String value) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {
            writer.write(value);
        }
    }
}