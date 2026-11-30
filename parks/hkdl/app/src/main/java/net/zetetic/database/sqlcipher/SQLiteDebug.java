package net.zetetic.database.sqlcipher;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import net.zetetic.database.Logger;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class SQLiteDebug {
    public static final boolean a = Logger.f("SQLiteLog", 2);
    public static final boolean b = Logger.f("SQLiteStatements", 2);
    public static final boolean c = Logger.f("SQLiteTime", 2);

    public static class DbStats {
        public String a;
        public long b;
        public long c;
        public int d;
        public String e;

        public DbStats(String str, long j, long j2, int i, int i2, int i3, int i4) {
            this.a = str;
            this.b = j2 / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
            this.c = (j * j2) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
            this.d = i;
            this.e = i2 + Constants.SEPARATOR + i3 + Constants.SEPARATOR + i4;
        }
    }

    public static class PagerStats {
        public int largestMemAlloc;
        public int memoryUsed;
        public int pageCacheOverflow;
    }

    private SQLiteDebug() {
    }

    private static native void nativeGetPagerStats(PagerStats pagerStats);
}
