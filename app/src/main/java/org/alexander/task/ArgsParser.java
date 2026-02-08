package org.alexander.task;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArgsParser {
    private String outputIntName = "integers.txt";
    private String outputStringName = "strings.txt";
    private String outputFloatName = "floats.txt";
    private String outputPath = ".";
    private String prefix = "";
    private boolean append = false;
    private boolean shortStat = false;
    private boolean fullStat = false;
    private List<String> txtList = new ArrayList<>();

    public String getOutputIntName() {
        return outputIntName;
    }

    public String getOutputStringName() {
        return outputStringName;
    }

    public String getOutputFloatName() {
        return outputFloatName;
    }

    public String getOutputPath() {
        return outputPath;
    }

    public String getPrefix() {
        return prefix;
    }

    public boolean isAppend() {
        return append;
    }

    public boolean isShortStat() {
        return shortStat;
    }

    public boolean isFullStat() {
        return fullStat;
    }

    public List<String> getTxtList() {
        return txtList;
    }

    public void parse(String[] args) {
        for (String arg : args) {
            if (arg.endsWith(".txt")) {
                txtList.add(arg);
            } else {
                switch (arg) {
                    case "-p":
                        prefix = Arrays.asList(args).get(Arrays.asList(args).indexOf("-p") + 1);
                        break;
                    case "-o":
                        outputPath = Arrays.asList(args).get(Arrays.asList(args).indexOf("-o") + 1);
                        break;
                    case "-a":
                        append = true;
                        break;
                    case "-s":
                        shortStat = true;
                        break;
                    case "-f":
                        fullStat = true;
                        break;
                }
            }
        }
    }
}
