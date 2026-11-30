package jr;

import android.app.Application;
import android.content.pm.PackageManager;
import android.util.Log;
import com.disney.id.android.error.InternalSDKError;
import com.google.common.base.p;
import com.google.common.collect.e0;
import com.google.common.collect.g0;
import com.google.common.collect.n;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public final class c implements g {
    private static final n<Integer, String> LEVELS;
    private static Map<Integer, b> helpers = null;
    private static String tag = "";
    private int minimumLogLevel = 2;

    static {
        e0 e0VarJ = e0.j();
        e0VarJ.put(7, "ASSERT");
        e0VarJ.put(3, "DEBUG");
        e0VarJ.put(6, InternalSDKError.ErrorCodeNames.ERROR);
        e0VarJ.put(4, "INFO");
        e0VarJ.put(2, "VERBOSE");
        e0VarJ.put(5, "WARN");
        LEVELS = g0.v(e0VarJ);
    }

    c() {
    }

    public static void i(int i, b bVar) {
        if (helpers == null) {
            helpers = new HashMap();
        }
        helpers.put(Integer.valueOf(i), bVar);
    }

    private String k(String str, Object... objArr) {
        return (objArr == null || objArr.length != 0) ? String.format(str, objArr) : str;
    }

    private static String m(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private String n() {
        String str = tag;
        if (l() > 3) {
            return str;
        }
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[6];
        return String.format("%s/%s:%s", tag, stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()));
    }

    public static void p(Application application) {
        p.t(application, "Context cannot be null");
        int i = 4;
        try {
            String packageName = application.getPackageName();
            int i2 = (application.getPackageManager().getApplicationInfo(packageName, 0).flags & 2) == 0 ? 4 : 2;
            tag = packageName.toUpperCase(Locale.US);
            e.f(i2);
            i = i2;
        } catch (PackageManager.NameNotFoundException e) {
            LogInstrumentation.e(tag, "Error configuring logger, default level will be used", e);
        }
        e.g(i);
    }

    private int q(int i, String str) {
        return Log.println(i, n(), r(str));
    }

    private String r(String str) {
        return l() <= 3 ? String.format("%s %s", Thread.currentThread().getName(), str) : str;
    }

    @Override // jr.g
    public String a(int i) {
        return (String) LEVELS.get(Integer.valueOf(i));
    }

    @Override // jr.g
    public int b(String str) {
        return ((Integer) LEVELS.g().get(str)).intValue();
    }

    @Override // jr.g
    public int c(String str, Object... objArr) {
        if (l() > 3) {
            return 0;
        }
        return q(3, k(str, objArr));
    }

    @Override // jr.g
    public int d(String str, Object... objArr) {
        if (l() > 6) {
            return 0;
        }
        return q(6, k(str, objArr));
    }

    @Override // jr.g
    public void e(int i) {
        this.minimumLogLevel = i;
    }

    @Override // jr.g
    public int f(int i, Throwable th, String str, Object... objArr) {
        Map<Integer, b> map;
        if (l() > 6) {
            return 0;
        }
        int iJ = j(th, str, objArr);
        int i2 = i & 1;
        if (i2 != 0 && (map = helpers) != null && map.containsKey(Integer.valueOf(i2))) {
            b bVar = helpers.get(Integer.valueOf(i2));
            if (bVar instanceof a) {
                ((a) bVar).recordHandledException(new RuntimeException(String.format(str, objArr), th));
            }
        }
        return iJ;
    }

    @Override // jr.g
    public int g(String str, Object... objArr) {
        if (l() > 5) {
            return 0;
        }
        return q(5, k(str, objArr));
    }

    @Override // jr.g
    public boolean h(String str, String str2, Map<String, Object> map) {
        o("Logging custom event: %s, %s, %s", str, str2, map);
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

    public int j(Throwable th, String str, Object... objArr) {
        if (l() > 6) {
            return 0;
        }
        return q(6, k(str, objArr) + '\n' + m(th));
    }

    public int l() {
        return this.minimumLogLevel;
    }

    public int o(String str, Object... objArr) {
        if (l() > 4) {
            return 0;
        }
        return q(4, k(str, objArr));
    }
}
