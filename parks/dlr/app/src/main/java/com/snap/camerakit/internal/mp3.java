package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mp3 implements mo2 {
    public final /* synthetic */ tz3 a;

    public mp3(tz3 tz3Var) {
        this.a = tz3Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        xj4 xj4Var = (xj4) obj;
        vc0.j(xj4Var, "event");
        if (xj4Var instanceof q74) {
            tz3 tz3Var = this.a;
            cs1 cs1Var = tz3Var.b;
            q74 q74Var = (q74) xj4Var;
            long jA = tz3Var.c.a(TimeUnit.MILLISECONDS);
            cs1Var.a(new ws2(q74Var.a.a, q74Var.t, q74Var.b, q74Var.q, q74Var.c, q74Var.r, q74Var.g, q74Var.h, q74Var.i, q74Var.j, q74Var.s, q74Var.d, q74Var.k, q74Var.l, q74Var.m, q74Var.n, q74Var.e, q74Var.f, q74Var.o, q74Var.p, jA));
        }
    }
}
