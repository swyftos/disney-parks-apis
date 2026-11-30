package com.disney.wdpro.support.anim;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ResizeHeightAnimation extends Animation {
    final int startHeight;
    final int targetHeight;
    View view;

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }

    public ResizeHeightAnimation(View view, int targetHeight) {
        this.view = view;
        this.targetHeight = targetHeight;
        this.startHeight = view.getHeight();
    }

    public ResizeHeightAnimation(View view, int startHeight, int targetHeight) {
        this.view = view;
        this.targetHeight = targetHeight;
        this.startHeight = startHeight;
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float interpolatedTime, Transformation t) {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        int i = this.startHeight;
        layoutParams.height = (int) (i + ((this.targetHeight - i) * interpolatedTime));
        this.view.requestLayout();
    }

    public int getStartHeight() {
        return this.startHeight;
    }
}
