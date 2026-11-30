package org.slf4j.helpers;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes10.dex */
public class Reporter {
    public static final String SLF4J_INTERNAL_REPORT_STREAM_KEY = "slf4j.internal.report.stream";
    public static final String SLF4J_INTERNAL_VERBOSITY_KEY = "slf4j.internal.verbosity";
    private static final String[] SYSOUT_KEYS = {"System.out", "stdout", "sysout"};
    private static final TargetChoice TARGET_CHOICE = getTargetChoice();
    private static final Level INTERNAL_VERBOSITY = initVerbosity();

    private enum Level {
        DEBUG(0),
        INFO(1),
        WARN(2),
        ERROR(3);

        int levelInt;

        Level(int i) {
            this.levelInt = i;
        }

        private int getLevelInt() {
            return this.levelInt;
        }
    }

    private enum TargetChoice {
        Stderr,
        Stdout
    }

    static boolean a(Level level) {
        return level.levelInt >= INTERNAL_VERBOSITY.levelInt;
    }

    public static void debug(String str) {
        if (a(Level.DEBUG)) {
            getTarget().println("SLF4J(D): " + str);
        }
    }

    public static final void error(String str, Throwable th) {
        getTarget().println("SLF4J(E): " + str);
        getTarget().println("SLF4J(E): Reported exception:");
        th.printStackTrace(getTarget());
    }

    private static PrintStream getTarget() {
        return TARGET_CHOICE.ordinal() != 1 ? System.err : System.out;
    }

    private static TargetChoice getTargetChoice() {
        String property = System.getProperty(SLF4J_INTERNAL_REPORT_STREAM_KEY);
        if (property == null || property.isEmpty()) {
            return TargetChoice.Stderr;
        }
        for (String str : SYSOUT_KEYS) {
            if (str.equalsIgnoreCase(property)) {
                return TargetChoice.Stdout;
            }
        }
        return TargetChoice.Stderr;
    }

    public static void info(String str) {
        if (a(Level.INFO)) {
            getTarget().println("SLF4J(I): " + str);
        }
    }

    private static Level initVerbosity() {
        String property = System.getProperty(SLF4J_INTERNAL_VERBOSITY_KEY);
        if (property == null || property.isEmpty()) {
            return Level.INFO;
        }
        if (property.equalsIgnoreCase("DEBUG")) {
            return Level.DEBUG;
        }
        if (property.equalsIgnoreCase("ERROR")) {
            return Level.ERROR;
        }
        return property.equalsIgnoreCase("WARN") ? Level.WARN : Level.INFO;
    }

    public static final void warn(String str) {
        if (a(Level.WARN)) {
            getTarget().println("SLF4J(W): " + str);
        }
    }

    public static final void error(String str) {
        getTarget().println("SLF4J(E): " + str);
    }
}
