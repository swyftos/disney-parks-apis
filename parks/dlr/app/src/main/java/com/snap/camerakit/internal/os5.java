package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class os5 implements pq2 {
    public static final os5 a = new os5();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Set set = (Set) obj;
        vc0.j(set, "it");
        return Boolean.valueOf(!set.isEmpty());
    }
}
