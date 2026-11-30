package net.zetetic.database.sqlcipher;

import net.zetetic.database.Logger;

/* JADX INFO: loaded from: classes7.dex */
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
            this.pageSize = j2 / 1024;
            this.dbSize = (j * j2) / 1024;
            this.lookaside = i;
            this.cache = i2 + "/" + i3 + "/" + i4;
        }
    }
}
