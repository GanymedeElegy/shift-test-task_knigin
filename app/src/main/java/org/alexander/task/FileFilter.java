package org.alexander.task;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileFilter {

    public void run(ArgsParser parser) {
        Statistics stat = new Statistics();
        BufferedReader readTxt = null;
        try (FileWriter writeInt = new FileWriter(parser.getOutputPath() + "/" + parser.getPrefix() + parser.getOutputIntName(), parser.isAppend());
             FileWriter writeString = new FileWriter(parser.getOutputPath() + "/" + parser.getPrefix() + parser.getOutputStringName(), parser.isAppend());
             FileWriter writeFloat = new FileWriter(parser.getOutputPath() + "/" + parser.getPrefix() + parser.getOutputFloatName(), parser.isAppend())) {
            for (String txt : parser.getTxtList()) {
                readTxt = new BufferedReader(new FileReader(txt));
                String values;
                while ((values = readTxt.readLine()) != null) {
                    Object result = TypeFilter.type(values);
                    if (result instanceof Integer) {
                        int i = (Integer) result;
                        writeInt.write(i + "\n");
                        stat.addInt(i);
                    } else if (result instanceof Long) {
                        long l = (Long) result;
                        writeInt.write(l + "\n");
                        stat.addLong(l);
                    } else if (result instanceof Double) {
                        double d = (Double) result;
                        writeFloat.write(d + "\n");
                        stat.addDouble(d);
                    } else if (result instanceof String) {
                        writeString.write(values + "\n");
                        stat.addString(values);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        } finally {
            try {
                if (readTxt != null) {
                    readTxt.close();
                }
            } catch (IOException e) {
                System.err.println("Ошибка закрытия файла: " + e.getMessage());
            }
        }
        if (parser.isFullStat()) {
            stat.fullStat(parser);
        } else if (parser.isShortStat()) {
            stat.shortStat(parser);
        }
    }
}
