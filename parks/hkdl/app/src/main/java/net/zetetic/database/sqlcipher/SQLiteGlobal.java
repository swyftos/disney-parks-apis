package net.zetetic.database.sqlcipher;

import android.os.StatFs;
import kotlin.io.ConstantsKt;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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
        return ConstantsKt.DEFAULT_BLOCK_SIZE;
    }

    public static String c() {
        return "normal";
    }

    public static int d() {
        return PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS;
    }

    public static int e() {
        return Math.max(1, PipesIterator.DEFAULT_QUEUE_SIZE);
    }

    public static int f() {
        return c;
    }

    public static String g() {
        return "normal";
    }

    private static native int nativeReleaseMemory();
}
