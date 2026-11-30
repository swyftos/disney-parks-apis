package com.snap.camerakit.internal;

import android.opengl.Matrix;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class y50 {
    public static final void a(f55 f55Var, float f, float f2, boolean z, float f3, float f4, boolean z2) {
        float f5 = (z2 ? f4 / f3 : f3 / f4) / (z ? f2 / f : f / f2);
        y56 y56Var = z2 ? new y56(Float.valueOf(Math.max(f5, 1.0f)), Float.valueOf(Math.max(1.0f / f5, 1.0f))) : new y56(Float.valueOf(Math.max(1.0f / f5, 1.0f)), Float.valueOf(Math.max(f5, 1.0f)));
        float fFloatValue = ((Number) y56Var.a).floatValue();
        float fFloatValue2 = ((Number) y56Var.b).floatValue();
        float f6 = (1.0f - fFloatValue) * 0.5f;
        float f7 = (1.0f - fFloatValue2) * 0.5f;
        f55Var.getClass();
        float[] fArrB = se.b();
        try {
            f55Var.a.getClass();
            Matrix.setIdentityM(fArrB, 0);
            f55Var.a.getClass();
            Matrix.scaleM(fArrB, 0, fFloatValue, fFloatValue2, 1.0f);
            f55Var.d(fArrB);
            se.a(fArrB);
            f55Var.a(f6, f7);
        } catch (Throwable th) {
            se.a(fArrB);
            throw th;
        }
    }
}
