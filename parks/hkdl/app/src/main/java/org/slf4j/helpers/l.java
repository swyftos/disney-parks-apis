package org.slf4j.helpers;

import java.io.PrintStream;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class l {
    private static final String[] a = {"System.out", "stdout", "sysout"};
    private static final b b = e();
    private static final a c = g();

    private enum a {
        DEBUG(0),
        INFO(1),
        WARN(2),
        ERROR(3);

        int levelInt;

        a(int i) {
            this.levelInt = i;
        }

        private int getLevelInt() {
            return this.levelInt;
        }
    }

    private enum b {
        Stderr,
        Stdout
    }

    public static void a(String str) {
        if (h(a.DEBUG)) {
            d().println("SLF4J(D): " + str);
        }
    }

    public static final void b(String str) {
        d().println("SLF4J(E): " + str);
    }

    public static final void c(String str, Throwable th) {
        d().println("SLF4J(E): " + str);
        d().println("SLF4J(E): Reported exception:");
        th.printStackTrace(d());
    }

    private static PrintStream d() {
        return b.ordinal() != 1 ? System.err : System.out;
    }

    private static b e() {
        String property = System.getProperty("slf4j.internal.report.stream");
        if (property == null || property.isEmpty()) {
            return b.Stderr;
        }
        for (String str : a) {
            if (str.equalsIgnoreCase(property)) {
                return b.Stdout;
            }
        }
        return b.Stderr;
    }

    public static void f(String str) {
        if (h(a.INFO)) {
            d().println("SLF4J(I): " + str);
        }
    }

    private static a g() {
        String property = System.getProperty("slf4j.internal.verbosity");
        if (property == null || property.isEmpty()) {
            return a.INFO;
        }
        if (property.equalsIgnoreCase("DEBUG")) {
            return a.DEBUG;
        }
        if (property.equalsIgnoreCase("ERROR")) {
            return a.ERROR;
        }
        return property.equalsIgnoreCase("WARN") ? a.WARN : a.INFO;
    }

    static boolean h(a aVar) {
        return aVar.levelInt >= c.levelInt;
    }

    public static final void i(String str) {
        if (h(a.WARN)) {
            d().println("SLF4J(W): " + str);
        }
    }
}
