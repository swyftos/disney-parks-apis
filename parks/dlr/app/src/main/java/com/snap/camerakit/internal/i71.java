package com.snap.camerakit.internal;

import android.view.MotionEvent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i71 extends ec2 implements hc {
    public static final i71 b = new i71();

    public i71() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        try {
            return MotionEvent.class.getMethod("setDownTime", Long.TYPE);
        } catch (Throwable unused) {
            return null;
        }
    }
}
