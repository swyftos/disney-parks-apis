package com.disney.wdpro.share_lib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.disney.wdpro.share_lib.databinding.SharePosterLayoutBinding;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J!\u0010\u0013\u001a\u00020\u00122\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/share_lib/widget/SharePosterView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "headLayoutAspectRatio", "", "roundAngle", "viewBinding", "Lcom/disney/wdpro/share_lib/databinding/SharePosterLayoutBinding;", "setHeadBannerWidthHeightRatio", "", "setLabelRes", "labelIcon", "labelText", "", "(Ljava/lang/Integer;Ljava/lang/String;)V", "loadPoster", "posterUrl", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SharePosterView extends FrameLayout {
    private final float headLayoutAspectRatio;
    private final int roundAngle;
    private SharePosterLayoutBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePosterView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.headLayoutAspectRatio = 0.68f;
        this.roundAngle = 16;
        SharePosterLayoutBinding sharePosterLayoutBindingInflate = SharePosterLayoutBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(sharePosterLayoutBindingInflate, "inflate(...)");
        this.viewBinding = sharePosterLayoutBindingInflate;
        addView(sharePosterLayoutBindingInflate.getRoot());
        setHeadBannerWidthHeightRatio();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePosterView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.headLayoutAspectRatio = 0.68f;
        this.roundAngle = 16;
        SharePosterLayoutBinding sharePosterLayoutBindingInflate = SharePosterLayoutBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(sharePosterLayoutBindingInflate, "inflate(...)");
        this.viewBinding = sharePosterLayoutBindingInflate;
        addView(sharePosterLayoutBindingInflate.getRoot());
        setHeadBannerWidthHeightRatio();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePosterView(Context context, AttributeSet attrs, int i) {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.headLayoutAspectRatio = 0.68f;
        this.roundAngle = 16;
        SharePosterLayoutBinding sharePosterLayoutBindingInflate = SharePosterLayoutBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(sharePosterLayoutBindingInflate, "inflate(...)");
        this.viewBinding = sharePosterLayoutBindingInflate;
        addView(sharePosterLayoutBindingInflate.getRoot());
        setHeadBannerWidthHeightRatio();
    }

    private final void setHeadBannerWidthHeightRatio() {
        this.viewBinding.posterIv.post(new Runnable() { // from class: com.disney.wdpro.share_lib.widget.SharePosterView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SharePosterView.setHeadBannerWidthHeightRatio$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setHeadBannerWidthHeightRatio$lambda$0(SharePosterView sharePosterView) {
        int width = sharePosterView.viewBinding.posterIv.getWidth();
        if (width > 0) {
            sharePosterView.viewBinding.posterIv.setLayoutParams(new FrameLayout.LayoutParams(width, (int) (width * sharePosterView.headLayoutAspectRatio)));
            sharePosterView.viewBinding.posterIv.setLeftTopCornerRadius(sharePosterView.roundAngle);
            sharePosterView.viewBinding.posterIv.setRightTopCornerRadius(sharePosterView.roundAngle);
        }
    }

    public final void loadPoster(String posterUrl) {
        RoundedCornerImageView posterIv = this.viewBinding.posterIv;
        Intrinsics.checkNotNullExpressionValue(posterIv, "posterIv");
        GlideUtilKt.loadUriWithDisneyStyle(posterIv, posterUrl, new FitCenter());
    }

    public final void setLabelRes(Integer labelIcon, String labelText) {
        if (labelIcon == null && TextUtils.isEmpty(labelText)) {
            this.viewBinding.labelLL.setVisibility(8);
            return;
        }
        this.viewBinding.labelTv.setText(labelText);
        if (labelIcon != null) {
            int iIntValue = labelIcon.intValue();
            this.viewBinding.labelIv.setCornerRadius(6);
            this.viewBinding.labelIv.setImageResource(iIntValue);
        }
        this.viewBinding.labelLL.setVisibility(0);
    }
}
