package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class n extends a {
    public int o;
    public int p;
    boolean q;
    public int r;
    public Integer s;
    public int t;
    public float u;
    public boolean v;
    public boolean w;

    public n(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, z90.c.w);
    }

    @Override // com.google.android.material.progressindicator.a
    public boolean g() {
        return super.g() && i() == a();
    }

    @Override // com.google.android.material.progressindicator.a
    void h() {
        super.h();
        if (this.r < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.o == 0) {
            if ((a() > 0 || (this.w && i() > 0)) && this.i == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.e.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public int i() {
        if (this.w) {
            return this.v ? (int) (this.a * this.u) : this.t;
        }
        return a();
    }

    public n(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, LinearProgressIndicator.q);
    }

    public n(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context, attributeSet, z90.m.j3, z90.c.w, LinearProgressIndicator.q, new int[0]);
        this.o = typedArrayI.getInt(z90.m.k3, 1);
        this.p = typedArrayI.getInt(z90.m.l3, 0);
        this.r = Math.min(typedArrayI.getDimensionPixelSize(z90.m.o3, 0), this.a);
        if (typedArrayI.hasValue(z90.m.n3)) {
            this.s = Integer.valueOf(typedArrayI.getDimensionPixelSize(z90.m.n3, 0));
        }
        TypedValue typedValuePeekValue = typedArrayI.peekValue(z90.m.m3);
        if (typedValuePeekValue != null) {
            int i3 = typedValuePeekValue.type;
            if (i3 == 5) {
                this.t = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayI.getResources().getDisplayMetrics()), this.a / 2);
                this.v = false;
                this.w = true;
            } else if (i3 == 6) {
                this.u = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.v = true;
                this.w = true;
            }
        }
        typedArrayI.recycle();
        h();
        this.q = this.p == 1;
    }
}
