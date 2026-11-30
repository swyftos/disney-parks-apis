package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.opp.dine.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class AspectRatioImageView extends AppCompatImageView {
    public static final int HEIGHT = 1;
    public static final int UNKNOWN = 2;
    public static final int WIDTH = 0;
    private float aspectRatio;
    private int aspectRatioBase;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BaseRatio {
    }

    public AspectRatioImageView(Context context) {
        super(context);
    }

    private void getAttributes(AttributeSet attributeSet, Context context) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AspectRatioImageView);
        try {
            this.aspectRatio = typedArrayObtainStyledAttributes.getFloat(R.styleable.AspectRatioImageView_ariv_aspect_ratio, 1.0f);
            this.aspectRatioBase = typedArrayObtainStyledAttributes.getInt(R.styleable.AspectRatioImageView_ariv_aspect_ratio_base, 2);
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

    public AspectRatioImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getAttributes(attributeSet, context);
    }

    public AspectRatioImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        getAttributes(attributeSet, context);
    }
}
