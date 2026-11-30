package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wm1 implements ku3, so1 {
    public final ku3 a;
    public at0 b;
    public so1 c;
    public boolean d;
    public int e;

    public wm1(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.d) {
            ud0.g(th);
        } else {
            this.d = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.b.b();
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.c.clear();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.b, at0Var)) {
            this.b = at0Var;
            if (at0Var instanceof so1) {
                this.c = (so1) at0Var;
            }
            this.a.d(this);
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.me1
    public int a(int i) {
        so1 so1Var = this.c;
        if (so1Var == null || (i & 4) != 0) {
            return 0;
        }
        int iA = so1Var.a(i);
        if (iA != 0) {
            this.e = iA;
        }
        return iA;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        this.b.a(j);
    }
}
