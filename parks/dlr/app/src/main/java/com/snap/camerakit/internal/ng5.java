package com.snap.camerakit.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ng5 implements pq2 {
    public final /* synthetic */ l61 a;

    public ng5(l61 l61Var) {
        this.a = l61Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "it");
        list.add(new y56(Boolean.FALSE, Long.valueOf(this.a.i.a(TimeUnit.MILLISECONDS))));
        return Long.valueOf(w85.a(list));
    }
}
