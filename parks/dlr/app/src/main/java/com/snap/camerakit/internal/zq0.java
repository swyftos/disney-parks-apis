package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class zq0 extends AtomicLong implements ku3, at0 {
    public final ku3 a;
    public at0 b;
    public Object c;
    public long d;

    public zq0(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        long j2;
        if (xc1.b(j)) {
            do {
                j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, -9223372036854775807L)) {
                        this.a.a(this.c);
                        this.a.a();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j2, vl3.a(j2, j)));
            this.b.a(j);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.b.b();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.b, at0Var)) {
            this.b = at0Var;
            this.a.d(this);
        }
    }
}
