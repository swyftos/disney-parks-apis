package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n65 implements pq2 {
    public final /* synthetic */ l61 a;

    public n65(l61 l61Var) {
        this.a = l61Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        return new y56(Boolean.valueOf(!((Boolean) obj).booleanValue()), Long.valueOf(this.a.i.a(TimeUnit.MILLISECONDS)));
    }
}
