package com.threatmetrix.TrustDefender;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class mmmkkm {

    /* JADX INFO: renamed from: b044504450445хх0445, reason: contains not printable characters */
    public static int f2294b0445044504450445 = 1;

    /* JADX INFO: renamed from: b04450445ххх0445, reason: contains not printable characters */
    private static final Lock f2295b044504450445 = new ReentrantLock();

    /* JADX INFO: renamed from: b0445х0445хх0445, reason: contains not printable characters */
    public static int f2296b044504450445 = 8;

    /* JADX INFO: renamed from: bх04450445хх0445, reason: contains not printable characters */
    public static int f2297b044504450445 = 0;

    /* JADX INFO: renamed from: bх0445ххх0445, reason: contains not printable characters */
    private static volatile WebView f2298b04450445 = null;

    /* JADX INFO: renamed from: bхх0445хх0445, reason: contains not printable characters */
    private static final String f2299b04450445;

    /* JADX INFO: renamed from: bххх0445х0445, reason: contains not printable characters */
    public static int f2300b04450445 = 2;

    static {
        if (((m6854b043D043D043D() + f2294b0445044504450445) * m6854b043D043D043D()) % m6856b043D043D043D() != f2297b044504450445) {
            f2296b044504450445 = 88;
            f2297b044504450445 = 5;
        }
        String strM6355b041D041D041D = kkmkkk.m6355b041D041D041D(mmmkkm.class);
        int i = f2296b044504450445;
        if ((i * (m6853b043D043D043D043D() + i)) % f2300b04450445 != 0) {
            f2296b044504450445 = 28;
            f2297b044504450445 = m6854b043D043D043D();
        }
        f2299b04450445 = strM6355b041D041D041D;
    }

    private mmmkkm() {
    }

    /* JADX INFO: renamed from: b043D043D043Dнн043D, reason: contains not printable characters */
    public static int m6853b043D043D043D043D() {
        return 1;
    }

    /* JADX INFO: renamed from: b043Dн043Dнн043D, reason: contains not printable characters */
    public static int m6854b043D043D043D() {
        return 44;
    }

    /* JADX INFO: renamed from: b043Dнн043Dн043D, reason: contains not printable characters */
    public static boolean m6855b043D043D043D() {
        try {
            f2295b044504450445.lock();
            return f2298b04450445 != null;
        } finally {
            f2295b044504450445.unlock();
        }
    }

    /* JADX INFO: renamed from: bн043D043Dнн043D, reason: contains not printable characters */
    public static int m6856b043D043D043D() {
        return 2;
    }

    /* JADX INFO: renamed from: bннн043Dн043D, reason: contains not printable characters */
    public static void m6857b043D043D() {
        if (xxxxkk.xxkkkx.m7047b0435()) {
            try {
                f2295b044504450445.lock();
                final WebView webView = f2298b04450445;
                if (webView != null) {
                    Handler handler = new Handler(Looper.getMainLooper());
                    Runnable runnable = new Runnable() { // from class: com.threatmetrix.TrustDefender.mmmkkm.1

                        /* JADX INFO: renamed from: b04450445х0445х0445, reason: contains not printable characters */
                        public static int f2301b0445044504450445 = 1;

                        /* JADX INFO: renamed from: bх0445х0445х0445, reason: contains not printable characters */
                        public static int f2302b044504450445 = 38;

                        /* JADX INFO: renamed from: bхх04450445х0445, reason: contains not printable characters */
                        public static int f2303b044504450445 = 2;

                        /* JADX INFO: renamed from: bнн043Dнн043D, reason: contains not printable characters */
                        public static int m6858b043D043D() {
                            return 5;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            webView.removeAllViews();
                            webView.destroy();
                            int i = f2302b044504450445;
                            if ((i * (f2301b0445044504450445 + i)) % f2303b044504450445 != 0) {
                                f2302b044504450445 = 15;
                                f2301b0445044504450445 = m6858b043D043D();
                            }
                        }
                    };
                    int i = f2296b044504450445;
                    int i2 = f2294b0445044504450445;
                    int i3 = i * (i + i2);
                    int i4 = f2300b04450445;
                    if (i3 % i4 != 0) {
                        f2296b044504450445 = 80;
                        if (((i2 + 80) * 80) % i4 != f2297b044504450445) {
                            f2296b044504450445 = 33;
                            f2297b044504450445 = m6854b043D043D043D();
                        }
                        f2297b044504450445 = 63;
                    }
                    handler.post(runnable);
                }
                f2298b04450445 = null;
            } finally {
                f2295b044504450445.unlock();
            }
        }
    }

    public static WebView getInstance(Context context) throws Throwable {
        if (!xxxxkk.xxkkkx.m7047b0435()) {
            return null;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            int i = f2296b044504450445;
            if (((f2294b0445044504450445 + i) * i) % f2300b04450445 != f2297b044504450445) {
                f2296b044504450445 = 62;
                f2297b044504450445 = 86;
            }
            return null;
        }
        WebView webView = f2298b04450445;
        Class cls = Character.TYPE;
        if (webView == null) {
            try {
                Lock lock = f2295b044504450445;
                lock.lock();
                if (f2298b04450445 == null) {
                    f2298b04450445 = new WebView(context);
                }
                lock.unlock();
                int i2 = f2296b044504450445;
                if ((i2 * (f2294b0445044504450445 + i2)) % f2300b04450445 != 0) {
                    f2296b044504450445 = 5;
                    f2297b044504450445 = m6854b043D043D043D();
                }
            } catch (Throwable th) {
                try {
                    if (th instanceof Exception) {
                        try {
                            kkmkkk.w(f2299b04450445, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0005ϯϮORQ`ϩϨILKZϣ", AbstractJsonLexerKt.END_LIST, (char) 2), String.class, cls, cls, cls).invoke(null, "t\u0004\u0002v\u000b\b\u001bD\u0014\u0016\u001cH\u000b!\r\u0016\u001a\u0010\u0012\u001d\u0017lS03", (char) 22, (char) 247, (char) 0), th.toString());
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } else {
                        try {
                            kkmkkk.w(f2299b04450445, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("]ՇՈ.34EՍՎ49:KՓ", 'X', (char) 161, (char) 3), String.class, cls, cls, cls).invoke(null, "Ra_Thex\"qsy&h~jswmoztJ1\u000e\u0011", 'X', (char) 161, (char) 3), th.toString());
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                    f2295b044504450445.unlock();
                } catch (Throwable th2) {
                    f2295b044504450445.unlock();
                    throw th2;
                }
            }
        } else {
            try {
                kkmkkk.i(f2299b04450445, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u007fͭOTUfͲͳʹV[\\m\u0379", (char) 22, (char) 247, (char) 0), String.class, cls, cls).invoke(null, "t\u0007\u0016\u0013\b\f\u0004;\u0012~z\u000e\u007fz\f", Character.valueOf(AbstractJsonLexerKt.END_LIST), (char) 2));
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        }
        return f2298b04450445;
    }
}
