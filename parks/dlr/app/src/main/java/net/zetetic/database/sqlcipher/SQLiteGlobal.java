package net.zetetic.database.sqlcipher;

import android.os.StatFs;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SQLiteGlobal {
    private static final Object a = new Object();
    private static int b = 4096;
    private static int c = 10;

    private SQLiteGlobal() {
    }

    public static String a() {
        return "delete";
    }

    public static int b() {
        synchronized (a) {
            try {
                if (b == 0) {
                    b = new StatFs("/data").getBlockSize();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 4096;
    }

    public static String c() {
        return "normal";
    }

    public static int d() {
        return 10000;
    }

    public static int e() {
        return Math.max(1, 1000);
    }

    public static int f() {
        return c;
    }

    public static String g() {
        return "normal";
    }

    private static native int nativeReleaseMemory();
}
