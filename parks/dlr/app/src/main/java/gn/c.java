package gn;

import android.app.Application;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.common.base.s;
import com.google.common.collect.n0;
import com.google.common.collect.p;
import com.google.common.collect.r0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Instrumented
public final class c implements g {
    private static final p<Integer, String> LEVELS;
    private static final int LOG_CHUNK_SIZE = 4000;
    private static final int STACK_SKIP_DEPTH = 6;
    private static Map<Integer, b> helpers = null;
    private static String tag = "";
    private int minimumLogLevel = 2;

    static {
        n0 n0VarJ = n0.j();
        n0VarJ.put(7, "ASSERT");
        n0VarJ.put(3, "DEBUG");
        n0VarJ.put(Integer.valueOf(STACK_SKIP_DEPTH), "ERROR");
        n0VarJ.put(4, "INFO");
        n0VarJ.put(2, "VERBOSE");
        n0VarJ.put(5, "WARN");
        LEVELS = r0.y(n0VarJ);
    }

    c() {
    }

    public static void l(int i, b bVar) {
        if (helpers == null) {
            helpers = new HashMap();
        }
        helpers.put(Integer.valueOf(i), bVar);
    }

    private String n(String str, Object... objArr) {
        return (objArr == null || objArr.length != 0) ? String.format(str, objArr) : str;
    }

    private static String p(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private String q() {
        String str = tag;
        if (o() > 3) {
            return str;
        }
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[STACK_SKIP_DEPTH];
        return String.format("%s/%s:%s", tag, stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()));
    }

    public static void s(Application application) {
        s.t(application, "Context cannot be null");
        int i = 4;
        try {
            String packageName = application.getPackageName();
            int i2 = (application.getPackageManager().getApplicationInfo(packageName, 0).flags & 2) == 0 ? 4 : 2;
            tag = packageName.toUpperCase(Locale.US);
            e.i(i2);
            i = i2;
        } catch (PackageManager.NameNotFoundException e) {
            LogInstrumentation.e(tag, "Error configuring logger, default level will be used", e);
        }
        e.j(i);
    }

    private int t(int i, String str) {
        return Log.println(i, q(), u(str));
    }

    private String u(String str) {
        return o() <= 3 ? String.format("%s %s", Thread.currentThread().getName(), str) : str;
    }

    @Override // gn.g
    public boolean a() {
        return o() <= 3;
    }

    @Override // gn.g
    public String b(int i) {
        return (String) LEVELS.get(Integer.valueOf(i));
    }

    @Override // gn.g
    public boolean c() {
        return o() <= 2;
    }

    @Override // gn.g
    public int d(String str) {
        return ((Integer) LEVELS.g().get(str)).intValue();
    }

    @Override // gn.g
    public int e(String str, Object... objArr) {
        if (o() > 3) {
            return 0;
        }
        return t(3, n(str, objArr));
    }

    @Override // gn.g
    public int f(String str, Object... objArr) {
        if (o() > STACK_SKIP_DEPTH) {
            return 0;
        }
        return t(STACK_SKIP_DEPTH, n(str, objArr));
    }

    @Override // gn.g
    public void g(int i) {
        this.minimumLogLevel = i;
    }

    @Override // gn.g
    public int h(Throwable th, String str, Object... objArr) {
        if (o() > 3) {
            return 0;
        }
        return t(3, n(str, objArr) + '\n' + p(th));
    }

    @Override // gn.g
    public int i(int i, Throwable th, String str, Object... objArr) {
        Map<Integer, b> map;
        if (o() > STACK_SKIP_DEPTH) {
            return 0;
        }
        int iM = m(th, str, objArr);
        int i2 = i & 1;
        if (i2 != 0 && (map = helpers) != null && map.containsKey(Integer.valueOf(i2))) {
            b bVar = helpers.get(Integer.valueOf(i2));
            if (bVar instanceof a) {
                ((a) bVar).recordHandledException(new RuntimeException(String.format(str, objArr), th));
            }
        }
        return iM;
    }

    @Override // gn.g
    public int j(String str, Object... objArr) {
        if (o() > 5) {
            return 0;
        }
        return t(5, n(str, objArr));
    }

    @Override // gn.g
    public boolean k(String str, String str2, Map<String, Object> map) {
        r("Logging custom event: %s, %s, %s", str, str2, map);
        Map<Integer, b> map2 = helpers;
        if (map2 == null || !map2.containsKey(1)) {
            return false;
        }
        b bVar = helpers.get(1);
        if (bVar instanceof d) {
            return ((d) bVar).recordCustomEvent(str, str2, map);
        }
        return false;
    }

    public int m(Throwable th, String str, Object... objArr) {
        if (o() > STACK_SKIP_DEPTH) {
            return 0;
        }
        return t(STACK_SKIP_DEPTH, n(str, objArr) + '\n' + p(th));
    }

    public int o() {
        return this.minimumLogLevel;
    }

    public int r(String str, Object... objArr) {
        if (o() > 4) {
            return 0;
        }
        return t(4, n(str, objArr));
    }
}
