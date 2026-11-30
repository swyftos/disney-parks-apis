package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zd0 extends ec2 implements hx {
    public final /* synthetic */ my0 b;
    public final /* synthetic */ ArrayList c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd0(my0 my0Var, ArrayList arrayList) {
        super(1);
        this.b = my0Var;
        this.c = arrayList;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "applied");
        this.b.i(this.c, list);
        return u92.a;
    }
}
