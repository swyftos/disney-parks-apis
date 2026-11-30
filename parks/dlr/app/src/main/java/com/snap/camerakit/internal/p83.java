package com.snap.camerakit.internal;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p83 implements ku3, gc0 {
    public final p1 a;
    public final y7 b;
    public at0 c;
    public long d;
    public boolean e;

    public p83(p1 p1Var, y7 y7Var) {
        this.a = p1Var;
        this.b = y7Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        long j = this.d;
        if (j != 0) {
            this.d = j + 1;
            return;
        }
        this.e = true;
        this.c.b();
        this.c = xc1.CANCELLED;
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.b();
        this.c = xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.c, at0Var)) {
            this.c = at0Var;
            this.a.c(this);
            at0Var.a(1L);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c == xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.e) {
            ud0.g(th);
            return;
        }
        this.e = true;
        this.c = xc1.CANCELLED;
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.c = xc1.CANCELLED;
        if (this.e) {
            return;
        }
        this.e = true;
        y7 y7Var = this.b;
        if (y7Var != null) {
            this.a.b(y7Var);
        } else {
            this.a.a(new NoSuchElementException());
        }
    }
}
