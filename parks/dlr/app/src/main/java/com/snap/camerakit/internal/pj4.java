package com.snap.camerakit.internal;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class pj4 implements gc0 {
    public final AtomicBoolean a = new AtomicBoolean();

    public abstract void a();

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.a.compareAndSet(false, true)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                a();
                return;
            }
            y22 y22Var = pt1.a;
            if (y22Var == null) {
                throw new NullPointerException("scheduler == null");
            }
            y22Var.l(new Runnable() { // from class: com.snap.camerakit.internal.oj4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a();
                }
            });
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.get();
    }
}
