package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import rx.l;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class AspectRatioImageView extends AppCompatImageView {
    private float aspectRatio;
    private int aspectRatioBase;

    public AspectRatioImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(attributeSet, context);
    }

    private void c(AttributeSet attributeSet, Context context) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.AspectRatioImageView);
        try {
            this.aspectRatio = typedArrayObtainStyledAttributes.getFloat(l.AspectRatioImageView_ariv_aspect_ratio, 1.0f);
            this.aspectRatioBase = typedArrayObtainStyledAttributes.getInt(l.AspectRatioImageView_ariv_aspect_ratio_base, 2);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        int measuredWidth;
        int measuredHeight;
        super/*android.view.View*/.onMeasure(i, i2);
        int i3 = this.aspectRatioBase;
        if (i3 == 0) {
            measuredWidth = getMeasuredWidth();
            measuredHeight = Math.round(measuredWidth * this.aspectRatio);
        } else if (i3 == 1) {
            measuredHeight = getMeasuredHeight();
            measuredWidth = Math.round(measuredHeight * this.aspectRatio);
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    public void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public void setAspectRatioBase(int i) {
        this.aspectRatioBase = i;
    }
}
