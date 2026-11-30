package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ld2 implements yd1 {
    public final qz2 a;
    public final z1 b;
    public final kv5 c;

    public ld2(qz2 qz2Var, kv5 kv5Var, z1 z1Var) {
        this.a = qz2Var;
        this.b = z1Var;
        this.c = kv5Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        m53 m53Var = (m53) this.a.get();
        yq5 yq5Var = (yq5) this.b.get();
        return new h40(m53Var, new a5(new l2("landmarkersUriDataHandlerFactory"), yq5Var.a), (gs5) this.c.get());
    }
}
