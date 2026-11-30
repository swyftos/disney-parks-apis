package com.baidu.platform.comapi.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class j {
    private static final ExecutorService a = Executors.newSingleThreadExecutor(new b("Single"));
    private static final ExecutorService b = Executors.newFixedThreadPool(4, new b("FixedPool"));
    private static final Handler c = new Handler(Looper.getMainLooper());
    private static final ExecutorService d = f.a("DefaultPool");

    public static ExecutorService a() {
        return d;
    }

    public static ExecutorService b() {
        return a;
    }

    public static void a(Runnable runnable, long j) {
        c.postDelayed(runnable, j);
    }
}
