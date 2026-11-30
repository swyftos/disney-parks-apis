package com.snap.camerakit.internal;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ma2 implements Callable {
    public final /* synthetic */ wz3 a;

    public ma2(wz3 wz3Var) {
        this.a = wz3Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.a) {
            try {
                wz3 wz3Var = this.a;
                if (wz3Var.i == null) {
                    return null;
                }
                while (wz3Var.h > wz3Var.f) {
                    wz3Var.D((String) ((Map.Entry) wz3Var.j.entrySet().iterator().next()).getKey());
                }
                if (this.a.H()) {
                    this.a.P();
                    this.a.k = 0;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
