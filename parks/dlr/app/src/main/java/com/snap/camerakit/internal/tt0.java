package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tt0 extends ec2 implements hc {
    public final /* synthetic */ int b;
    public final /* synthetic */ int[] c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt0(int i, int[] iArr) {
        super(0);
        this.b = i;
        this.c = iArr;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glGetShaderiv(this.b, 35713, this.c, 0);
        return u92.a;
    }
}
