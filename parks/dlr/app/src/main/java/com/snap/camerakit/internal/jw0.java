package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jw0 extends lm {
    public final /* synthetic */ a61 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw0(nd0 nd0Var, a61 a61Var, String str) {
        super(nd0Var);
        this.b = a61Var;
        this.c = str;
    }

    @Override // com.snap.camerakit.internal.ax, com.snap.camerakit.internal.nd0
    public final void c(p30 p30Var, jg1 jg1Var) {
        cs1 cs1Var = this.b.a;
        String str = this.c + " call request headers: " + jg1Var;
        long jA = this.b.b.a(TimeUnit.MILLISECONDS);
        vc0.j(str, "message");
        cs1Var.a(new ag5(d65.VERBOSE, "RemoteServices", str, jA));
        this.a.c(new rl0(p30Var, this.b, this.c), jg1Var);
    }
}
