package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tw extends AtomicLong implements ku3, at0 {
    public final ku3 a;
    public long b;
    public at0 c;

    public tw(ku3 ku3Var, long j) {
        this.a = ku3Var;
        this.b = j;
        lazySet(j);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        long j = this.b;
        if (j > 0) {
            long j2 = j - 1;
            this.b = j2;
            this.a.a(obj);
            if (j2 == 0) {
                this.c.b();
                this.a.a();
            }
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.c.b();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.c, at0Var)) {
            if (this.b != 0) {
                this.c = at0Var;
                this.a.d(this);
            } else {
                at0Var.b();
                ku3 ku3Var = this.a;
                ku3Var.d(bd0.INSTANCE);
                ku3Var.a();
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.b > 0) {
            this.b = 0L;
            this.a.a(th);
        } else {
            ud0.g(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.b > 0) {
            this.b = 0L;
            this.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        long j2;
        long jMin;
        if (xc1.b(j)) {
            do {
                j2 = get();
                if (j2 == 0) {
                    return;
                } else {
                    jMin = Math.min(j2, j);
                }
            } while (!compareAndSet(j2, j2 - jMin));
            this.c.a(jMin);
        }
    }
}
