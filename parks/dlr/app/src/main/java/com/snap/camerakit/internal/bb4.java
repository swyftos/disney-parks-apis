package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bb4 implements Runnable {
    public final /* synthetic */ x20 a;

    public bb4(x20 x20Var) {
        this.a = x20Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.a.j.a(uf3.INFO, "Terminated");
        x20 x20Var = this.a;
        ij0 ij0Var = x20Var.e;
        ij0Var.b.j.C.remove(x20Var);
        lh.a(ij0Var.b.j.Q.b, x20Var);
        wn1.i(ij0Var.b.j);
    }
}
