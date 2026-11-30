package com.disney.wdpro.tangram_ui.carousel_image.banner;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.views.gravity_rotation.imp.GravityRotationImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0018\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002J\b\u0010\u001d\u001a\u00020\u0012H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/tangram_ui/carousel_image/banner/CustomAnimationView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "currentImage", "Lcom/disney/wdpro/support/views/gravity_rotation/imp/GravityRotationImageView;", "nextImage", "RANGE_X", "", "ALPHA_DURATION", "", "setUrls", "", "currentUrl", "", "nextUrl", "initUrl", "createViews", "loadUrl", "loadUrlWithImage", "imageView", "Landroid/widget/ImageView;", "url", "startImageAlphaAnim", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomAnimationView extends RelativeLayout {
    private final long ALPHA_DURATION;
    private final float RANGE_X;
    private GravityRotationImageView currentImage;
    private GravityRotationImageView nextImage;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomAnimationView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.RANGE_X = 5.0f;
        this.ALPHA_DURATION = 500L;
    }

    public /* synthetic */ CustomAnimationView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void createViews() {
        removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GravityRotationImageView gravityRotationImageView = new GravityRotationImageView(context, null, 0, 6, null);
        this.currentImage = gravityRotationImageView;
        gravityRotationImageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        GravityRotationImageView gravityRotationImageView2 = this.currentImage;
        GravityRotationImageView gravityRotationImageView3 = null;
        if (gravityRotationImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentImage");
            gravityRotationImageView2 = null;
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        gravityRotationImageView2.setScaleType(scaleType);
        GravityRotationImageView gravityRotationImageView4 = this.currentImage;
        if (gravityRotationImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentImage");
            gravityRotationImageView4 = null;
        }
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        gravityRotationImageView4.setMaxMovingRangeX(densityUtils.dipToPx(context2, this.RANGE_X));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        GravityRotationImageView gravityRotationImageView5 = new GravityRotationImageView(context3, null, 0, 6, null);
        this.nextImage = gravityRotationImageView5;
        gravityRotationImageView5.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        GravityRotationImageView gravityRotationImageView6 = this.nextImage;
        if (gravityRotationImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextImage");
            gravityRotationImageView6 = null;
        }
        gravityRotationImageView6.setScaleType(scaleType);
        GravityRotationImageView gravityRotationImageView7 = this.nextImage;
        if (gravityRotationImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextImage");
            gravityRotationImageView7 = null;
        }
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        gravityRotationImageView7.setMaxMovingRangeX(densityUtils.dipToPx(context4, this.RANGE_X));
        GravityRotationImageView gravityRotationImageView8 = this.nextImage;
        if (gravityRotationImageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextImage");
            gravityRotationImageView8 = null;
        }
        addView(gravityRotationImageView8);
        GravityRotationImageView gravityRotationImageView9 = this.currentImage;
        if (gravityRotationImageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentImage");
        } else {
            gravityRotationImageView3 = gravityRotationImageView9;
        }
        addView(gravityRotationImageView3);
    }

    private final void loadUrl(String currentUrl, String nextUrl) {
        GravityRotationImageView gravityRotationImageView = this.currentImage;
        GravityRotationImageView gravityRotationImageView2 = null;
        if (gravityRotationImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentImage");
            gravityRotationImageView = null;
        }
        loadUrlWithImage(gravityRotationImageView, currentUrl);
        GravityRotationImageView gravityRotationImageView3 = this.nextImage;
        if (gravityRotationImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextImage");
        } else {
            gravityRotationImageView2 = gravityRotationImageView3;
        }
        loadUrlWithImage(gravityRotationImageView2, nextUrl);
    }

    private final void loadUrlWithImage(ImageView imageView, String url) {
        RequestOptions requestOptionsError = RequestOptions.placeholderOf(R.drawable.image_mulan_placeholder_loading).error(R.drawable.image_mulan_placeholder_error);
        Intrinsics.checkNotNullExpressionValue(requestOptionsError, "error(...)");
        RequestBuilder<Drawable> requestBuilderApply = Glide.with(getContext()).load(url).apply((BaseRequestOptions<?>) requestOptionsError);
        Intrinsics.checkNotNullExpressionValue(requestBuilderApply, "apply(...)");
        if (StringsKt.endsWith$default(url, ".gif", false, 2, (Object) null)) {
            requestBuilderApply.into(imageView);
        } else {
            requestBuilderApply.dontAnimate().dontTransform().into(imageView);
        }
    }

    private final void startImageAlphaAnim() {
        GravityRotationImageView gravityRotationImageView = this.currentImage;
        if (gravityRotationImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentImage");
            gravityRotationImageView = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(gravityRotationImageView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(this.ALPHA_DURATION);
        objectAnimatorOfFloat.start();
    }

    public final void initUrl(String currentUrl) {
        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
        createViews();
        loadUrl(currentUrl, "");
    }

    public final void setUrls(String currentUrl, String nextUrl) {
        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
        Intrinsics.checkNotNullParameter(nextUrl, "nextUrl");
        loadUrl(currentUrl, nextUrl);
        startImageAlphaAnim();
    }
}
