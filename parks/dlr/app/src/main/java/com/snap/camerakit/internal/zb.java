package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zb implements pq2 {
    public static final zb a = new zb();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj;
        vc0.j(concurrentHashMap, "it");
        return concurrentHashMap.values();
    }
}
