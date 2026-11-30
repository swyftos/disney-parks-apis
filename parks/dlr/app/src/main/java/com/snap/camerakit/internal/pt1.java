package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class pt1 {
    public static final y22 a;

    static {
        try {
            y22 y22Var = (y22) new Callable() { // from class: com.snap.camerakit.internal.it1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return sj1.a;
                }
            }.call();
            if (y22Var == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            a = y22Var;
        } catch (Throwable th) {
            throw z14.b(th);
        }
    }
}
