package com.disney.wdpro.support.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.disney.wdpro.support.R$styleable;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;

/* JADX INFO: loaded from: classes3.dex */
public class RotatingView extends ImageView {
    private String defaultContentDescription;
    private int endDegree;
    private boolean rotated;
    private String rotatedContentDescription;
    private int startDegree;

    public RotatingView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public RotatingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.defaultContentDescription = "Open";
        this.rotatedContentDescription = AnalyticsConstants.DOWNLOAD_UPDATE_CLOSE_MAGIC_BANDS_ACTION;
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.rotatingView);
        this.startDegree = typedArrayObtainStyledAttributes.getInteger(R$styleable.rotatingView_start_degree, 0);
        this.endDegree = typedArrayObtainStyledAttributes.getInteger(R$styleable.rotatingView_end_degree, 45);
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

    public void setRotated(boolean rotated) {
        this.rotated = rotated;
    }
}
