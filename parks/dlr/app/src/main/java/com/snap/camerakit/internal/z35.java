package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class z35 {
    public static final float[] a = {0.0f, 0.0f};

    public static final boolean a(gb2 gb2Var, float f, float f2, int i) {
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        Boolean boolValueOf = (!rb6Var.e.a() || z) ? null : Boolean.valueOf(((zs) rb6Var.e.getValue()).a.shouldBlockTouch(f, f2, i));
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }
}
