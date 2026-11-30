package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fo3 extends y22 {
    public static final fo3 c = new fo3();

    @Override // com.snap.camerakit.internal.y22
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            ud0.c(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ud0.g(e);
        }
        return m16.INSTANCE;
    }

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        return new hd3();
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 l(Runnable runnable) {
        ud0.c(runnable).run();
        return m16.INSTANCE;
    }
}
