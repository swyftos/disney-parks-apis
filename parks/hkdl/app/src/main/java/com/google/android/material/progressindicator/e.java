package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class e extends a {
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, z90.c.f);
    }

    public e(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, CircularProgressIndicator.q);
    }

    public e(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(z90.e.s0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(z90.e.r0);
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context, attributeSet, z90.m.B1, i, i2, new int[0]);
        this.o = typedArrayI.getInt(z90.m.C1, 0);
        this.p = Math.max(ma0.c.c(context, typedArrayI, z90.m.G1, dimensionPixelSize), this.a * 2);
        this.q = ma0.c.c(context, typedArrayI, z90.m.F1, dimensionPixelSize2);
        this.r = typedArrayI.getInt(z90.m.E1, 0);
        this.s = typedArrayI.getBoolean(z90.m.D1, true);
        typedArrayI.recycle();
        h();
    }
}
