package org.alexander.task;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Statistics {
    private final List<Integer> intStatList = new ArrayList<>();
    private final List<String> stringStatList = new ArrayList<>();
    private final List<Double> doubleStatList = new ArrayList<>();
    private final List<Long> longStatList = new ArrayList<>();

    public void addInt(int i) {
        intStatList.add(i);
    }

    public void addString(String s) {
        stringStatList.add(s);
    }

    public void addDouble(double d) {
        doubleStatList.add(d);
    }

    public void addLong(long l) {
        longStatList.add(l);
    }

    public void shortStat(ArgsParser parser) {
        System.out.println("Количество int записанных в файл " + parser.getPrefix() + parser.getOutputIntName() + ":" + "\n" + (intStatList.size() + longStatList.size()));
        System.out.println("Количество string записанных в файл " + parser.getPrefix() + parser.getOutputStringName() + ":" + "\n" + stringStatList.size());
        System.out.println("Количество float записанных в файл " + parser.getPrefix() + parser.getOutputFloatName() + ":" + "\n" + doubleStatList.size());
    }

    public void fullStat(ArgsParser parser) {
        int maxInt = intStatList.stream()
                .max(Integer::compareTo)
                .orElse(0);
        int minInt = intStatList.stream()
                .min(Integer::compareTo)
                .orElse(0);
        int averageInt = (int) intStatList.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);

        long sumInteger = longStatList.stream()
                .mapToLong(Long::longValue)
                .sum() + intStatList.stream()
                .reduce(0, Integer::sum);
        ;
        long maxLong = longStatList.stream()
                .reduce(Long.MIN_VALUE, Long::max);
        long minLong = longStatList.stream()
                .reduce(Long.MAX_VALUE, Long::min);
        long averageLong = (long) longStatList.stream()
                .mapToLong(Long::longValue)
                .average()
                .orElse(0);

        long maxInteger;
        if (maxLong > maxInt) {
            maxInteger = maxLong;
        } else {
            maxInteger = maxInt;
        }

        long minInteger;
        if (minLong < minInt) {
            minInteger = minLong;
        } else {
            minInteger = minInt;
        }

        double averageInteger = (double) (averageLong + averageInt) / (longStatList.size() + intStatList.size());

        double sumFloat = doubleStatList.stream()
                .mapToDouble(Double::doubleValue)
                .sum();
        double maxFloat = doubleStatList.stream()
                .reduce(Double.MIN_VALUE, Double::max);
        double minFloat = doubleStatList.stream()
                .reduce(Double.MAX_VALUE, Double::min);
        double averageFloat = doubleStatList.stream()
                .mapToDouble(Double::doubleValue) // Преобразуем Float -> double
                .average()                       // Вычисляем среднее
                .orElse(0.0);

        String longestStr = stringStatList.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("Ничего не найдено. Возможно, список пуст");
        String shortestStr = stringStatList.stream()
                .min(Comparator.comparingInt(String::length))
                .orElse("Ничего не найдено. Возможно, список пуст");

        shortStat(parser);
        System.out.println("Integer" + "\n" + "int max = " + maxInteger + "\n" +
                "int min = " + minInteger + "\n" + "int sum = " + sumInteger + "\n" +
                "int average = " + averageInteger + "\n" + "-----------");
        System.out.println("Float" + "\n" + "float max = " + maxFloat + "\n" +
                "float min = " + minFloat + "\n" + "float sum = " + sumFloat +
                "\n" + "float average = " + averageFloat + "\n" + "-----------");
        System.out.println("String" + "\n" + "string max = " + longestStr +
                "(" + longestStr.length() + ")" + "\n" + "string min = " +
                shortestStr + "(" + shortestStr.length() + ")");
    }
}
