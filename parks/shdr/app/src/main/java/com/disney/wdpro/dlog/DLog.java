package com.disney.wdpro.dlog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class DLog {
    private static final LogPrinter PRINTER;

    static {
        if (isAndroidEnvironment()) {
            PRINTER = new AndroidPrinter();
        } else {
            PRINTER = new DefaulPrinter();
        }
    }

    public static int getLoggingLevel() {
        return PRINTER.getLoggingLevel();
    }

    private static boolean isAndroidEnvironment() {
        try {
            Class.forName("android.util.Log");
            return true;
        } catch (ClassNotFoundException | RuntimeException unused) {
            return false;
        }
    }

    public static boolean isDebugEnabled() {
        return PRINTER.isDebugEnabled();
    }

    public static void setLoggingLevel(int i) {
        PRINTER.setLoggingLevel(i);
    }
}
