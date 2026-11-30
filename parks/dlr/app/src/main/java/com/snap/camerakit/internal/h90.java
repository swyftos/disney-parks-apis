package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h90 extends ec2 implements hc {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h90(int i) {
        super(0);
        this.b = i;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glEnableVertexAttribArray(this.b);
        return u92.a;
    }
}
