package com.disney.wdpro.support.anim;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class b extends Animation {
    final int startHeight;
    final int targetHeight;
    View view;

    public b(View view, int i, int i2) {
        this.view = view;
        this.targetHeight = i2;
        this.startHeight = i;
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        int i = this.startHeight;
        layoutParams.height = (int) (i + ((this.targetHeight - i) * f));
        this.view.requestLayout();
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
