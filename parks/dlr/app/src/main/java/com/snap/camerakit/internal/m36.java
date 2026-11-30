package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m36 extends rc1 {
    public final b31 f;

    public m36(ik3 ik3Var, b31 b31Var) {
        super(ik3Var);
        this.f = b31Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.e != 0) {
            this.a.a((Object) null);
            return;
        }
        try {
            if (this.f.b(obj)) {
                this.a.a(obj);
            }
        } catch (Throwable th) {
            lc4.a(th);
            this.b.c();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        Object objPoll;
        do {
            objPoll = this.c.poll();
            if (objPoll == null) {
                break;
            }
        } while (!this.f.b(objPoll));
        return objPoll;
    }
}
