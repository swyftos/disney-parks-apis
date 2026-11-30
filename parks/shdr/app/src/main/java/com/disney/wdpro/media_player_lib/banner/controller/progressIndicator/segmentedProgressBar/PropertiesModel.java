package com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.disney.wdpro.media_player_lib.R$styleable;
import com.disney.wdpro.support.util.ViewExtensionKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PropertiesModel {
    public static final Companion Companion = new Companion(null);
    private int containerColor;
    private int cornerRadius;
    private int fillColor;
    private int segmentCount;
    private int segmentGapWidth;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PropertiesModel(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.segmentCount = 5;
        this.containerColor = -3355444;
        this.fillColor = -16776961;
        this.segmentGapWidth = (int) ViewExtensionKt.getToPx(5);
        this.cornerRadius = (int) ViewExtensionKt.getToPx(6);
        init(context, attributeSet);
    }

    private final void init(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.SegmentedProgressBar, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.segmentCount = typedArrayObtainStyledAttributes.getInt(R$styleable.SegmentedProgressBar_segment_count, 5);
        this.containerColor = typedArrayObtainStyledAttributes.getColor(R$styleable.SegmentedProgressBar_container_color, this.containerColor);
        this.fillColor = typedArrayObtainStyledAttributes.getColor(R$styleable.SegmentedProgressBar_fill_color, this.fillColor);
        this.segmentGapWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SegmentedProgressBar_gap_size, this.segmentGapWidth);
        this.cornerRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SegmentedProgressBar_radius, this.cornerRadius);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int getContainerColor() {
        return this.containerColor;
    }

    public final int getCornerRadius() {
        return this.cornerRadius;
    }

    public final int getFillColor() {
        return this.fillColor;
    }

    public final int getSegmentCount() {
        return this.segmentCount;
    }

    public final int getSegmentGapWidth() {
        return this.segmentGapWidth;
    }

    public final void setSegmentCount(int i) {
        this.segmentCount = i;
    }
}
