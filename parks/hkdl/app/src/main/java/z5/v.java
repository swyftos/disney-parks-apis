package z5;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f24926b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f24927c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f24925a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f24928d = a.f24929a;

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24929a = new C0321a();

        /* JADX INFO: renamed from: z5.v$a$a, reason: collision with other inner class name */
        class C0321a implements a {
            C0321a() {
            }

            @Override // z5.v.a
            public void d(String str, String str2, Throwable th) {
                v.a(str2, th);
            }

            @Override // z5.v.a
            public void e(String str, String str2, Throwable th) {
                v.a(str2, th);
            }

            @Override // z5.v.a
            public void i(String str, String str2, Throwable th) {
                v.a(str2, th);
            }

            @Override // z5.v.a
            public void w(String str, String str2, Throwable th) {
                v.a(str2, th);
            }
        }

        void d(String str, String str2, Throwable th);

        void e(String str, String str2, Throwable th);

        void i(String str, String str2, Throwable th);

        void w(String str, String str2, Throwable th);
    }

    public static String a(String str, Throwable th) {
        String strE = e(th);
        if (TextUtils.isEmpty(strE)) {
            return str;
        }
        return str + "\n  " + strE.replace("\n", "\n  ") + '\n';
    }

    public static void b(String str, String str2) {
        synchronized (f24925a) {
            try {
                if (f24926b == 0) {
                    f24928d.d(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(String str, String str2) {
        synchronized (f24925a) {
            try {
                if (f24926b <= 3) {
                    f24928d.e(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(String str, String str2, Throwable th) {
        synchronized (f24925a) {
            try {
                if (f24926b <= 3) {
                    f24928d.e(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String e(Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f24925a) {
            try {
                if (g(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f24927c) {
                    return Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void f(String str, String str2) {
        synchronized (f24925a) {
            try {
                if (f24926b <= 1) {
                    f24928d.i(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean g(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void h(String str, String str2) {
        synchronized (f24925a) {
            try {
                if (f24926b <= 2) {
                    f24928d.w(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i(String str, String str2, Throwable th) {
        synchronized (f24925a) {
            try {
                if (f24926b <= 2) {
                    f24928d.w(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
