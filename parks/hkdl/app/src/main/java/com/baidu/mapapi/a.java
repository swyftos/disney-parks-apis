package com.baidu.mapapi;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    private static ExecutorService a;

    public static ExecutorService a() {
        if (a == null) {
            b();
        }
        return a;
    }

    public static synchronized void b() {
        if (a == null) {
            a = Executors.newCachedThreadPool();
        }
    }
}
