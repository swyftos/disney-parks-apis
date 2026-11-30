package com.snap.camerakit.internal;

import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f24 extends ec2 implements hx {
    public final /* synthetic */ HashMap b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f24(HashMap map) {
        super(1);
        this.b = map;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "it");
        return (String) this.b.get(gp0Var.a.a);
    }
}
