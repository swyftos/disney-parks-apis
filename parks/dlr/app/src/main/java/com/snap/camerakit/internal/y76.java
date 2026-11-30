package com.snap.camerakit.internal;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y76 extends ec2 implements hc {
    public static final y76 b = new y76();

    public y76() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return Looper.getMainLooper();
    }
}
