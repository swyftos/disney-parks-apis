package com.snap.camerakit.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qs2 implements pq2 {
    public final /* synthetic */ Map a;

    public qs2(Map map) {
        this.a = map;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        vc0.j(objArr, "results");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : objArr) {
            vc0.g(obj2, "null cannot be cast to non-null type kotlin.Pair<com.snap.camerakit.lenses.core.FilterApplicator.FilterRequest, com.snap.camerakit.lenses.core.CoreResourceManager.Response>{ com.snap.camerakit.lenses.core.DefaultFilterApplicatorKt.CoreResource }");
            y56 y56Var = (y56) obj2;
            st1 st1Var = (st1) y56Var.a;
            k1 k1Var = (k1) y56Var.b;
            Set<gc0> set = (Set) this.a.get(st1Var.a.a);
            if (set != null) {
                for (gc0 gc0Var : set) {
                    if (!vc0.f(gc0Var, k1Var)) {
                        gc0Var.c();
                    }
                }
            }
            linkedHashMap.put(st1Var, k1Var);
        }
        return linkedHashMap;
    }
}
