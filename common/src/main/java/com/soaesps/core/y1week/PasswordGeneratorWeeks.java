package com.soaesps.core.y1week;

import java.io.*;

class PasswordGeneratorWeeks {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String password = reader.readLine();
            long size = password.length();
            long totalPairs = (size * (size - 1)) >> 1;
            int[] frequencies = new int[26];
            for (int i = 0; i < size; ++i) {
                frequencies[password.charAt(i) - 'a']++;
            }
            for (long frequency: frequencies) {
                if (frequency > 1) {
                    totalPairs -= (frequency * (frequency - 1)) >> 1;
                }
            }
            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {
                writer.write(String.valueOf(1+totalPairs));
            }
        }
    }
}

record Task3() {
    public static final String t = """
            На работе у Васи требуют менять пароль каждую неделю, причём новый пароль не должен совпадать ни с одним из предыдущих. Любимый Васин пароль — это строка s s, состоящая из строчных английских букв. Этот пароль он использует первую неделю. Придумывать и запоминать новые пароли Васе лень. Поэтому он решил менять местами пару букв в исходном пароле s s и получать новый пароль. Определите, сколько недель Вася сможет генерировать новые пароли с учетом пароля s s на первой неделе. Формат ввода Вводится строка s s ( 1 ≤ ∣ s ∣ ≤ 1 0 5 1≤∣s∣≤10 5 ), состоящая из строчных английских букв — начальный пароль Васи. Формат вывода Выведите одно число — количество недель, в течение которых Вася сможет использовать исходный и измененные пароли.
            """;
}