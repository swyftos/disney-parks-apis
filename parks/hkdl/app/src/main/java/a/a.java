package a;

import android.util.Log;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f0b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1a = 5;

    public a() {
        f();
    }

    private void a(int i6, String str, String str2) {
        String str3;
        try {
            String str4 = b.a("~pL\b") + str;
            if (str2.length() <= 4000) {
                Log.println(i6, str4, str2);
                return;
            }
            int length = str2.length() / 4000;
            int i7 = 0;
            while (i7 <= length) {
                int i8 = i7 + 1;
                int i9 = i8 * 4000;
                if (i9 >= str2.length()) {
                    str3 = b.a("lPnF\u0000") + i7 + b.a("\u0006\u0011") + str2.substring(i7 * 4000);
                } else {
                    str3 = b.a("lPnF\u0000") + i7 + b.a("\u0006\u0011") + str2.substring(i7 * 4000, i9);
                }
                Log.println(i6, str4, str3);
                i7 = i8;
            }
        } catch (Exception unused) {
        }
    }

    private void b(int i6, String str, String str2, Throwable... thArr) {
        if (str == null) {
            try {
                str = b.a("rdP~\u007fhoH");
            } catch (Exception unused) {
                return;
            }
        }
        if (str2 == null) {
            str2 = b.a("RDp^\u0000Q]h");
        }
        if (i6 < this.f1a) {
            return;
        }
        if (thArr.length > 0) {
            str2 = str2 + '\n' + Log.getStackTraceString(thArr[0]);
        }
        a(i6, str, str2);
    }

    public static void c(String str, String str2, Throwable... thArr) {
        e().b(3, str, str2, thArr);
    }

    public static void d(String str, String str2, Throwable... thArr) {
        e().b(6, str, str2, thArr);
    }

    public static a e() {
        return f0b;
    }

    private void f() {
        this.f1a = 3;
    }

    public static void g(String str, String str2, Throwable... thArr) {
        e().b(4, str, str2, thArr);
    }

    public static void h(String str, String str2, Throwable... thArr) {
        e().b(5, str, str2, thArr);
    }
}
