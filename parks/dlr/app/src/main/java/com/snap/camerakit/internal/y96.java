package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y96 implements mo2 {
    public final /* synthetic */ s6 a;

    public y96(s6 s6Var) {
        this.a = s6Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        u46 u46Var = (u46) obj;
        vc0.j(u46Var, "<name for destructuring parameter 0>");
        long j = u46Var.b;
        s6 s6Var = this.a;
        s6Var.b.a(new r56("lens.core_loading_latency", s6Var.c.a(TimeUnit.MILLISECONDS), j));
    }
}
