package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class su5 implements pq2 {
    public final /* synthetic */ s46 a;

    public su5(s46 s46Var) {
        this.a = s46Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Throwable th = (Throwable) obj;
        vc0.j(th, "error");
        if (!((Boolean) this.a.c.a(th)).booleanValue()) {
            return wj0.d(th);
        }
        s46 s46Var = this.a;
        return new pp4(s46Var.a).g(new uk5(s46Var));
    }
}
