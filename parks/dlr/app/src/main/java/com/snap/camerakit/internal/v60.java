package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v60 extends ec2 implements fv3 {
    public final /* synthetic */ d11 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v60(d11 d11Var) {
        super(2);
        this.b = d11Var;
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        List list = (List) obj;
        lv2 lv2Var = (lv2) obj2;
        vc0.j(list, "lenses");
        vc0.j(lv2Var, "priority");
        return sf3.b(list, lv2Var, new nw(this.b));
    }
}
