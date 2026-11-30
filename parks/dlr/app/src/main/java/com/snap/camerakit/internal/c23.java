package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c23 extends ec2 implements hc {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c23(int i, int i2, int i3, int i4) {
        super(0);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glViewport(this.b, this.c, this.d, this.e);
        return u92.a;
    }
}
