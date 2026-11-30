package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tx1 extends ec2 implements hc {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx1(int i) {
        super(0);
        this.b = i;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glUniform1i(this.b, 0);
        return u92.a;
    }
}
