package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ol1 implements n3 {
    public final /* synthetic */ u52 a;

    public ol1(u52 u52Var) {
        this.a = u52Var;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.fv3] */
    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        List list = (List) obj;
        lv2 lv2Var = (lv2) obj2;
        vc0.j(list, "lenses");
        vc0.j(lv2Var, "priority");
        return list.isEmpty() ? y7.a : (List) this.a.a.a(list, lv2Var);
    }
}
