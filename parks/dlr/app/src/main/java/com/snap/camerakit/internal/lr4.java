package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lr4 extends AtomicReference implements ku3 {
    public final m15 a;
    public final long b;
    public final int c;
    public volatile t83 d;
    public volatile boolean e;
    public int f;

    public lr4(m15 m15Var, long j, int i) {
        this.a = m15Var;
        this.b = j;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        m15 m15Var = this.a;
        if (this.b == m15Var.j) {
            if (this.f != 0 || this.d.offer(obj)) {
                m15Var.c();
            } else {
                a((Throwable) new i16("Queue full?!"));
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this, at0Var)) {
            if (at0Var instanceof so1) {
                so1 so1Var = (so1) at0Var;
                int iA = so1Var.a(7);
                if (iA == 1) {
                    this.f = iA;
                    this.d = so1Var;
                    this.e = true;
                    this.a.c();
                    return;
                }
                if (iA == 2) {
                    this.f = iA;
                    this.d = so1Var;
                    at0Var.a(this.c);
                    return;
                }
            }
            this.d = new nl3(this.c);
            at0Var.a(this.c);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        m15 m15Var = this.a;
        if (this.b == m15Var.j) {
            gu3 gu3Var = m15Var.e;
            gu3Var.getClass();
            if (z14.d(gu3Var, th)) {
                m15Var.g.b();
                m15Var.d = true;
                this.e = true;
                m15Var.c();
                return;
            }
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        m15 m15Var = this.a;
        if (this.b == m15Var.j) {
            this.e = true;
            m15Var.c();
        }
    }
}
