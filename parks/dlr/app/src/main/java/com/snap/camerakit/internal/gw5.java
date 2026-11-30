package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gw5 implements b31 {
    public static final gw5 a = new gw5();

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        wb0 wb0Var = (wb0) obj;
        vc0.j(wb0Var, "it");
        Set set = ds0.a;
        return rn.r(wb0Var.c, "http:", false) || rn.r(wb0Var.c, "https:", false);
    }
}
