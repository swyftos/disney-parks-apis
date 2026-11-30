package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rw0 {
    public static final gm0 a(sj sjVar, int i, int i2) {
        float f = i;
        float f2 = (sjVar.c * 0.1f) / f;
        float f3 = i2;
        float f4 = (sjVar.d * 0.2f) / f3;
        float f5 = (sjVar.a / f) - f2;
        float fMax = f5 >= 1.0f ? 0.0f : Math.max(f5, 0.0f);
        float f6 = (sjVar.b / f3) - f4;
        float fMax2 = f6 >= 1.0f ? 0.0f : Math.max(f6, 0.0f);
        float f7 = ((sjVar.c + sjVar.a) / f) + f2;
        float fMin = f7 <= fMax ? 1.0f : Math.min(f7, 1.0f);
        float f8 = ((sjVar.d + sjVar.b) / f3) + f4;
        float fMin2 = f8 <= fMax2 ? 1.0f : Math.min(f8, 1.0f);
        return (fMax == 0.0f && fMax2 == 0.0f && fMin == 1.0f && fMin2 == 1.0f) ? bc0.a : new y10(fMax, fMax2, fMin, fMin2);
    }
}
