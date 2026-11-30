package com.snap.camerakit.internal;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class v80 {
    public static final boolean a(ik3 ik3Var) {
        vc0.k(ik3Var, "observer");
        if (vc0.f(Looper.myLooper(), Looper.getMainLooper())) {
            return true;
        }
        ik3Var.c(gc0.d());
        StringBuilder sb = new StringBuilder("Expected to be called on the main thread but was ");
        Thread threadCurrentThread = Thread.currentThread();
        vc0.e(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        ik3Var.a((Throwable) new IllegalStateException(sb.toString()));
        return false;
    }
}
