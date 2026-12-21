package com.disney.wdpro.dlog;

import android.util.Log;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableBiMap;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public final class AndroidPrinter implements LogPrinter {
    private static final BiMap<Integer, String> LEVELS;
    private static Map<Integer, AndroidHelper> helpers = null;
    private static String tag = "";
    private int minimumLogLevel = 2;

    static {
        HashBiMap hashBiMapCreate = HashBiMap.create();
        hashBiMapCreate.put(7, "ASSERT");
        hashBiMapCreate.put(3, "DEBUG");
        hashBiMapCreate.put(6, "ERROR");
        hashBiMapCreate.put(4, "INFO");
        hashBiMapCreate.put(2, "VERBOSE");
        hashBiMapCreate.put(5, "WARN");
        LEVELS = ImmutableBiMap.copyOf(hashBiMapCreate);
    }

    AndroidPrinter() {
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int v(String str, Object... objArr) {
        if (getLoggingLevel() > 2) {
            return 0;
        }
        return printInChunks(formatArgs(str, objArr));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int d(String str, Object... objArr) {
        if (getLoggingLevel() > 3) {
            return 0;
        }
        return println(3, formatArgs(str, objArr));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int d(Throwable th, String str, Object... objArr) {
        if (getLoggingLevel() > 3) {
            return 0;
        }
        return println(3, formatArgs(str, objArr) + '\n' + getStackTraceString(th));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int i(Throwable th, String str, Object... objArr) {
        if (getLoggingLevel() > 4) {
            return 0;
        }
        return println(4, formatArgs(str, objArr) + '\n' + getStackTraceString(th));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int i(String str, Object... objArr) {
        if (getLoggingLevel() > 4) {
            return 0;
        }
        return println(4, formatArgs(str, objArr));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public boolean logCustomEvent(String str, String str2, Map<String, Object> map) {
        i("Logging custom event: %s, %s, %s", str, str2, map);
        Map<Integer, AndroidHelper> map2 = helpers;
        if (map2 == null || !map2.containsKey(1)) {
            return false;
        }
        AndroidHelper androidHelper = helpers.get(1);
        if (androidHelper instanceof AndroidRecordEventHelper) {
            return ((AndroidRecordEventHelper) androidHelper).recordCustomEvent(str, str2, map);
        }
        return false;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int w(Throwable th, String str, Object... objArr) {
        if (getLoggingLevel() > 5) {
            return 0;
        }
        return println(5, formatArgs(str, objArr) + '\n' + getStackTraceString(th));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int w(String str, Object... objArr) {
        if (getLoggingLevel() > 5) {
            return 0;
        }
        return println(5, formatArgs(str, objArr));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int e(Throwable th, String str, Object... objArr) {
        if (getLoggingLevel() > 6) {
            return 0;
        }
        return println(6, formatArgs(str, objArr) + '\n' + getStackTraceString(th));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int e(String str, Object... objArr) {
        if (getLoggingLevel() > 6) {
            return 0;
        }
        return println(6, formatArgs(str, objArr));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int e(int i, Throwable th, String str, Object... objArr) {
        Map<Integer, AndroidHelper> map;
        if (getLoggingLevel() > 6) {
            return 0;
        }
        int iE = e(th, str, objArr);
        int i2 = i & 1;
        if (i2 != 0 && (map = helpers) != null && map.containsKey(Integer.valueOf(i2))) {
            AndroidHelper androidHelper = helpers.get(Integer.valueOf(i2));
            if (androidHelper instanceof AndroidCrashHelper) {
                ((AndroidCrashHelper) androidHelper).recordHandledException(new RuntimeException(String.format(str, objArr), th));
            }
        }
        return iE;
    }

    public int getLoggingLevel() {
        return this.minimumLogLevel;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public void setLoggingLevel(int i) {
        this.minimumLogLevel = i;
    }

    private int println(int i, String str) {
        return Log.println(i, getTag(), processMessage(str));
    }

    private int printInChunks(String str) {
        int length = str.length();
        int i = 0;
        int iPrintln = 0;
        while (i < length) {
            int i2 = i + C4Constants.WebSocketError.USER;
            iPrintln += println(2, str.substring(i, Math.min(length, i2)));
            i = i2;
        }
        return iPrintln;
    }

    private String processMessage(String str) {
        return getLoggingLevel() <= 3 ? String.format("%s %s", Thread.currentThread().getName(), str) : str;
    }

    private String getTag() {
        String str = tag;
        if (getLoggingLevel() > 3) {
            return str;
        }
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[6];
        return String.format("%s/%s:%s", tag, stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()));
    }

    private String formatArgs(String str, Object... objArr) {
        return (objArr == null || objArr.length != 0) ? String.format(str, objArr) : str;
    }

    private static String getStackTraceString(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
