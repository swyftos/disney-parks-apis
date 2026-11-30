package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ko0 implements pq2 {
    public final /* synthetic */ my0 a;
    public final /* synthetic */ List b;

    public ko0(my0 my0Var, List list) {
        this.a = my0Var;
        this.b = list;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "applied");
        my0 my0Var = this.a;
        List list2 = this.b;
        my0Var.getClass();
        return my0.f(list, list2);
    }
}
