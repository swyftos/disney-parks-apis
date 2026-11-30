package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yg implements pq2 {
    public final /* synthetic */ l61 a;

    public yg(l61 l61Var) {
        this.a = l61Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        return new y56(bool, Long.valueOf(this.a.i.a(TimeUnit.MILLISECONDS)));
    }
}
