package com.soaesps.core.y1week;

import java.io.*;
import java.util.*;
import java.math.*;

class VasyasShopping {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            StringTokenizer tokenizer = new StringTokenizer(reader.readLine(), " ");
            double a = Integer.parseInt(tokenizer.nextToken());
            double b = Integer.parseInt(tokenizer.nextToken());
            double c = Integer.parseInt(tokenizer.nextToken());
            int v0 = Integer.parseInt(tokenizer.nextToken());
            int v1 = Integer.parseInt(tokenizer.nextToken());
            int v2 = Integer.parseInt(tokenizer.nextToken());

            MathContext mc = MathContext.DECIMAL128;
            BigDecimal av0 = BigDecimal.valueOf(a).divide(BigDecimal.valueOf(v0), mc);
            BigDecimal bv0 = BigDecimal.valueOf(b).divide(BigDecimal.valueOf(v0), mc);
            BigDecimal cv0 = BigDecimal.valueOf(c).divide(BigDecimal.valueOf(v0), mc);
            BigDecimal av2 = BigDecimal.valueOf(a).divide(BigDecimal.valueOf(v2), mc);
            BigDecimal bv2 = BigDecimal.valueOf(b).divide(BigDecimal.valueOf(v2), mc);
            BigDecimal cv1 = BigDecimal.valueOf(c).divide(BigDecimal.valueOf(v1), mc);
            BigDecimal av1 = BigDecimal.valueOf(a).divide(BigDecimal.valueOf(v1), mc);
            BigDecimal bv1 = BigDecimal.valueOf(b).divide(BigDecimal.valueOf(v1), mc);

            double[] results = new double[7];
            results[0] = av0.add(cv1).add(bv2).doubleValue(); //timeACB
            results[1] = bv0.add(cv1).add(av2).doubleValue(); //timeBCA
            results[2] = av0.add(av2).add(cv0).add(cv1).doubleValue(); //timeACCA
            results[3] = bv0.add(bv2).add(cv0).add(cv1).doubleValue(); //timeBCCB
            results[4] = av0.add(av1).add(bv0).add(bv1).doubleValue(); //timeDropOff
            results[5] = av0.add(cv0).add(cv1).add(av1).add(av0).add(av1).doubleValue();
            results[6] = bv0.add(cv0).add(cv1).add(bv1).add(bv0).add(bv1).doubleValue();
            Arrays.sort(results);

            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {
                writer.write(String.format(Locale.US, "%.20f", results[0]));
            }
        }
    }
}

record Task2() {
public static final String t = """
        Мама отправила Васю купить продукты в супермаркете и забрать посылку из пункта выдачи Дорога от дома до супермаркета имеет длину a a метров, от дома до пункта выдачи — b b метров, а дорога от супермаркета до пункта выдачи — c c метров. Вася может ходить по этим дорогам в любом направлении. Скорость Васи зависит от того, несет ли он что-нибудь или идёт без груза. Если он не несет ни продукты, ни посылку, то его скорость равна v 0 v 0 ​ метров в минуту. Если он несет что-то одно, то его скорость равна v 1 v 1 ​ метров в минуту ( v 1 ≤ v 0 v 1 ​ ≤v 0 ​ ). Если он несет и продукты, и посылку, его скорость равна v 2 v 2 ​ метров в минуту ( v 2 ≤ v 1 v 2 ​ ≤v 1 ​ ). Вася может мгновенно купить продукты, получить посылку или занести имеющийся у него груз домой. Определите минимальное время, за которое Вася может сходить за продуктами и посылкой и вернуться домой. Формат ввода В единственной строке ввода записаны шесть целых чисел a a, b b, c c, v 0 v 0 ​ , v 1 v 1 ​ , v 2 v 2 ​ — длина дороги от дома до супермаркета, длина дороги от дома до пункта выдачи, длина дороги от супермаркета до пункта выдачи, скорость Васи без груза, скорость Васи с продуктами либо посылкой, скорость Васи с продуктами и посылкой ( 1 ≤ a , b , c ≤ 100 1≤a,b,c≤100; 1 ≤ v 2 ≤ v 1 ≤ v 0 ≤ 100 1≤v 2 ​ ≤v 1 ​ ≤v 0 ​ ≤100). Формат вывода В единственной строке выведите одно вещественное число — минимальное количество минут, которое потребуется Васе, чтобы сходить за продуктами и посылкой и вернуться домой. Абсолютная или относительная погрешность ответа не должна превышает 1 0 − 4 10 −4 .
        """;
}