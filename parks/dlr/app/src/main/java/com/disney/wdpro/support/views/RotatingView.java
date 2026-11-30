package com.disney.wdpro.support.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class RotatingView extends ImageView {
    private String defaultContentDescription;
    private int endDegree;
    private boolean rotated;
    private String rotatedContentDescription;
    private int startDegree;

    public RotatingView(Context context) {
        this(context, null, 0);
    }

    private void a(int i, int i2, String str) {
        setContentDescription(str);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<RotatingView, Float>) View.ROTATION, i, i2);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
    }

    private void b(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h70.n.rotatingView);
        this.startDegree = typedArrayObtainStyledAttributes.getInteger(h70.n.rotatingView_start_degree, 0);
        this.endDegree = typedArrayObtainStyledAttributes.getInteger(h70.n.rotatingView_end_degree, 45);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void c() {
        if (this.rotated) {
            this.rotated = false;
            a(this.endDegree, this.startDegree, this.defaultContentDescription);
        }
    }

    public void d() {
        if (this.rotated) {
            return;
        }
        this.rotated = true;
        a(this.startDegree, this.endDegree, this.rotatedContentDescription);
    }

    public String getDefaultContentDescription() {
        return this.defaultContentDescription;
    }

    public int getEndDegree() {
        return this.endDegree;
    }

    public String getRotatedContentDescription() {
        return this.rotatedContentDescription;
    }

    public int getStartDegree() {
        return this.startDegree;
    }

    public void setDefaultContentDescription(String str) {
        this.defaultContentDescription = str;
    }

    public void setRotated(boolean z) {
        this.rotated = z;
    }

    public void setRotatedContentDescription(String str) {
        this.rotatedContentDescription = str;
    }

    public RotatingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RotatingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.defaultContentDescription = "Open";
        this.rotatedContentDescription = "Close";
        b(attributeSet);
    }
}
