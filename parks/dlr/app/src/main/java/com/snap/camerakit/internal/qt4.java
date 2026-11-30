package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qt4 extends ec2 implements hc {
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt4(float f, float f2, float f3, float f4) {
        super(0);
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glClearColor(this.b, this.c, this.d, this.e);
        return u92.a;
    }
}
