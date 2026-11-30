package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rc1 implements ik3, lp {
    public final ik3 a;
    public gc0 b;
    public lp c;
    public boolean d;
    public int e;

    public rc1(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public void a(Throwable th) {
        if (this.d) {
            ud0.g(th);
        } else {
            this.d = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.b, gc0Var)) {
            this.b = gc0Var;
            if (gc0Var instanceof lp) {
                this.c = (lp) gc0Var;
            }
            this.a.c(this);
        }
    }

    public void clear() {
        this.c.clear();
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.snap.camerakit.internal.ik3
    public void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.me1
    public int a(int i) {
        lp lpVar = this.c;
        if (lpVar == null || (i & 4) != 0) {
            return 0;
        }
        int iA = lpVar.a(i);
        if (iA != 0) {
            this.e = iA;
        }
        return iA;
    }
}
