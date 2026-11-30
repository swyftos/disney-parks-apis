package yn;

import android.app.Application;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.common.base.s;
import com.google.common.collect.q0;
import com.google.common.collect.r;
import com.google.common.collect.u0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
@Instrumented
public final class c implements g {
    private static final r<Integer, String> LEVELS;
    private static final int LOG_CHUNK_SIZE = 4000;
    private static final int STACK_SKIP_DEPTH = 6;
    private static Map<Integer, b> helpers = null;
    private static String tag = "";
    private int minimumLogLevel = 2;

    static {
        q0 q0VarJ = q0.j();
        q0VarJ.put(7, "ASSERT");
        q0VarJ.put(3, "DEBUG");
        q0VarJ.put(6, "ERROR");
        q0VarJ.put(4, "INFO");
        q0VarJ.put(2, "VERBOSE");
        q0VarJ.put(5, "WARN");
        LEVELS = u0.x(q0VarJ);
    }

    c() {
    }

    public static void k(int i, b bVar) {
        if (helpers == null) {
            helpers = new HashMap();
        }
        helpers.put(Integer.valueOf(i), bVar);
    }

    private String m(String str, Object... objArr) {
        return (objArr == null || objArr.length != 0) ? String.format(str, objArr) : str;
    }

    private static String o(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private String p() {
        String str = tag;
        if (n() > 3) {
            return str;
        }
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[6];
        return String.format("%s/%s:%s", tag, stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()));
    }

    public static void r(Application application) {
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

    private int s(int i, String str) {
        return Log.println(i, p(), t(str));
    }

    private String t(String str) {
        return n() <= 3 ? String.format("%s %s", Thread.currentThread().getName(), str) : str;
    }

    @Override // yn.g
    public String a(int i) {
        return (String) LEVELS.get(Integer.valueOf(i));
    }

    @Override // yn.g
    public boolean b() {
        return n() <= 2;
    }

    @Override // yn.g
    public int c(String str) {
        return ((Integer) LEVELS.g().get(str)).intValue();
    }

    @Override // yn.g
    public int d(String str, Object... objArr) {
        if (n() > 3) {
            return 0;
        }
        return s(3, m(str, objArr));
    }

    @Override // yn.g
    public int e(String str, Object... objArr) {
        if (n() > 6) {
            return 0;
        }
        return s(6, m(str, objArr));
    }

    @Override // yn.g
    public void f(int i) {
        this.minimumLogLevel = i;
    }

    @Override // yn.g
    public int g(Throwable th, String str, Object... objArr) {
        if (n() > 3) {
            return 0;
        }
        return s(3, m(str, objArr) + '\n' + o(th));
    }

    @Override // yn.g
    public int h(int i, Throwable th, String str, Object... objArr) {
        Map<Integer, b> map;
        if (n() > 6) {
            return 0;
        }
        int iL = l(th, str, objArr);
        int i2 = i & 1;
        if (i2 != 0 && (map = helpers) != null && map.containsKey(Integer.valueOf(i2))) {
            b bVar = helpers.get(Integer.valueOf(i2));
            if (bVar instanceof a) {
                ((a) bVar).recordHandledException(new RuntimeException(String.format(str, objArr), th));
            }
        }
        return iL;
    }

    @Override // yn.g
    public int i(String str, Object... objArr) {
        if (n() > 5) {
            return 0;
        }
        return s(5, m(str, objArr));
    }

    @Override // yn.g
    public boolean isDebugEnabled() {
        return n() <= 3;
    }

    @Override // yn.g
    public boolean j(String str, String str2, Map<String, Object> map) {
        q("Logging custom event: %s, %s, %s", str, str2, map);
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

    public int l(Throwable th, String str, Object... objArr) {
        if (n() > 6) {
            return 0;
        }
        return s(6, m(str, objArr) + '\n' + o(th));
    }

    public int n() {
        return this.minimumLogLevel;
    }

    public int q(String str, Object... objArr) {
        if (n() > 4) {
            return 0;
        }
        return s(4, m(str, objArr));
    }
}
