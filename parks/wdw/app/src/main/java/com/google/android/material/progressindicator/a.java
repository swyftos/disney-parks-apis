package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes30.dex */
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
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(qa0.e.mtrl_progress_track_thickness);
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context, attributeSet, qa0.m.BaseProgressIndicator, i, i2, new int[0]);
        this.a = db0.c.c(context, typedArrayI, qa0.m.BaseProgressIndicator_trackThickness, dimensionPixelSize);
        TypedValue typedValuePeekValue = typedArrayI.peekValue(qa0.m.BaseProgressIndicator_trackCornerRadius);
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
        this.g = typedArrayI.getInt(qa0.m.BaseProgressIndicator_showAnimationBehavior, 0);
        this.h = typedArrayI.getInt(qa0.m.BaseProgressIndicator_hideAnimationBehavior, 0);
        this.i = typedArrayI.getDimensionPixelSize(qa0.m.BaseProgressIndicator_indicatorTrackGapSize, 0);
        int iAbs = Math.abs(typedArrayI.getDimensionPixelSize(qa0.m.BaseProgressIndicator_wavelength, 0));
        this.j = Math.abs(typedArrayI.getDimensionPixelSize(qa0.m.BaseProgressIndicator_wavelengthDeterminate, iAbs));
        this.k = Math.abs(typedArrayI.getDimensionPixelSize(qa0.m.BaseProgressIndicator_wavelengthIndeterminate, iAbs));
        this.l = Math.abs(typedArrayI.getDimensionPixelSize(qa0.m.BaseProgressIndicator_waveAmplitude, 0));
        this.m = typedArrayI.getDimensionPixelSize(qa0.m.BaseProgressIndicator_waveSpeed, 0);
        this.n = typedArrayI.getFloat(qa0.m.BaseProgressIndicator_indeterminateAnimatorDurationScale, 1.0f);
        e(context, typedArrayI);
        f(context, typedArrayI);
        typedArrayI.recycle();
    }

    private void e(Context context, TypedArray typedArray) {
        if (!typedArray.hasValue(qa0.m.BaseProgressIndicator_indicatorColor)) {
            this.e = new int[]{wa0.a.b(context, i.a.colorPrimary, -1)};
            return;
        }
        if (typedArray.peekValue(qa0.m.BaseProgressIndicator_indicatorColor).type != 1) {
            this.e = new int[]{typedArray.getColor(qa0.m.BaseProgressIndicator_indicatorColor, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(qa0.m.BaseProgressIndicator_indicatorColor, -1));
        this.e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void f(Context context, TypedArray typedArray) {
        if (typedArray.hasValue(qa0.m.BaseProgressIndicator_trackColor)) {
            this.f = typedArray.getColor(qa0.m.BaseProgressIndicator_trackColor, -1);
            return;
        }
        this.f = this.e[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f = wa0.a.a(this.f, (int) (f * 255.0f));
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
