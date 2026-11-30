package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zx5 implements n3 {
    public static final zx5 a = new zx5();

    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        Set set = (Set) obj;
        sz0 sz0Var = (sz0) obj2;
        vc0.j(set, "touchSupportedTurnOn");
        vc0.j(sz0Var, "event");
        if ((sz0Var instanceof k50) && ((k50) sz0Var).b.b) {
            return bu5.e(set, sz0Var);
        }
        if (!(sz0Var instanceof wu)) {
            return set;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : set) {
            if (!vc0.f(((k50) obj3).a, ((wu) sz0Var).a)) {
                arrayList.add(obj3);
            }
        }
        return wy4.r(arrayList);
    }
}
