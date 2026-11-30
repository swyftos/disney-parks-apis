package com.snap.camerakit.internal;

import android.graphics.Matrix;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zf1 extends ec2 implements fv3 {
    public static final zf1 b = new zf1();

    public zf1() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        Matrix matrix = new Matrix();
        matrix.setScale(fFloatValue, fFloatValue2);
        return matrix;
    }
}
