package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tp4 implements yd1 {
    public final do2 a;

    public tp4(do2 do2Var) {
        this.a = do2Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Set set = (Set) this.a.get();
        vc0.j(set, "filterRequestSingleTransformers");
        d56 d56VarA = am.a(set);
        vc0.j(d56VarA, "filterRequestTransformer");
        sl4 sl4Var = new sl4();
        sl4Var.a = d56VarA;
        return new p55(sl4Var.b, sl4Var.c);
    }
}
