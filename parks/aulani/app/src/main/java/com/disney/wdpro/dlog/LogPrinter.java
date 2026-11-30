package com.disney.wdpro.dlog;

import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
interface LogPrinter {
    public static final int CRASH_HELPER_BIT = 1;
    public static final int MAX_HELPERS = 1;

    int d(String str, Object... objArr);

    int d(Throwable th, String str, Object... objArr);

    default int e(int i, Throwable th, String str, Object... objArr) {
        return 0;
    }

    int e(String str, Object... objArr);

    int e(Throwable th, String str, Object... objArr);

    Map<Integer, String> getAvailableLoggingLevels();

    int getLoggingLevel();

    int i(String str, Object... objArr);

    int i(Throwable th, String str, Object... objArr);

    boolean isDebugEnabled();

    boolean isVerboseEnabled();

    String logLevelToString(int i);

    void setLoggingLevel(int i);

    int stringToLogLevel(String str);

    int v(String str, Object... objArr);

    int v(Throwable th, String str, Object... objArr);

    int w(String str, Object... objArr);

    int w(Throwable th, String str, Object... objArr);
}
