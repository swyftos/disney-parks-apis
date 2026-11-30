package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rd1 implements pq2 {
    public final /* synthetic */ a5 a;
    public final /* synthetic */ bd4 b;
    public final /* synthetic */ qy2 c;

    public rd1(a5 a5Var, bd4 bd4Var, qy2 qy2Var) {
        this.a = a5Var;
        this.b = bd4Var;
        this.c = qy2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        l0 l0Var = (l0) obj;
        vc0.j(l0Var, "firstFrameReady");
        return bd4.l(0L, 1L, TimeUnit.SECONDS, this.a.g).x0(new jj0(this.c, l0Var)).f0().q0(new vt0(l0Var)).e0(this.b.P(wu.class).e(new p31(l0Var)));
    }
}
