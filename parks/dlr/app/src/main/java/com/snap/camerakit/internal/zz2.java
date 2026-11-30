package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zz2 extends AtomicReference implements ku3, at0 {
    public final rp2 a;
    public final int b;
    public final int c;
    public t83 d;
    public long e;
    public volatile boolean f;
    public int g;

    public zz2(rp2 rp2Var, int i) {
        this.a = rp2Var;
        this.b = i;
        this.c = i - (i >> 2);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.g != 2) {
            this.d.offer(obj);
        }
        this.a.c();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        xc1.a(this);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a((AtomicReference) this, at0Var)) {
            if (at0Var instanceof so1) {
                so1 so1Var = (so1) at0Var;
                int iA = so1Var.a(7);
                if (iA == 1) {
                    this.g = iA;
                    this.d = so1Var;
                    this.f = true;
                    this.a.c();
                    return;
                }
                if (iA == 2) {
                    this.g = iA;
                    this.d = so1Var;
                    at0Var.a(this.b);
                    return;
                }
            }
            this.d = new nl3(this.b);
            at0Var.a(this.b);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        rp2 rp2Var = this.a;
        if (rp2Var.e.e(th)) {
            this.f = true;
            rp2Var.c();
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.f = true;
        this.a.c();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (this.g != 1) {
            long j2 = this.e + j;
            if (j2 >= this.c) {
                this.e = 0L;
                ((at0) get()).a(j2);
            } else {
                this.e = j2;
            }
        }
    }
}
