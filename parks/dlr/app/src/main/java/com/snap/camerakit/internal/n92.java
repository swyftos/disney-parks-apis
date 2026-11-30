package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n92 implements b31 {
    public final /* synthetic */ kw0 a;

    public n92(kw0 kw0Var) {
        this.a = kw0Var;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        Map map = (Map) obj;
        vc0.j(map, "services");
        return map.containsKey(this.a);
    }
}
