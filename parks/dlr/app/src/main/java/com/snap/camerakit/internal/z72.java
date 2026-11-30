package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class z72 {
    public static yr1 a(int i, int i2, long j, float[] fArr, float[] fArr2, int i3, int i4, int i5, int i6, float f, float f2, int i7, boolean z, wt0 wt0Var) {
        vc0.j(fArr, "textureTransform");
        vc0.j(fArr2, "viewTransform");
        vc0.j(wt0Var, "processingMode");
        yr1 yr1Var = (yr1) uh2.b.acquire();
        if (yr1Var == null) {
            yr1Var = new yr1();
        }
        yr1Var.a = i;
        yr1Var.b = i2;
        yr1Var.c = j;
        yr1Var.d = fArr;
        yr1Var.e = fArr2;
        yr1Var.f = i3;
        yr1Var.g = i4;
        yr1Var.h = i5;
        yr1Var.i = i6;
        yr1Var.j = f;
        yr1Var.k = f2;
        yr1Var.l = i7;
        yr1Var.m = z;
        yr1Var.n = wt0Var;
        yr1Var.o = false;
        return yr1Var;
    }
}
