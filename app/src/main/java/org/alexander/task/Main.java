package org.alexander.task;

public class Main {
    public static void main(String[] args) {
        ArgsParser options = new ArgsParser();
        options.parse(args);
        FileFilter app = new FileFilter();
        app.run(options);

    }
}
