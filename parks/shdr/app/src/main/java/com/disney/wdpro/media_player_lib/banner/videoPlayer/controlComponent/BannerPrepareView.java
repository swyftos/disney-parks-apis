package com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.media_player_lib.R$string;
import com.disney.wdpro.media_player_lib.controller.base.ControlWrapper;
import com.disney.wdpro.media_player_lib.controller.base.IControlComponent;
import com.disney.wdpro.media_player_lib.databinding.ViewVideoHalfPrepareViewBinding;
import com.disney.wdpro.media_player_lib.player.VideoViewManager;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\bH\u0016J\b\u0010%\u001a\u00020\u001aH\u0002J\u0010\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\bH\u0016J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0016J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020 H\u0016J\u0010\u0010-\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010/J\u000e\u00100\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u00061"}, d2 = {"Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/controlComponent/BannerPrepareView;", "Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/controlComponent/BaseControlView;", "Lcom/disney/wdpro/media_player_lib/controller/base/IControlComponent;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "withHeightRatio", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IF)V", "getWithHeightRatio", "()F", "controlWrapper", "Lcom/disney/wdpro/media_player_lib/controller/base/ControlWrapper;", "viewBinding", "Lcom/disney/wdpro/media_player_lib/databinding/ViewVideoHalfPrepareViewBinding;", "videoUri", "", "getVideoUri", "()Ljava/lang/String;", "setVideoUri", "(Ljava/lang/String;)V", "initView", "", "attach", "getView", "Landroid/view/View;", "onVisibilityChanged", "isVisible", "", MapBundleKey.MapObjKey.OBJ_ANIMATION, "Landroid/view/animation/Animation;", "onPlayStateChanged", "playState", "resetView", "onPlayerStateChanged", "playerState", "setProgress", "duration", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onLockStateChanged", "isLocked", "setCover", "uri", "", "setCoverVideo", "shdr-media-player-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerPrepareView extends BaseControlView implements IControlComponent {
    private ControlWrapper controlWrapper;
    private String videoUri;
    private final ViewVideoHalfPrepareViewBinding viewBinding;
    private final float withHeightRatio;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerPrepareView(Context context, AttributeSet attributeSet, int i, float f) {
        super(context, attributeSet, i, f);
        Intrinsics.checkNotNullParameter(context, "context");
        this.withHeightRatio = f;
        ViewVideoHalfPrepareViewBinding viewVideoHalfPrepareViewBindingInflate = ViewVideoHalfPrepareViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewVideoHalfPrepareViewBindingInflate, "inflate(...)");
        this.viewBinding = viewVideoHalfPrepareViewBindingInflate;
        initView();
        this.videoUri = "";
    }

    public /* synthetic */ BannerPrepareView(Context context, AttributeSet attributeSet, int i, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? 0.0f : f);
    }

    private final void initView() {
        this.viewBinding.startPlayBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerPrepareView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannerPrepareView.initView$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(BannerPrepareView bannerPrepareView, View view) {
        String string;
        NBSActionInstrumentation.onClickEventEnter(view);
        VideoViewManager.instance().setPlayOnMobileNetwork(true);
        if (PlayerUtils.getNetworkType(bannerPrepareView.getContext()) == 0 || PlayerUtils.getNetworkType(bannerPrepareView.getContext()) == -1) {
            string = bannerPrepareView.getContext().getString(R.string.common_no_internet_connection);
        } else {
            string = PlayerUtils.getNetworkType(bannerPrepareView.getContext()) == 4 ? bannerPrepareView.getContext().getString(R$string.dk_play_on_network) : "";
        }
        if (!TextUtils.isEmpty(string)) {
            Object objScanForActivity = PlayerUtils.scanForActivity(bannerPrepareView.getContext());
            if (objScanForActivity instanceof FragmentActivity) {
                MulanBanner.showBannerWithAutoClose(string, (FragmentActivity) objScanForActivity, 3000).setBannerType(MulanBanner.BannerType.NONE_ICON).show();
            } else {
                Toast.makeText(bannerPrepareView.getContext(), string, 1).show();
            }
        }
        ControlWrapper controlWrapper = bannerPrepareView.controlWrapper;
        if (controlWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlWrapper");
            controlWrapper = null;
        }
        controlWrapper.start();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void resetView() {
        bringToFront();
        setVisibility(0);
        AppCompatImageView startPlayBtn = this.viewBinding.startPlayBtn;
        Intrinsics.checkNotNullExpressionValue(startPlayBtn, "startPlayBtn");
        startPlayBtn.setVisibility(8);
        ProgressBar loading = this.viewBinding.loading;
        Intrinsics.checkNotNullExpressionValue(loading, "loading");
        loading.setVisibility(8);
        AppCompatImageView cover = this.viewBinding.cover;
        Intrinsics.checkNotNullExpressionValue(cover, "cover");
        cover.setVisibility(8);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        Intrinsics.checkNotNullParameter(controlWrapper, "controlWrapper");
        this.controlWrapper = controlWrapper;
    }

    public final String getVideoUri() {
        return this.videoUri;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public View getView() {
        return this;
    }

    public final float getWithHeightRatio() {
        return this.withHeightRatio;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onLockStateChanged(boolean isLocked) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayStateChanged(int playState) {
        if (playState == 0) {
            resetView();
            AppCompatImageView cover = this.viewBinding.cover;
            Intrinsics.checkNotNullExpressionValue(cover, "cover");
            cover.setVisibility(0);
            AppCompatImageView startPlayBtn = this.viewBinding.startPlayBtn;
            Intrinsics.checkNotNullExpressionValue(startPlayBtn, "startPlayBtn");
            startPlayBtn.setVisibility(0);
            return;
        }
        if (playState == 1) {
            resetView();
            ProgressBar loading = this.viewBinding.loading;
            Intrinsics.checkNotNullExpressionValue(loading, "loading");
            loading.setVisibility(0);
            return;
        }
        if (playState != 8) {
            setVisibility(8);
            return;
        }
        resetView();
        AppCompatImageView cover2 = this.viewBinding.cover;
        Intrinsics.checkNotNullExpressionValue(cover2, "cover");
        cover2.setVisibility(0);
        AppCompatImageView startPlayBtn2 = this.viewBinding.startPlayBtn;
        Intrinsics.checkNotNullExpressionValue(startPlayBtn2, "startPlayBtn");
        startPlayBtn2.setVisibility(0);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayerStateChanged(int playerState) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onVisibilityChanged(boolean isVisible, Animation anim) {
    }

    public final void setCover(Object uri) {
        if (uri == null) {
            this.viewBinding.cover.setImageDrawable(null);
            return;
        }
        AppCompatImageView cover = this.viewBinding.cover;
        Intrinsics.checkNotNullExpressionValue(cover, "cover");
        GlideUtilKt.loadUriWithDisneyStyle$default(cover, uri, null, 2, null);
    }

    public final void setCoverVideo(String videoUri) {
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.frame(1L);
        Glide.with(getContext()).load(videoUri).apply((BaseRequestOptions<?>) requestOptions).into(this.viewBinding.cover);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void setProgress(int duration, int position) {
    }

    public final void setVideoUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoUri = str;
    }
}
