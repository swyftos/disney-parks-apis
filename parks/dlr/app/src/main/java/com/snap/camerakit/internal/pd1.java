package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pd1 extends ec2 implements hc {
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd1(int i, String str) {
        super(0);
        this.b = i;
        this.c = str;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glShaderSource(this.b, this.c);
        return u92.a;
    }
}
