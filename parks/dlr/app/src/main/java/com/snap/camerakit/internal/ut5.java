package com.snap.camerakit.internal;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ut5 extends i5 {
    public final String a;

    public ut5(String str) {
        vc0.j(str, "apiToken");
        this.a = str;
    }

    @Override // com.snap.camerakit.internal.i5
    public final void a(up upVar, Executor executor, m02 m02Var) {
        vc0.j(executor, "appExecutor");
        jg1 jg1Var = new jg1();
        jg1Var.b(mz3.e, "Bearer " + this.a);
        m02Var.a(jg1Var);
    }
}
