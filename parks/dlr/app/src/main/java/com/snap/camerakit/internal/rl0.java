package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rl0 extends k70 {
    public final /* synthetic */ a61 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl0(p30 p30Var, a61 a61Var, String str) {
        super(p30Var);
        this.b = a61Var;
        this.c = str;
    }

    @Override // com.snap.camerakit.internal.k70, com.snap.camerakit.internal.p30
    public final void b(jg1 jg1Var) {
        vc0.j(jg1Var, "headers");
        this.a.b(jg1Var);
        cs1 cs1Var = this.b.a;
        String str = this.c + " call response headers: " + jg1Var;
        long jA = this.b.b.a(TimeUnit.MILLISECONDS);
        vc0.j(str, "message");
        cs1Var.a(new ag5(d65.VERBOSE, "RemoteServices", str, jA));
    }

    @Override // com.snap.camerakit.internal.k70, com.snap.camerakit.internal.p30
    public final void c(lg2 lg2Var, jg1 jg1Var) {
        vc0.j(lg2Var, "status");
        vc0.j(jg1Var, "trailers");
        this.a.c(lg2Var, jg1Var);
        cs1 cs1Var = this.b.a;
        String str = this.c + " call response status code: " + lg2Var.a.b();
        long jA = this.b.b.a(TimeUnit.MILLISECONDS);
        vc0.j(str, "message");
        cs1Var.a(new ag5(d65.VERBOSE, "RemoteServices", str, jA));
    }
}
