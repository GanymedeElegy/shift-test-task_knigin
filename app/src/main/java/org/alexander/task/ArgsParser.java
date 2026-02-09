package org.alexander.task;

import java.util.ArrayList;
import java.util.List;

public class ArgsParser {
    private final String outputIntName = "integers.txt";
    private final String outputStringName = "strings.txt";
    private final String outputFloatName = "floats.txt";
    private String outputPath = ".";
    private String prefix = "";
    private boolean append = false;
    private boolean shortStat = false;
    private boolean fullStat = false;
    private final List<String> txtList = new ArrayList<>();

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
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            if (arg.endsWith(".txt")) {
                txtList.add(arg);
            } else {
                switch (arg) {
                    case "-p":
                        if (i + 1 < args.length) {
                            prefix = args[i + 1];
                            i++;
                        }
                        break;
                    case "-o":
                        if (i + 1 < args.length) {
                            outputPath = args[i + 1];
                            i++;
                        }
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
                    default:
                        System.out.println("unknown command. need to add txt file to filter");
                        break;
                }
            }
        }
    }
}
