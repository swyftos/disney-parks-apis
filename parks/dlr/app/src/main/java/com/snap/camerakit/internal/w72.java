package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w72 extends ec2 implements hc {
    public final /* synthetic */ int b;
    public final /* synthetic */ float[] c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w72(int i, float[] fArr) {
        super(0);
        this.b = i;
        this.c = fArr;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glUniformMatrix4fv(this.b, 1, false, this.c, 0);
        return u92.a;
    }
}
