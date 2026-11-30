package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ko extends ec2 implements hc {
    public ko() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glDrawArrays(5, 0, 4);
        return u92.a;
    }
}
