package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dr4 implements n3 {
    public static final dr4 a = new dr4();

    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        Set set = (Set) obj;
        y56 y56Var = (y56) obj2;
        vc0.j(set, "accumulated");
        vc0.j(y56Var, "next");
        set.add(y56Var);
        return set;
    }
}
