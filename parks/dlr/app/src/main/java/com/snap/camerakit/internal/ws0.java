package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ws0 implements yd1 {
    public final yd1 a;
    public final yd1 b;

    public ws0(yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        String str = (String) this.a.get();
        hc hcVar = (hc) this.b.get();
        vc0.j(str, "sessionId");
        vc0.j(hcVar, "networkTransportProvider");
        return new x45(str, hcVar);
    }
}
