package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class jp {
    public static void a(ik3 ik3Var, Throwable th, AtomicInteger atomicInteger, gu3 gu3Var) {
        if (gu3Var.e(th) && atomicInteger.getAndIncrement() == 0) {
            gu3Var.d(ik3Var);
        }
    }
}
