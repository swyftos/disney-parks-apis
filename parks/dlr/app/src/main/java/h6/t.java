package h6;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class t {
    private static int b = 0;
    private static boolean c = true;
    private static final Object a = new Object();
    private static a d = a.a;

    public interface a {
        public static final a a = new C0213a();

        /* JADX INFO: renamed from: h6.t$a$a, reason: collision with other inner class name */
        class C0213a implements a {
            C0213a() {
            }

            @Override // h6.t.a
            public void d(String str, String str2, Throwable th2) {
                t.a(str2, th2);
            }

            @Override // h6.t.a
            public void e(String str, String str2, Throwable th2) {
                t.a(str2, th2);
            }

            @Override // h6.t.a
            public void i(String str, String str2, Throwable th2) {
                t.a(str2, th2);
            }

            @Override // h6.t.a
            public void w(String str, String str2, Throwable th2) {
                t.a(str2, th2);
            }
        }

        void d(String str, String str2, Throwable th2);

        void e(String str, String str2, Throwable th2);

        void i(String str, String str2, Throwable th2);

        void w(String str, String str2, Throwable th2);
    }

    public static String a(String str, Throwable th2) {
        String strE = e(th2);
        if (TextUtils.isEmpty(strE)) {
            return str;
        }
        return str + "\n  " + strE.replace("\n", "\n  ") + '\n';
    }

    public static void b(String str, String str2) {
        synchronized (a) {
            try {
                if (b == 0) {
                    d.d(str, str2, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void c(String str, String str2) {
        synchronized (a) {
            try {
                if (b <= 3) {
                    d.e(str, str2, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void d(String str, String str2, Throwable th2) {
        synchronized (a) {
            try {
                if (b <= 3) {
                    d.e(str, str2, th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static String e(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        synchronized (a) {
            try {
                if (g(th2)) {
                    return "UnknownHostException (no network)";
                }
                if (c) {
                    return Log.getStackTraceString(th2).trim().replace("\t", "    ");
                }
                return th2.getMessage();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static void f(String str, String str2) {
        synchronized (a) {
            try {
                if (b <= 1) {
                    d.i(str, str2, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static boolean g(Throwable th2) {
        while (th2 != null) {
            if (th2 instanceof UnknownHostException) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    public static void h(String str, String str2) {
        synchronized (a) {
            try {
                if (b <= 2) {
                    d.w(str, str2, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void i(String str, String str2, Throwable th2) {
        synchronized (a) {
            try {
                if (b <= 2) {
                    d.w(str, str2, th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
