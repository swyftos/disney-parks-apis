package com.disney.wdpro.support.anim;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ResizeHeightAnimation extends Animation {
    final int startHeight;
    final int targetHeight;
    View view;

    public ResizeHeightAnimation(View view, int i) {
        this.view = view;
        this.targetHeight = i;
        this.startHeight = view.getHeight();
    }

    public ResizeHeightAnimation(View view, int i, int i2) {
        this.view = view;
        this.targetHeight = i2;
        this.startHeight = i;
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        int i = this.startHeight;
        this.view.getLayoutParams().height = (int) (i + ((this.targetHeight - i) * f));
        this.view.requestLayout();
    }

    public int getStartHeight() {
        return this.startHeight;
    }

    @Override // android.view.animation.Animation
    public void initialize(int i, int i2, int i3, int i4) {
        super.initialize(i, i2, i3, i4);
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
