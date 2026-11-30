package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a05 implements yd1 {
    public final g56 a;
    public final ip2 b;

    public a05(g56 g56Var, ip2 ip2Var) {
        this.a = g56Var;
        this.b = ip2Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return new c54((cs1) this.a.get(), (cs1) this.b.get());
    }
}
