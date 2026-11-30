package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vn1 extends ec2 implements hc {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn1(int i, int i2) {
        super(0);
        this.b = i;
        this.c = i2;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glTexParameteri(36197, this.b, this.c);
        return u92.a;
    }
}
