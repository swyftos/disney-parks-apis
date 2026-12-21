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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class mmmkkm {

    /* JADX INFO: renamed from: b044504450445хх0445, reason: contains not printable characters */
    public static int f2253b0445044504450445 = 1;

    /* JADX INFO: renamed from: b04450445ххх0445, reason: contains not printable characters */
    private static final Lock f2254b044504450445 = new ReentrantLock();

    /* JADX INFO: renamed from: b0445х0445хх0445, reason: contains not printable characters */
    public static int f2255b044504450445 = 8;

    /* JADX INFO: renamed from: bх04450445хх0445, reason: contains not printable characters */
    public static int f2256b044504450445 = 0;

    /* JADX INFO: renamed from: bх0445ххх0445, reason: contains not printable characters */
    private static volatile WebView f2257b04450445 = null;

    /* JADX INFO: renamed from: bхх0445хх0445, reason: contains not printable characters */
    private static final String f2258b04450445;

    /* JADX INFO: renamed from: bххх0445х0445, reason: contains not printable characters */
    public static int f2259b04450445 = 2;

    static {
        if (((m2013b043D043D043D() + f2253b0445044504450445) * m2013b043D043D043D()) % m2015b043D043D043D() != f2256b044504450445) {
            f2255b044504450445 = 88;
            f2256b044504450445 = 5;
        }
        String strM1514b041D041D041D = kkmkkk.m1514b041D041D041D(mmmkkm.class);
        int i = f2255b044504450445;
        if ((i * (m2012b043D043D043D043D() + i)) % f2259b04450445 != 0) {
            f2255b044504450445 = 28;
            f2256b044504450445 = m2013b043D043D043D();
        }
        f2258b04450445 = strM1514b041D041D041D;
    }

    private mmmkkm() {
    }

    /* JADX INFO: renamed from: b043D043D043Dнн043D, reason: contains not printable characters */
    public static int m2012b043D043D043D043D() {
        return 1;
    }

    /* JADX INFO: renamed from: b043Dн043Dнн043D, reason: contains not printable characters */
    public static int m2013b043D043D043D() {
        return 44;
    }

    /* JADX INFO: renamed from: b043Dнн043Dн043D, reason: contains not printable characters */
    public static boolean m2014b043D043D043D() {
        try {
            f2254b044504450445.lock();
            return f2257b04450445 != null;
        } finally {
            f2254b044504450445.unlock();
        }
    }

    /* JADX INFO: renamed from: bн043D043Dнн043D, reason: contains not printable characters */
    public static int m2015b043D043D043D() {
        return 2;
    }

    /* JADX INFO: renamed from: bннн043Dн043D, reason: contains not printable characters */
    public static void m2016b043D043D() {
        if (xxxxkk.xxkkkx.m2206b0435()) {
            try {
                f2254b044504450445.lock();
                final WebView webView = f2257b04450445;
                if (webView != null) {
                    Handler handler = new Handler(Looper.getMainLooper());
                    Runnable runnable = new Runnable() { // from class: com.threatmetrix.TrustDefender.mmmkkm.1

                        /* JADX INFO: renamed from: b04450445х0445х0445, reason: contains not printable characters */
                        public static int f2260b0445044504450445 = 1;

                        /* JADX INFO: renamed from: bх0445х0445х0445, reason: contains not printable characters */
                        public static int f2261b044504450445 = 38;

                        /* JADX INFO: renamed from: bхх04450445х0445, reason: contains not printable characters */
                        public static int f2262b044504450445 = 2;

                        /* JADX INFO: renamed from: bнн043Dнн043D, reason: contains not printable characters */
                        public static int m2017b043D043D() {
                            return 5;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            webView.removeAllViews();
                            webView.destroy();
                            int i = f2261b044504450445;
                            if ((i * (f2260b0445044504450445 + i)) % f2262b044504450445 != 0) {
                                f2261b044504450445 = 15;
                                f2260b0445044504450445 = m2017b043D043D();
                            }
                        }
                    };
                    int i = f2255b044504450445;
                    int i2 = f2253b0445044504450445;
                    int i3 = i * (i + i2);
                    int i4 = f2259b04450445;
                    if (i3 % i4 != 0) {
                        f2255b044504450445 = 80;
                        if (((i2 + 80) * 80) % i4 != f2256b044504450445) {
                            f2255b044504450445 = 33;
                            f2256b044504450445 = m2013b043D043D043D();
                        }
                        f2256b044504450445 = 63;
                    }
                    handler.post(runnable);
                }
                f2257b04450445 = null;
            } finally {
                f2254b044504450445.unlock();
            }
        }
    }

    public static WebView getInstance(Context context) throws Throwable {
        if (!xxxxkk.xxkkkx.m2206b0435()) {
            return null;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            int i = f2255b044504450445;
            if (((f2253b0445044504450445 + i) * i) % f2259b04450445 != f2256b044504450445) {
                f2255b044504450445 = 62;
                f2256b044504450445 = 86;
            }
            return null;
        }
        WebView webView = f2257b04450445;
        Class cls = Character.TYPE;
        if (webView == null) {
            try {
                Lock lock = f2254b044504450445;
                lock.lock();
                if (f2257b04450445 == null) {
                    f2257b04450445 = new WebView(context);
                }
                lock.unlock();
                int i2 = f2255b044504450445;
                if ((i2 * (f2253b0445044504450445 + i2)) % f2259b04450445 != 0) {
                    f2255b044504450445 = 5;
                    f2256b044504450445 = m2013b043D043D043D();
                }
            } catch (Throwable th) {
                try {
                    if (th instanceof Exception) {
                        try {
                            kkmkkk.w(f2258b04450445, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0005ϯϮORQ`ϩϨILKZϣ", ']', (char) 2), String.class, cls, cls, cls).invoke(null, "t\u0004\u0002v\u000b\b\u001bD\u0014\u0016\u001cH\u000b!\r\u0016\u001a\u0010\u0012\u001d\u0017lS03", (char) 22, (char) 247, (char) 0), th.toString());
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } else {
                        try {
                            kkmkkk.w(f2258b04450445, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("]ՇՈ.34EՍՎ49:KՓ", 'X', (char) 161, (char) 3), String.class, cls, cls, cls).invoke(null, "Ra_Thex\"qsy&h~jswmoztJ1\u000e\u0011", 'X', (char) 161, (char) 3), th.toString());
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                    f2254b044504450445.unlock();
                } catch (Throwable th2) {
                    f2254b044504450445.unlock();
                    throw th2;
                }
            }
        } else {
            try {
                kkmkkk.i(f2258b04450445, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u007fͭOTUfͲͳʹV[\\m\u0379", (char) 22, (char) 247, (char) 0), String.class, cls, cls).invoke(null, "t\u0007\u0016\u0013\b\f\u0004;\u0012~z\u000e\u007fz\f", ']', (char) 2));
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        }
        return f2257b04450445;
    }
}
