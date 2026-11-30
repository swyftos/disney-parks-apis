package com.snap.camerakit.internal;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ne {
    public static final Object a = w24.a(zy4.NONE, y76.b);

    /* JADX WARN: Type inference failed for: r2v0, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    public static void a() {
        o4 o4Var = o4.b;
        if (!vc0.f(Looper.myLooper(), (Looper) a.getValue())) {
            throw new IllegalStateException(o4Var.a().toString());
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    public static void b() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && looperMyLooper.equals((Looper) a.getValue())) {
            throw new IllegalStateException("Expected to be called not on the main thread");
        }
    }
}
