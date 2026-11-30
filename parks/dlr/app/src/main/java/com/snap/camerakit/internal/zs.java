package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Looper;
import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zs {
    public final LSCoreManagerWrapper a;
    public final Handler b;
    public final long c;

    public zs(LSCoreManagerWrapper lSCoreManagerWrapper) {
        this.a = lSCoreManagerWrapper;
        Looper looperMyLooper = Looper.myLooper();
        this.b = looperMyLooper != null ? new Handler(looperMyLooper) : null;
        this.c = Thread.currentThread().getId();
    }
}
