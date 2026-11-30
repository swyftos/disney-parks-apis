package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ia implements yd1 {
    public final qz2 a;
    public final kv5 b;
    public final z1 c;

    public ia(qz2 qz2Var, kv5 kv5Var, z1 z1Var) {
        this.a = qz2Var;
        this.b = kv5Var;
        this.c = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return new w90((m53) this.a.get(), new a5(new l2("remoteApiSpecsProvider"), ((yq5) this.c.get()).a), (gs5) this.b.get(), ec6.a);
    }
}
