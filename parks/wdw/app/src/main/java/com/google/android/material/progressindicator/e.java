package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes30.dex */
public final class e extends a {
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, qa0.c.circularProgressIndicatorStyle);
    }

    public e(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, CircularProgressIndicator.q);
    }

    public e(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(qa0.e.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(qa0.e.mtrl_progress_circular_inset_medium);
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context, attributeSet, qa0.m.CircularProgressIndicator, i, i2, new int[0]);
        this.o = typedArrayI.getInt(qa0.m.CircularProgressIndicator_indeterminateAnimationTypeCircular, 0);
        this.p = Math.max(db0.c.c(context, typedArrayI, qa0.m.CircularProgressIndicator_indicatorSize, dimensionPixelSize), this.a * 2);
        this.q = db0.c.c(context, typedArrayI, qa0.m.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        this.r = typedArrayI.getInt(qa0.m.CircularProgressIndicator_indicatorDirectionCircular, 0);
        this.s = typedArrayI.getBoolean(qa0.m.CircularProgressIndicator_indeterminateTrackVisible, true);
        typedArrayI.recycle();
        h();
    }
}
