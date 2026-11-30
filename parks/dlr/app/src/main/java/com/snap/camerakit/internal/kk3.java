package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kk3 implements cd1 {
    public final AtomicLong a = new AtomicLong();

    @Override // com.snap.camerakit.internal.cd1
    public final void a() {
        this.a.getAndAdd(1L);
    }
}
