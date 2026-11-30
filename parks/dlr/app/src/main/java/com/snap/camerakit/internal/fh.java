package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fh implements pq2 {
    public final /* synthetic */ wk2 a;

    public fh(wk2 wk2Var) {
        this.a = wk2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        this.a.getClass();
        return new y56(bool, Long.valueOf(ec6.a.a(TimeUnit.MILLISECONDS)));
    }
}
