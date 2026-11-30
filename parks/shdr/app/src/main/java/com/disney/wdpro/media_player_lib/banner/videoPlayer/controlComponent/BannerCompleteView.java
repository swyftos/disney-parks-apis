package com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.util.FullScreenUtils;
import com.disney.wdpro.media_player_lib.controller.base.ControlWrapper;
import com.disney.wdpro.media_player_lib.controller.base.IControlComponent;
import com.disney.wdpro.media_player_lib.databinding.ViewVideoHalfCompleteViewBinding;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\bH\u0016J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\bH\u0016J\u0018\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\bH\u0016J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u001fH\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/controlComponent/BannerCompleteView;", "Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/controlComponent/BaseControlView;", "Lcom/disney/wdpro/media_player_lib/controller/base/IControlComponent;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "bannerDataBean", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "withHeightRatio", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;F)V", "getBannerDataBean", "()Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "getWithHeightRatio", "()F", "controlWrapper", "Lcom/disney/wdpro/media_player_lib/controller/base/ControlWrapper;", "viewBinding", "Lcom/disney/wdpro/media_player_lib/databinding/ViewVideoHalfCompleteViewBinding;", "initView", "", "setCompleteImageLayoutParams", "attach", "getView", "Landroid/view/View;", "onVisibilityChanged", "isVisible", "", MapBundleKey.MapObjKey.OBJ_ANIMATION, "Landroid/view/animation/Animation;", "onPlayStateChanged", "playState", "onPlayerStateChanged", "playerState", "setProgress", "duration", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onLockStateChanged", "isLock", "shdr-media-player-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerCompleteView extends BaseControlView implements IControlComponent {
    private final BannerDataBean bannerDataBean;
    private ControlWrapper controlWrapper;
    private final ViewVideoHalfCompleteViewBinding viewBinding;
    private final float withHeightRatio;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerCompleteView(Context context, AttributeSet attributeSet, int i, BannerDataBean bannerDataBean, float f) {
        super(context, attributeSet, i, f);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bannerDataBean, "bannerDataBean");
        this.bannerDataBean = bannerDataBean;
        this.withHeightRatio = f;
        ViewVideoHalfCompleteViewBinding viewVideoHalfCompleteViewBindingInflate = ViewVideoHalfCompleteViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewVideoHalfCompleteViewBindingInflate, "inflate(...)");
        this.viewBinding = viewVideoHalfCompleteViewBindingInflate;
        initView();
    }

    public /* synthetic */ BannerCompleteView(Context context, AttributeSet attributeSet, int i, BannerDataBean bannerDataBean, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, bannerDataBean, (i2 & 16) != 0 ? 0.0f : f);
    }

    private final void initView() {
        setVisibility(8);
        setClickable(true);
        this.viewBinding.ivReplay.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerCompleteView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannerCompleteView.initView$lambda$0(this.f$0, view);
            }
        });
        setCompleteImageLayoutParams();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(BannerCompleteView bannerCompleteView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ControlWrapper controlWrapper = bannerCompleteView.controlWrapper;
        if (controlWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlWrapper");
            controlWrapper = null;
        }
        controlWrapper.replay(true);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setCompleteImageLayoutParams() {
        FullScreenUtils fullScreenUtils = FullScreenUtils.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (fullScreenUtils.isVerticalScree(resources)) {
            this.viewBinding.completeImage.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (PlayerUtils.getScreenHeight(getContext(), false) / this.withHeightRatio), -1);
        layoutParams.gravity = 17;
        this.viewBinding.completeImage.setLayoutParams(layoutParams);
        this.viewBinding.completeImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        Intrinsics.checkNotNullParameter(controlWrapper, "controlWrapper");
        this.controlWrapper = controlWrapper;
    }

    public final BannerDataBean getBannerDataBean() {
        return this.bannerDataBean;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public View getView() {
        return this;
    }

    public final float getWithHeightRatio() {
        return this.withHeightRatio;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onLockStateChanged(boolean isLock) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayStateChanged(int playState) {
        if (playState != 5) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        bringToFront();
        Object url = (this.bannerDataBean.getCoverUri() == null || Intrinsics.areEqual(this.bannerDataBean.getCoverUri(), "")) ? this.bannerDataBean.getUrl() : this.bannerDataBean.getCoverUri();
        AppCompatImageView completeImage = this.viewBinding.completeImage;
        Intrinsics.checkNotNullExpressionValue(completeImage, "completeImage");
        GlideUtilKt.loadUriWithDisneyStyle$default(completeImage, url, null, 2, null);
        setCompleteImageLayoutParams();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayerStateChanged(int playerState) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onVisibilityChanged(boolean isVisible, Animation anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void setProgress(int duration, int position) {
    }
}
