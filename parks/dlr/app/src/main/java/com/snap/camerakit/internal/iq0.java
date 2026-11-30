package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iq0 extends p21 {
    public final ra3 f;
    public final uy0 g;
    public Object h;
    public boolean i;

    public iq0(o91 o91Var, ra3 ra3Var, uy0 uy0Var) {
        super(o91Var);
        this.f = ra3Var;
        this.g = uy0Var;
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
            return this.a.c(obj);
        }
        try {
            this.f.getClass();
            if (this.i) {
                boolean zA = this.g.a(this.h, obj);
                this.h = obj;
                if (zA) {
                    return false;
                }
            } else {
                this.i = true;
                this.h = obj;
            }
            this.a.a(obj);
            return true;
        } catch (Throwable th) {
            lc4.a(th);
            this.b.b();
            a(th);
            return true;
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        while (true) {
            Object objPoll = this.c.poll();
            if (objPoll == null) {
                return null;
            }
            this.f.getClass();
            if (!this.i) {
                this.i = true;
                this.h = objPoll;
                return objPoll;
            }
            if (!this.g.a(this.h, objPoll)) {
                this.h = objPoll;
                return objPoll;
            }
            this.h = objPoll;
            if (this.e != 1) {
                this.b.a(1L);
            }
        }
    }
}
