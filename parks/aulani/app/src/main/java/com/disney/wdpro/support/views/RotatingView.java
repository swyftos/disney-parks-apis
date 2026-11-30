package com.disney.wdpro.support.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class RotatingView extends ImageView {
    private String defaultContentDescription;
    private int endDegree;
    private boolean rotated;
    private String rotatedContentDescription;
    private int startDegree;

    public RotatingView(Context context) {
        this(context, null, 0);
    }

    public RotatingView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public RotatingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.defaultContentDescription = "Open";
        this.rotatedContentDescription = "Close";
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.rotatingView);
        this.startDegree = typedArrayObtainStyledAttributes.getInteger(R.styleable.rotatingView_start_degree, 0);
        this.endDegree = typedArrayObtainStyledAttributes.getInteger(R.styleable.rotatingView_end_degree, 45);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getStartDegree() {
        return this.startDegree;
    }

    public int getEndDegree() {
        return this.endDegree;
    }

    public String getDefaultContentDescription() {
        return this.defaultContentDescription;
    }

    public void setDefaultContentDescription(String defaultContentDescription) {
        this.defaultContentDescription = defaultContentDescription;
    }

    public String getRotatedContentDescription() {
        return this.rotatedContentDescription;
    }

    public void setRotatedContentDescription(String rotatedContentDescription) {
        this.rotatedContentDescription = rotatedContentDescription;
    }

    public boolean isRotated() {
        return this.rotated;
    }

    public void setRotated(boolean rotated) {
        this.rotated = rotated;
    }

    public void makeRotation() {
        if (this.rotated) {
            return;
        }
        this.rotated = true;
        doRotation(this.startDegree, this.endDegree, this.rotatedContentDescription);
    }

    public void makeReverseRotation() {
        if (this.rotated) {
            this.rotated = false;
            doRotation(this.endDegree, this.startDegree, this.defaultContentDescription);
        }
    }

    private void doRotation(int startDegree, int endDegree, String contentDescription) {
        setContentDescription(contentDescription);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<RotatingView, Float>) View.ROTATION, startDegree, endDegree);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
    }
}
