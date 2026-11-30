package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n76 extends ec2 implements hc {
    public final /* synthetic */ int[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n76(int[] iArr) {
        super(0);
        this.b = iArr;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glDeleteTextures(1, this.b, 0);
        return u92.a;
    }
}
