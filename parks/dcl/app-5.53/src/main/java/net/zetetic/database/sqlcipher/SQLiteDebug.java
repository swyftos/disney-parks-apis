package net.zetetic.database.sqlcipher;

import net.zetetic.database.Logger;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class SQLiteDebug {
    public static final boolean DEBUG_SQL_LOG = Logger.isLoggable("SQLiteLog", 2);
    public static final boolean DEBUG_SQL_STATEMENTS = Logger.isLoggable("SQLiteStatements", 2);
    public static final boolean DEBUG_SQL_TIME = Logger.isLoggable("SQLiteTime", 2);

    public static class PagerStats {
        public int largestMemAlloc;
        public int memoryUsed;
        public int pageCacheOverflow;
    }

    private static native void nativeGetPagerStats(PagerStats pagerStats);

    private SQLiteDebug() {
    }

    public static class DbStats {
        public String cache;
        public String dbName;
        public long dbSize;
        public int lookaside;
        public long pageSize;

        public DbStats(String str, long j, long j2, int i, int i2, int i3, int i4) {
            this.dbName = str;
            this.pageSize = j2 / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
            this.dbSize = (j * j2) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
            this.lookaside = i;
            this.cache = i2 + "/" + i3 + "/" + i4;
        }
    }
}
