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
        shortStat(parser);

        if (!intStatList.isEmpty() || !longStatList.isEmpty()) {
            List<Long> allIntegers = new ArrayList<>();
            intStatList.forEach(i -> allIntegers.add((long) i));
            allIntegers.addAll(longStatList);

            long maxInteger = allIntegers.stream().max(Long::compareTo).get();
            long minInteger = allIntegers.stream().min(Long::compareTo).get();
            long sumInteger = allIntegers.stream().mapToLong(Long::longValue).sum();
            double averageInteger = allIntegers.stream().mapToLong(Long::longValue).average().getAsDouble();
            System.out.println("Integer" + "\n" + "int max = " + maxInteger + "\n" +
                    "int min = " + minInteger + "\n" + "int sum = " + sumInteger + "\n" +
                    "int average = " + averageInteger + "\n" + "-----------");
        } else {
            System.out.println("no data for integers");
        }

        if (!doubleStatList.isEmpty()) {
            double sumFloat = doubleStatList.stream()
                    .mapToDouble(Double::doubleValue)
                    .sum();
            double maxFloat = doubleStatList.stream()
                    .reduce(Double.MIN_VALUE, Double::max);
            double minFloat = doubleStatList.stream()
                    .reduce(Double.MAX_VALUE, Double::min);
            double averageFloat = doubleStatList.stream()
                    .mapToDouble(Double::doubleValue)
                    .average()
                    .orElse(0.0);
            System.out.println("Float" + "\n" + "float max = " + maxFloat + "\n" +
                    "float min = " + minFloat + "\n" + "float sum = " + sumFloat +
                    "\n" + "float average = " + averageFloat + "\n" + "-----------");
        } else {
            System.out.println("no data for floats");
        }

        if (!stringStatList.isEmpty()) {
            String longestStr = stringStatList.stream()
                    .max(Comparator.comparingInt(String::length))
                    .orElse("no data for string");
            String shortestStr = stringStatList.stream()
                    .min(Comparator.comparingInt(String::length))
                    .orElse("no data for string");
            System.out.println("String" + "\n" + "string max = " + longestStr +
                    "(" + longestStr.length() + ")" + "\n" + "string min = " +
                    shortestStr + "(" + shortestStr.length() + ")");
        } else {
            System.out.println("no data for string");
        }
    }
}
