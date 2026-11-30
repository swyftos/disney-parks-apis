package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g2 implements n3 {
    public static final g2 a = new g2();

    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj;
        di3 di3Var = (di3) obj2;
        vc0.j(concurrentHashMap, "map");
        vc0.j(di3Var, "action");
        concurrentHashMap.put(di3Var.getClass(), di3Var);
        return concurrentHashMap;
    }
}
