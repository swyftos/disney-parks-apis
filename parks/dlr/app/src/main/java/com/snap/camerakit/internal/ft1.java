package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ft1 extends rc1 {
    public final md f;
    public Object g;
    public boolean h;

    public ft1(ik3 ik3Var, md mdVar) {
        super(ik3Var);
        this.f = mdVar;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.d) {
            return;
        }
        if (this.e != 0) {
            this.a.a(obj);
            return;
        }
        try {
            if (this.h) {
                boolean zA = this.f.a(this.g, obj);
                this.g = obj;
                if (zA) {
                    return;
                }
            } else {
                this.h = true;
                this.g = obj;
            }
            this.a.a(obj);
        } catch (Throwable th) {
            lc4.a(th);
            this.b.c();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        while (true) {
            Object objPoll = this.c.poll();
            if (objPoll == null) {
                return null;
            }
            if (!this.h) {
                this.h = true;
                this.g = objPoll;
                return objPoll;
            }
            if (!this.f.a(this.g, objPoll)) {
                this.g = objPoll;
                return objPoll;
            }
            this.g = objPoll;
        }
    }
}
