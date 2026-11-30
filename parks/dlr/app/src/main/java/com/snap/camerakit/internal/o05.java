package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o05 extends wm1 implements o91 {
    public final b31 f;

    public o05(ku3 ku3Var, b31 b31Var) {
        super(ku3Var);
        this.f = b31Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (c(obj)) {
            return;
        }
        this.b.a(1L);
    }

    @Override // com.snap.camerakit.internal.o91
    public final boolean c(Object obj) {
        if (this.d) {
            return false;
        }
        if (this.e != 0) {
            this.a.a((Object) null);
            return true;
        }
        try {
            boolean zB = this.f.b(obj);
            if (zB) {
                this.a.a(obj);
            }
            return zB;
        } catch (Throwable th) {
            lc4.a(th);
            this.b.b();
            a(th);
            return true;
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        so1 so1Var = this.c;
        b31 b31Var = this.f;
        while (true) {
            Object objPoll = so1Var.poll();
            if (objPoll == null) {
                return null;
            }
            if (b31Var.b(objPoll)) {
                return objPoll;
            }
            if (this.e == 2) {
                so1Var.a(1L);
            }
        }
    }
}
