package com.snap.camerakit.internal;

import android.opengl.GLES20;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class ha4 extends an implements hx {
    public static final ha4 i = new ha4();

    public ha4() {
        super(1, zy1.a, GLES20.class, "glGetString", "glGetString(I)Ljava/lang/String;", 0);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        return GLES20.glGetString(((Number) obj).intValue());
    }
}
