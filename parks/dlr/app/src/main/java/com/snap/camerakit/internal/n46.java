package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n46 extends ec2 implements fv3 {
    public static final n46 b = new n46();

    public n46() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        List list = (List) obj;
        lv2 lv2Var = (lv2) obj2;
        vc0.j(list, "lenses");
        vc0.j(lv2Var, "priority");
        return sf3.b(list, lv2Var, k53.b);
    }
}
