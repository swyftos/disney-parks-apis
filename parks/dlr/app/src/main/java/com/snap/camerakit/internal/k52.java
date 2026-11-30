package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class k52 implements el1 {
    public final int a;
    public final int b;
    public final t70 c;

    public k52(ar0 ar0Var, th4 th4Var) {
        t70 t70Var = ar0Var.b;
        this.c = t70Var;
        t70Var.l(12);
        int iS = t70Var.s();
        if ("audio/raw".equals(th4Var.l)) {
            int iB = up3.b(th4Var.A, th4Var.y);
            if (iS == 0 || iS % iB != 0) {
                LogInstrumentation.w("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iB + ", stsz sample size: " + iS);
                iS = iB;
            }
        }
        this.a = iS == 0 ? -1 : iS;
        this.b = t70Var.s();
    }

    @Override // com.snap.camerakit.internal.el1
    public final int a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.el1
    public final int b() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.el1
    public final int c() {
        int i = this.a;
        return i == -1 ? this.c.s() : i;
    }
}
