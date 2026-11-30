package com.disney.wdpro.dlog;

import android.app.Application;
import android.content.pm.PackageManager;
import android.util.Log;
import com.disney.id.android.error.InternalSDKError;
import com.google.common.base.Preconditions;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableMap;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AndroidPrinter implements LogPrinter {
    private static final BiMap<Integer, String> LEVELS;
    private static final int LOG_CHUNK_SIZE = 4000;
    private static final int STACK_SKIP_DEPTH = 6;
    private static Map<Integer, AndroidHelper> helpers = null;
    private static String tag = "";
    private int minimumLogLevel = 2;

    static {
        HashBiMap hashBiMapCreate = HashBiMap.create();
        hashBiMapCreate.put(7, "ASSERT");
        hashBiMapCreate.put(3, "DEBUG");
        hashBiMapCreate.put(6, InternalSDKError.ErrorCodeNames.ERROR);
        hashBiMapCreate.put(4, "INFO");
        hashBiMapCreate.put(2, "VERBOSE");
        hashBiMapCreate.put(5, "WARN");
        LEVELS = ImmutableBiMap.copyOf(hashBiMapCreate);
    }

    AndroidPrinter() {
    }

    public static void init(Application application) {
        Preconditions.checkNotNull(application, "Context cannot be null");
        int i = 4;
        try {
            String packageName = application.getPackageName();
            int i2 = (application.getPackageManager().getApplicationInfo(packageName, 0).flags & 2) == 0 ? 4 : 2;
            tag = packageName.toUpperCase(Locale.US);
            DLog.d("Configuring Logging, minimum log level is %s", DLog.logLevelToString(i2));
            i = i2;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(tag, "Error configuring logger, default level will be used", e);
        }
        DLog.setLoggingLevel(i);
    }

    public static void addHelper(int i, AndroidHelper androidHelper) {
        if (helpers == null) {
            helpers = new HashMap();
        }
        helpers.put(Integer.valueOf(i), androidHelper);
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int v(String str, Object... objArr) {
        if (getLoggingLevel() > 2) {
            return 0;
        }
        return printInChunks(formatArgs(str, objArr));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int v(Throwable th, String str, Object... objArr) {
        if (getLoggingLevel() > 2) {
            return 0;
        }
        return printInChunks(formatArgs(str, objArr) + '\n' + getStackTraceString(th));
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

    @Override // com.disney.wdpro.dlog.LogPrinter
    public boolean isDebugEnabled() {
        return getLoggingLevel() <= 3;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public boolean isVerboseEnabled() {
        return getLoggingLevel() <= 2;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public String logLevelToString(int i) {
        return (String) LEVELS.get(Integer.valueOf(i));
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int stringToLogLevel(String str) {
        return ((Integer) LEVELS.inverse().get(str)).intValue();
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public Map<Integer, String> getAvailableLoggingLevels() {
        return ImmutableMap.copyOf(LEVELS);
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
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
            int i2 = i + LOG_CHUNK_SIZE;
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
