package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public abstract class a {
    public int a;
    public int b;
    public float c;
    public boolean d;
    public int[] e = new int[0];
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public float n;

    protected a(Context context, AttributeSet attributeSet, int i, int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(z90.e.t0);
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context, attributeSet, z90.m.S, i, i2, new int[0]);
        this.a = ma0.c.c(context, typedArrayI, z90.m.c0, dimensionPixelSize);
        TypedValue typedValuePeekValue = typedArrayI.peekValue(z90.m.b0);
        if (typedValuePeekValue != null) {
            int i3 = typedValuePeekValue.type;
            if (i3 == 5) {
                this.b = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayI.getResources().getDisplayMetrics()), this.a / 2);
                this.d = false;
            } else if (i3 == 6) {
                this.c = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.d = true;
            }
        }
        this.g = typedArrayI.getInt(z90.m.Y, 0);
        this.h = typedArrayI.getInt(z90.m.T, 0);
        this.i = typedArrayI.getDimensionPixelSize(z90.m.W, 0);
        int iAbs = Math.abs(typedArrayI.getDimensionPixelSize(z90.m.f0, 0));
        this.j = Math.abs(typedArrayI.getDimensionPixelSize(z90.m.g0, iAbs));
        this.k = Math.abs(typedArrayI.getDimensionPixelSize(z90.m.h0, iAbs));
        this.l = Math.abs(typedArrayI.getDimensionPixelSize(z90.m.d0, 0));
        this.m = typedArrayI.getDimensionPixelSize(z90.m.e0, 0);
        this.n = typedArrayI.getFloat(z90.m.U, 1.0f);
        e(context, typedArrayI);
        f(context, typedArrayI);
        typedArrayI.recycle();
    }

    private void e(Context context, TypedArray typedArray) {
        if (!typedArray.hasValue(z90.m.V)) {
            this.e = new int[]{fa0.a.b(context, i.a.z, -1)};
            return;
        }
        if (typedArray.peekValue(z90.m.V).type != 1) {
            this.e = new int[]{typedArray.getColor(z90.m.V, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(z90.m.V, -1));
        this.e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void f(Context context, TypedArray typedArray) {
        if (typedArray.hasValue(z90.m.a0)) {
            this.f = typedArray.getColor(z90.m.a0, -1);
            return;
        }
        this.f = this.e[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f = fa0.a.a(this.f, (int) (f * 255.0f));
    }

    public int a() {
        return this.d ? (int) (this.a * this.c) : this.b;
    }

    public boolean b(boolean z) {
        if (this.l <= 0) {
            return false;
        }
        if (z || this.k <= 0) {
            return z && this.j > 0;
        }
        return true;
    }

    public boolean c() {
        return this.h != 0;
    }

    public boolean d() {
        return this.g != 0;
    }

    public boolean g() {
        return this.d && this.c == 0.5f;
    }

    void h() {
        if (this.i < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
