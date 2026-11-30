package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q45 extends ec2 implements hc {
    public static final q45 b = new q45();

    public q45() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return new Handler(Looper.getMainLooper());
    }
}
