package com.snap.camerakit.internal;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fs2 extends ec2 implements hc {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FloatBuffer d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs2(int i, int i2, FloatBuffer floatBuffer) {
        super(0);
        this.b = i;
        this.c = i2;
        this.d = floatBuffer;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        GLES20.glVertexAttribPointer(this.b, this.c, 5126, false, 0, (Buffer) this.d);
        return u92.a;
    }
}
