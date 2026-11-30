package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hk3 implements pq2 {
    public final /* synthetic */ bd4 a;

    public hk3(bd4 bd4Var) {
        this.a = bd4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "lenses");
        return this.a.n(sv3.LATEST).A(new g93(list));
    }
}
