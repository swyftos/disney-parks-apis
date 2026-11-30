package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b01 extends AtomicReference implements Runnable, mo2 {
    public final fk1 a;
    public lu b;
    public long c;
    public boolean d;
    public boolean e;

    public b01(fk1 fk1Var) {
        this.a = fk1Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        d04.a(this, (gc0) obj);
        synchronized (this.a) {
            try {
                if (this.e) {
                    this.a.a.C0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.z0(this);
    }
}
