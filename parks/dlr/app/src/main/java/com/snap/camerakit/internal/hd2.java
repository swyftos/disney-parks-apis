package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hd2 extends z62 implements ik3 {
    public final ik3 a;
    public final jz4 b;
    public gc0 c;
    public lp d;
    public boolean e;

    public hd2(ik3 ik3Var, jz4 jz4Var) {
        this.a = ik3Var;
        this.b = jz4Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            if (gc0Var instanceof lp) {
                this.d = (lp) gc0Var;
            }
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.d.clear();
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    public final void k() {
        if (compareAndSet(0, 1)) {
            try {
                this.b.run();
            } catch (Throwable th) {
                lc4.a(th);
                ud0.g(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.o();
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        Object objPoll = this.d.poll();
        if (objPoll == null && this.e) {
            k();
        }
        return objPoll;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.a.a(th);
        k();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.a.a();
        k();
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        lp lpVar = this.d;
        if (lpVar == null || (i & 4) != 0) {
            return 0;
        }
        int iA = lpVar.a(i);
        if (iA != 0) {
            this.e = iA == 1;
        }
        return iA;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.c();
        k();
    }
}
