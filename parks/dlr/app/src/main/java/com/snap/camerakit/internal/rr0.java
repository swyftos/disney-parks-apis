package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rr0 implements mo2 {
    public final /* synthetic */ rr0 a;

    public rr0(rr0 rr0Var) {
        this.a = rr0Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) throws Throwable {
        u92 u92Var;
        Throwable th = (Throwable) obj;
        vc0.j(th, "error");
        if (th instanceof zv0) {
            fu0.a.d("DefaultSession", th, "Ignored error that client cannot handle", new Object[0]);
            return;
        }
        rr0 rr0Var = this.a;
        if (rr0Var != null) {
            rr0Var.accept(th);
            u92Var = u92.a;
        } else {
            u92Var = null;
        }
        if (u92Var == null) {
            throw th;
        }
    }
}
