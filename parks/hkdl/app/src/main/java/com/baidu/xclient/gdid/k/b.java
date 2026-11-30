package com.baidu.xclient.gdid.k;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b extends HandlerThread {
    public static b a;
    public static Handler b;

    public b() {
        super("BackgroundThread", 10);
    }

    public static b a() {
        b bVar;
        synchronized (b.class) {
            c();
            bVar = a;
        }
        return bVar;
    }

    public static Handler b() {
        Handler handler;
        synchronized (b.class) {
            c();
            handler = b;
        }
        return handler;
    }

    public static void c() {
        if (a == null) {
            b bVar = new b();
            a = bVar;
            bVar.start();
            b = new Handler(a.getLooper());
        }
    }

    public void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            b().post(runnable);
        } catch (Throwable th2) {
            d.a(th2);
        }
    }
}
