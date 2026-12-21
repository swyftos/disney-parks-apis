package M0;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f7447b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f7448c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f7446a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f7449d = a.f7450a;

    /* JADX INFO: compiled from: Log.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7450a = new C0079a();

        /* JADX INFO: renamed from: M0.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Log.java */
        class C0079a implements a {
            C0079a() {
            }

            @Override // M0.m.a
            public void a(String str, String str2, Throwable th) {
                Log.d(str, m.a(str2, th));
            }

            @Override // M0.m.a
            public void b(String str, String str2, Throwable th) {
                Log.w(str, m.a(str2, th));
            }

            @Override // M0.m.a
            public void c(String str, String str2, Throwable th) {
                Log.e(str, m.a(str2, th));
            }

            @Override // M0.m.a
            public void d(String str, String str2, Throwable th) {
                Log.i(str, m.a(str2, th));
            }
        }

        void a(String str, String str2, Throwable th);

        void b(String str, String str2, Throwable th);

        void c(String str, String str2, Throwable th);

        void d(String str, String str2, Throwable th);
    }

    @Pure
    public static String a(String str, Throwable th) {
        String strE = e(th);
        if (TextUtils.isEmpty(strE)) {
            return str;
        }
        return str + "\n  " + strE.replace("\n", "\n  ") + '\n';
    }

    @Pure
    public static void b(String str, String str2) {
        synchronized (f7446a) {
            try {
                if (f7447b == 0) {
                    f7449d.a(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Pure
    public static void c(String str, String str2) {
        synchronized (f7446a) {
            try {
                if (f7447b <= 3) {
                    f7449d.c(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Pure
    public static void d(String str, String str2, Throwable th) {
        synchronized (f7446a) {
            try {
                if (f7447b <= 3) {
                    f7449d.c(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Pure
    public static String e(Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f7446a) {
            try {
                if (g(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f7448c) {
                    return Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Pure
    public static void f(String str, String str2) {
        synchronized (f7446a) {
            try {
                if (f7447b <= 1) {
                    f7449d.d(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Pure
    private static boolean g(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    @Pure
    public static void h(String str, String str2) {
        synchronized (f7446a) {
            try {
                if (f7447b <= 2) {
                    f7449d.b(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Pure
    public static void i(String str, String str2, Throwable th) {
        synchronized (f7446a) {
            try {
                if (f7447b <= 2) {
                    f7449d.b(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
