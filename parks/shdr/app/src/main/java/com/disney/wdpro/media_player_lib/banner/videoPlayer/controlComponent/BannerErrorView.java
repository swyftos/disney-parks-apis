package com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.util.FullScreenUtils;
import com.disney.wdpro.media_player_lib.cache.ProxyVideoCacheManager;
import com.disney.wdpro.media_player_lib.controller.base.ControlWrapper;
import com.disney.wdpro.media_player_lib.controller.base.IControlComponent;
import com.disney.wdpro.media_player_lib.databinding.ViewVideoHalfErrorViewBinding;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\bH\u0016J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\bH\u0016J\u0018\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\bH\u0016J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\"H\u0016J\u0010\u00100\u001a\u00020\"2\u0006\u00101\u001a\u000202H\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/controlComponent/BannerErrorView;", "Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/controlComponent/BaseControlView;", "Lcom/disney/wdpro/media_player_lib/controller/base/IControlComponent;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "bannerDataBean", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "withHeightRatio", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;F)V", "getBannerDataBean", "()Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "getWithHeightRatio", "()F", "controlWrapper", "Lcom/disney/wdpro/media_player_lib/controller/base/ControlWrapper;", "viewBinding", "Lcom/disney/wdpro/media_player_lib/databinding/ViewVideoHalfErrorViewBinding;", "initView", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "setCompleteImageLayoutParams", "attach", "getView", "Landroid/view/View;", "onVisibilityChanged", "isVisible", "", MapBundleKey.MapObjKey.OBJ_ANIMATION, "Landroid/view/animation/Animation;", "onPlayStateChanged", "playState", "onPlayerStateChanged", "playerState", "setProgress", "duration", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onLockStateChanged", "isLock", "mDownX", "mDownY", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "shdr-media-player-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerErrorView extends BaseControlView implements IControlComponent {
    private final BannerDataBean bannerDataBean;
    private ControlWrapper controlWrapper;
    private float mDownX;
    private float mDownY;
    private final ViewVideoHalfErrorViewBinding viewBinding;
    private final float withHeightRatio;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerErrorView(Context context, AttributeSet attributeSet, int i, BannerDataBean bannerDataBean, float f) {
        super(context, attributeSet, i, f);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bannerDataBean, "bannerDataBean");
        this.bannerDataBean = bannerDataBean;
        this.withHeightRatio = f;
        ViewVideoHalfErrorViewBinding viewVideoHalfErrorViewBindingInflate = ViewVideoHalfErrorViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewVideoHalfErrorViewBindingInflate, "inflate(...)");
        this.viewBinding = viewVideoHalfErrorViewBindingInflate;
        initView();
    }

    public /* synthetic */ BannerErrorView(Context context, AttributeSet attributeSet, int i, BannerDataBean bannerDataBean, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, bannerDataBean, (i2 & 16) != 0 ? 0.0f : f);
    }

    private final void initView() {
        setVisibility(8);
        setClickable(true);
        this.viewBinding.ivReplay.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerErrorView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannerErrorView.initView$lambda$0(this.f$0, view);
            }
        });
        setCompleteImageLayoutParams();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(BannerErrorView bannerErrorView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        bannerErrorView.setVisibility(8);
        ProxyVideoCacheManager.clearAllCache(bannerErrorView.getContext());
        ControlWrapper controlWrapper = bannerErrorView.controlWrapper;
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
            this.viewBinding.errorImage.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (PlayerUtils.getScreenHeight(getContext(), false) / this.withHeightRatio), -1);
        layoutParams.gravity = 17;
        this.viewBinding.errorImage.setLayoutParams(layoutParams);
        this.viewBinding.errorImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        Intrinsics.checkNotNullParameter(controlWrapper, "controlWrapper");
        this.controlWrapper = controlWrapper;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.mDownX = ev.getX();
            this.mDownY = ev.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2) {
            float fAbs = Math.abs(ev.getX() - this.mDownX);
            float fAbs2 = Math.abs(ev.getY() - this.mDownY);
            if (fAbs > ViewConfiguration.get(getContext()).getScaledTouchSlop() || fAbs2 > ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(ev);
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

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        setCompleteImageLayoutParams();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onLockStateChanged(boolean isLock) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayStateChanged(int playState) {
        if (playState != -1) {
            if (playState != 0) {
                return;
            }
            setVisibility(8);
            return;
        }
        bringToFront();
        Object url = (this.bannerDataBean.getCoverUri() == null || Intrinsics.areEqual(this.bannerDataBean.getCoverUri(), "")) ? this.bannerDataBean.getUrl() : this.bannerDataBean.getCoverUri();
        AppCompatImageView errorImage = this.viewBinding.errorImage;
        Intrinsics.checkNotNullExpressionValue(errorImage, "errorImage");
        ControlWrapper controlWrapper = null;
        GlideUtilKt.loadUriWithDisneyStyle$default(errorImage, url, null, 2, null);
        setCompleteImageLayoutParams();
        Object objScanForActivity = PlayerUtils.scanForActivity(getContext());
        if (objScanForActivity instanceof FragmentActivity) {
            MulanBanner.fromNetworkError((FragmentActivity) objScanForActivity).show();
        }
        setVisibility(0);
        ControlWrapper controlWrapper2 = this.controlWrapper;
        if (controlWrapper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlWrapper");
        } else {
            controlWrapper = controlWrapper2;
        }
        controlWrapper.togglePlay();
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
