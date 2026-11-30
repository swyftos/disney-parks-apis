package com.disney.wdpro.support.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class RotatingView extends ImageView {
    private String defaultContentDescription;
    private int endDegree;
    private boolean rotated;
    private String rotatedContentDescription;
    private int startDegree;

    public RotatingView(Context context) {
        this(context, null, 0);
    }

    public RotatingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RotatingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.defaultContentDescription = "Open";
        this.rotatedContentDescription = "Close";
        init(attributeSet);
    }

    private void doRotation(int i, int i2, String str) {
        setContentDescription(str);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<RotatingView, Float>) View.ROTATION, i, i2);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
    }

    private void init(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.rotatingView);
        this.startDegree = typedArrayObtainStyledAttributes.getInteger(R.styleable.rotatingView_start_degree, 0);
        this.endDegree = typedArrayObtainStyledAttributes.getInteger(R.styleable.rotatingView_end_degree, 45);
        typedArrayObtainStyledAttributes.recycle();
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

    public boolean isRotated() {
        return this.rotated;
    }

    public void makeReverseRotation() {
        if (this.rotated) {
            this.rotated = false;
            doRotation(this.endDegree, this.startDegree, this.defaultContentDescription);
        }
    }

    public void makeRotation() {
        if (this.rotated) {
            return;
        }
        this.rotated = true;
        doRotation(this.startDegree, this.endDegree, this.rotatedContentDescription);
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
}
