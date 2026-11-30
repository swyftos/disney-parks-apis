package com.baidu.mshield.x6.f;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c extends HandlerThread {
    public static volatile c a;
    public static Handler b;

    public c() {
        super("BackgroundThread", 10);
    }

    public static void a() {
        if (a == null) {
            a = new c();
            a.start();
            b = new Handler(a.getLooper());
        }
    }

    public static Handler b() {
        Handler handler;
        try {
            synchronized (c.class) {
                a();
                handler = b;
            }
            return handler;
        } catch (Throwable th2) {
            f.b(th2);
            return b;
        }
    }
}
