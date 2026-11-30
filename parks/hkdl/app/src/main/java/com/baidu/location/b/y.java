package com.baidu.location.b;

import android.os.HandlerThread;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HandlerThread f11564a;

    public static synchronized HandlerThread a() {
        try {
            if (f11564a == null) {
                try {
                    HandlerThread handlerThread = new HandlerThread("ServiceStartArguments", 10);
                    f11564a = handlerThread;
                    handlerThread.start();
                } catch (Throwable th) {
                    th.printStackTrace();
                    f11564a = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11564a;
    }
}
