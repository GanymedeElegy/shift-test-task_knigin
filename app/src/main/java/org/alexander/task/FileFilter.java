package org.alexander.task;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileFilter {
    public void run(ArgsParser parser) {
        Statistics stat = new Statistics();
        FileWriter writeInt = null;
        FileWriter writeString = null;
        FileWriter writeFloat = null;

        try {
            for (String txt : parser.getTxtList()) {
                try (BufferedReader readTxt = new BufferedReader(new FileReader(txt))) {
                    String values;
                    while ((values = readTxt.readLine()) != null) {
                        Object result = TypeFilter.type(values);

                        if (result instanceof Integer || result instanceof Long) {
                            if (writeInt == null) {
                                writeInt = new FileWriter(parser.getOutputPath() + "/" + parser.getPrefix() + parser.getOutputIntName(), parser.isAppend());
                            }
                            if (result instanceof Integer) {
                                int i = (Integer) result;
                                writeInt.write(i + "\n");
                                stat.addInt(i);
                            } else {
                                long l = (Long) result;
                                writeInt.write(l + "\n");
                                stat.addLong(l);
                            }
                        } else if (result instanceof Double) {
                            if (writeFloat == null) {
                                writeFloat = new FileWriter(parser.getOutputPath() + "/" + parser.getPrefix() + parser.getOutputFloatName(), parser.isAppend());
                            }
                            double d = (Double) result;
                            writeFloat.write(d + "\n");
                            stat.addDouble(d);
                        } else if (result instanceof String) {
                            if (writeString == null) {
                                writeString = new FileWriter(parser.getOutputPath() + "/" + parser.getPrefix() + parser.getOutputStringName(), parser.isAppend());
                            }
                            writeString.write(values + "\n");
                            stat.addString(values);
                        }
                    }
                } catch (IOException e) {
                    System.err.println("Ошибка чтения файла " + txt + ": " + e.getMessage());
                }
            }
        } finally {
            try {
                if (writeInt != null) writeInt.close();
                if (writeFloat != null) writeFloat.close();
                if (writeString != null) writeString.close();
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
