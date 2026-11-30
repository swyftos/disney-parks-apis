package com.disney.wdpro.photopasslib.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rJ\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0014J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0014R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/VideoTextureView;", "Landroid/view/TextureView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "aspectRatio", "", "verySmallRatio", "setAspectRatio", "", "ratio", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoTextureView extends TextureView {
    public static final int $stable = 8;
    private double aspectRatio;
    private final double verySmallRatio;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTextureView(@Nullable Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
        this.verySmallRatio = 0.01d;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        setAspectRatio(this.aspectRatio);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0055  */
    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        if (this.aspectRatio > 0.0d) {
            int size = View.MeasureSpec.getSize(widthMeasureSpec);
            int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
            int paddingLeft = getPaddingLeft() + getPaddingRight();
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int i = size - paddingLeft;
            int i2 = size2 - paddingTop;
            double d = i;
            double d2 = i2;
            double d3 = (this.aspectRatio / (d / d2)) - ((double) 1);
            if (Math.abs(d3) >= this.verySmallRatio) {
                if (d3 > 0.0d) {
                    i2 = (int) (d / this.aspectRatio);
                } else {
                    i = (int) (d2 * this.aspectRatio);
                }
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i + paddingLeft, 1073741824);
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2 + paddingTop, 1073741824);
            } else {
                iMakeMeasureSpec = widthMeasureSpec;
                iMakeMeasureSpec2 = heightMeasureSpec;
            }
        } else {
            iMakeMeasureSpec = widthMeasureSpec;
            iMakeMeasureSpec2 = heightMeasureSpec;
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
    }

    public final void setAspectRatio(double ratio) {
        double d = this.aspectRatio;
        if (d < 0.0d) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (d != ratio) {
            this.aspectRatio = ratio;
        }
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTextureView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        this.verySmallRatio = 0.01d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTextureView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
        this.verySmallRatio = 0.01d;
    }
}
