package com.android.volley;

import android.os.SystemClock;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class v {
    public static String a = "Volley";
    public static boolean b = Log.isLoggable("Volley", 2);

    static class a {
        public static final boolean c = v.b;
        private final List<C0037a> a = new ArrayList();
        private boolean b = false;

        /* JADX INFO: renamed from: com.android.volley.v$a$a, reason: collision with other inner class name */
        private static class C0037a {
            public final String a;
            public final long b;
            public final long c;

            public C0037a(String str, long j, long j2) {
                this.a = str;
                this.b = j;
                this.c = j2;
            }
        }

        a() {
        }

        private long c() {
            if (this.a.size() == 0) {
                return 0L;
            }
            long j = this.a.get(0).c;
            List<C0037a> list = this.a;
            return list.get(list.size() - 1).c - j;
        }

        public synchronized void a(String str, long j) {
            if (this.b) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.a.add(new C0037a(str, j, SystemClock.elapsedRealtime()));
        }

        public synchronized void b(String str) {
            this.b = true;
            long jC = c();
            if (jC <= 0) {
                return;
            }
            long j = this.a.get(0).c;
            v.b("(%-4d ms) %s", Long.valueOf(jC), str);
            for (C0037a c0037a : this.a) {
                long j2 = c0037a.c;
                v.b("(+%-4d) [%2d] %s", Long.valueOf(j2 - j), Long.valueOf(c0037a.b), c0037a.a);
                j = j2;
            }
        }

        protected void finalize() throws Throwable {
            if (this.b) {
                return;
            }
            b("Request on the loose");
            v.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }

    private static String a(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i = 2; i < stackTrace.length; i++) {
            if (!stackTrace[i].getClass().equals(v.class)) {
                String className = stackTrace[i].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                str2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1) + "." + stackTrace[i].getMethodName();
                return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
            }
        }
        str2 = "<unknown>";
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    public static void b(String str, Object... objArr) {
        LogInstrumentation.d(a, a(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        LogInstrumentation.e(a, a(str, objArr));
    }

    public static void d(Throwable th, String str, Object... objArr) {
        LogInstrumentation.e(a, a(str, objArr), th);
    }

    public static void e(String str, Object... objArr) {
        if (b) {
            LogInstrumentation.v(a, a(str, objArr));
        }
    }

    public static void f(String str, Object... objArr) {
        Log.wtf(a, a(str, objArr));
    }
}
