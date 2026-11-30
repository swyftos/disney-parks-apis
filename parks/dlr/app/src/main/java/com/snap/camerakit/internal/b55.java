package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.ViewLayoutModifier;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b55 implements ViewLayoutModifier {
    private final List<zg1> a;
    private final sc3 b;
    private final nj1 c;

    public b55(List<zg1> list, sc3 sc3Var) {
        vc0.j(list, "widgets");
        vc0.j(sc3Var, "qualifiedSchedulers");
        this.a = list;
        this.b = sc3Var;
        this.c = new nj1();
    }
}
