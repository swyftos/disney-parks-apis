package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jc0 implements pq2 {
    public final /* synthetic */ jf3 a;
    public final /* synthetic */ qa1 b;

    public jc0(jf3 jf3Var, qa1 qa1Var) {
        this.a = jf3Var;
        this.b = qa1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((gp0) obj, "lens");
        return this.a.a.c(new fl2(new n7(this.b, sl0.a), y61.c, false));
    }
}
