package com.disney.wdpro.support.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class RotatingView extends ImageView {
    private String defaultContentDescription;
    private int endDegree;
    private boolean rotated;
    private String rotatedContentDescription;
    private int startDegree;

    public RotatingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j70.n.rotatingView);
        this.startDegree = typedArrayObtainStyledAttributes.getInteger(j70.n.rotatingView_start_degree, 0);
        this.endDegree = typedArrayObtainStyledAttributes.getInteger(j70.n.rotatingView_end_degree, 45);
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

    public void setDefaultContentDescription(String str) {
        this.defaultContentDescription = str;
    }

    public void setRotated(boolean z) {
        this.rotated = z;
    }

    public void setRotatedContentDescription(String str) {
        this.rotatedContentDescription = str;
    }

    public RotatingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.defaultContentDescription = "Open";
        this.rotatedContentDescription = "Close";
        a(attributeSet);
    }
}
