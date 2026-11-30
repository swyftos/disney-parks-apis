package com.snap.camerakit.internal;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uz2 implements Runnable {
    public final /* synthetic */ qk3 a;

    public uz2(qk3 qk3Var) {
        this.a = qk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getClass();
        qk3 qk3Var = this.a;
        qk3Var.o.execute(qk3Var.t);
        synchronized (this.a.k) {
            qk3 qk3Var2 = this.a;
            qk3Var2.C = IntCompanionObject.MAX_VALUE;
            qk3Var2.u();
        }
        this.a.getClass();
    }
}
