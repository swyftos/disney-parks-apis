package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class se {
    public static final x4.i a = new x4.i(10);

    public static final void a(float[] fArr) {
        boolean z = fArr.length == 16;
        if (xn0.a && !z) {
            throw new AssertionError("Assertion failed");
        }
        a.a(fArr);
    }

    public static final float[] b() {
        float[] fArr = (float[]) a.acquire();
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[16];
        fu0.a.f("MatrixFloatArrays", "Could not obtain a float array from the pool, there might be un-recycled instances!", new Object[0]);
        return fArr2;
    }
}
