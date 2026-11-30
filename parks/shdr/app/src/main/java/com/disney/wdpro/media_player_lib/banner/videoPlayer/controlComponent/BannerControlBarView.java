package com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.util.FullScreenUtils;
import com.disney.wdpro.media_player_lib.controller.base.ControlWrapper;
import com.disney.wdpro.media_player_lib.controller.base.IControlComponent;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B1\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0011J\u001f\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u00103J\u001f\u00108\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u0019H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020)H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bD\u0010CJ'\u0010G\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020@2\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020\u0019H\u0016¢\u0006\u0004\bG\u0010HR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010IR\u0016\u0010J\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010RR\u0016\u0010T\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0016\u0010_\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010[R\u0016\u0010`\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010[R\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010aR\u0014\u0010b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010aR.\u0010d\u001a\u0004\u0018\u00010\u000b2\b\u0010c\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010I\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR.\u0010j\u001a\u0004\u0018\u00010i2\b\u0010c\u001a\u0004\u0018\u00010i8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006p"}, d2 = {"Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/controlComponent/BannerControlBarView;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/media_player_lib/controller/base/IControlComponent;", "Landroid/view/View$OnClickListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "itemBannerBean", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;)V", "", "initView", "()V", "initControllerBar", "resetControllerBar", "getScreenHeight", "()I", "synchronizeMute", "toggleMute", "toggleLandscape", "", "isLandscape", "()Z", "resetVideoProgress", "videoPlayProgress", "isVideoStartPlayTrack", "analyticsVideoPlay", "(IZ)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/disney/wdpro/media_player_lib/controller/base/ControlWrapper;", "controlWrapper", "attach", "(Lcom/disney/wdpro/media_player_lib/controller/base/ControlWrapper;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "isVisible", "Landroid/view/animation/Animation;", MapBundleKey.MapObjKey.OBJ_ANIMATION, "onVisibilityChanged", "(ZLandroid/view/animation/Animation;)V", "playState", "onPlayStateChanged", "(I)V", "playerState", "onPlayerStateChanged", "duration", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "setProgress", "(II)V", "isLocked", "onLockStateChanged", "(Z)V", "v", "onClick", "(Landroid/view/View;)V", "Landroid/widget/SeekBar;", "seekBar", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "onStopTrackingTouch", NotificationCompat.CATEGORY_PROGRESS, "fromUser", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "mControlWrapper", "Lcom/disney/wdpro/media_player_lib/controller/base/ControlWrapper;", "Landroid/view/ViewGroup;", "mBottomContainer", "Landroid/view/ViewGroup;", "mControllersBar", "Landroid/widget/TextView;", "mTotalTime", "Landroid/widget/TextView;", "mCurrTime", "mVideoProgress", "Landroid/widget/SeekBar;", "Landroid/widget/ProgressBar;", "mBottomProgress", "Landroid/widget/ProgressBar;", "Landroid/widget/ImageView;", "mPlayButton", "Landroid/widget/ImageView;", "mIsDragging", "Z", "mIsShowBottomProgress", "mFullScreen", "muteBtn", "I", "layoutId", UIProperty.action_value, "bannerDataBean", "getBannerDataBean", "()Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "setBannerDataBean", "(Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;)V", "Lcom/disney/wdpro/media_player_lib/banner/BannerViewModel;", "bannerViewModel", "Lcom/disney/wdpro/media_player_lib/banner/BannerViewModel;", "getBannerViewModel", "()Lcom/disney/wdpro/media_player_lib/banner/BannerViewModel;", "setBannerViewModel", "(Lcom/disney/wdpro/media_player_lib/banner/BannerViewModel;)V", "shdr-media-player-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerControlBarView extends FrameLayout implements IControlComponent, View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    private BannerDataBean bannerDataBean;
    private BannerViewModel bannerViewModel;
    private final BannerDataBean itemBannerBean;
    private final int layoutId;
    private ViewGroup mBottomContainer;
    private ProgressBar mBottomProgress;
    private ControlWrapper mControlWrapper;
    private ViewGroup mControllersBar;
    private TextView mCurrTime;
    private ImageView mFullScreen;
    private boolean mIsDragging;
    private boolean mIsShowBottomProgress;
    private ImageView mPlayButton;
    private TextView mTotalTime;
    private SeekBar mVideoProgress;
    private ImageView muteBtn;
    private int videoPlayProgress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerControlBarView(Context context, AttributeSet attributeSet, int i, BannerDataBean bannerDataBean) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.itemBannerBean = bannerDataBean;
        this.videoPlayProgress = -1;
        int i2 = R$layout.view_video_control_bar_view;
        this.layoutId = i2;
        LayoutInflater.from(context).inflate(i2, (ViewGroup) this, true);
        this.mFullScreen = (ImageView) findViewById(R$id.fullscreen);
        this.muteBtn = (ImageView) findViewById(R$id.mute_btn);
        this.mBottomContainer = (ViewGroup) findViewById(R$id.bottom_container);
        this.mVideoProgress = (SeekBar) findViewById(R$id.seekBar);
        this.mTotalTime = (TextView) findViewById(R$id.total_time);
        this.mCurrTime = (TextView) findViewById(R$id.curr_time);
        this.mPlayButton = (ImageView) findViewById(R$id.iv_play);
        this.mBottomProgress = (ProgressBar) findViewById(R$id.bottom_progress);
        this.mControllersBar = (ViewGroup) findViewById(R$id.controllers_bar);
        initView();
    }

    public /* synthetic */ BannerControlBarView(Context context, AttributeSet attributeSet, int i, BannerDataBean bannerDataBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? -1 : i, bannerDataBean);
    }

    private final void analyticsVideoPlay(int videoPlayProgress, boolean isVideoStartPlayTrack) {
        BannerDataBean bannerDataBean = this.itemBannerBean;
        if (bannerDataBean != null) {
            bannerDataBean.setVideoStartPlayTrack(Boolean.valueOf(isVideoStartPlayTrack));
            this.itemBannerBean.setVideoCompletePercentage(videoPlayProgress / 10);
            BannerViewModel bannerViewModel = this.bannerViewModel;
            if (bannerViewModel != null) {
                bannerViewModel.postIsVideoPlayTrackModel(this.itemBannerBean);
            }
        }
    }

    private final int getScreenHeight() {
        if (isLandscape()) {
            return 0;
        }
        return PlayerUtils.getScreenHeight(getContext(), false);
    }

    private final void initControllerBar() {
        FullScreenUtils fullScreenUtils = FullScreenUtils.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (!fullScreenUtils.isVerticalScree(resources)) {
            resetControllerBar();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        ViewGroup viewGroup = this.mControllersBar;
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) ((PlayerUtils.getScreenWidth(getContext(), false) * 0.48387098f) / 2);
        viewGroup.setLayoutParams(layoutParams);
    }

    private final void initView() {
        setVisibility(8);
        this.mPlayButton.setOnClickListener(this);
        this.mVideoProgress.setOnSeekBarChangeListener(this);
        this.mFullScreen.setOnClickListener(this);
        this.muteBtn.setOnClickListener(this);
    }

    private final boolean isLandscape() {
        return PlayerUtils.scanForActivity(getContext()).getRequestedOrientation() == 0;
    }

    private final void resetControllerBar() {
        this.mFullScreen.setSelected(isLandscape());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        ViewGroup viewGroup = this.mControllersBar;
        layoutParams.gravity = 80;
        layoutParams.topMargin = 0;
        viewGroup.setLayoutParams(layoutParams);
    }

    private final void resetVideoProgress() {
        setVisibility(8);
        this.mBottomProgress.setProgress(0);
        this.mBottomProgress.setSecondaryProgress(0);
        this.mVideoProgress.setProgress(0);
        this.mVideoProgress.setSecondaryProgress(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void synchronizeMute() {
        boolean zIsMute;
        BannerViewModel bannerViewModel = this.bannerViewModel;
        if (bannerViewModel != null) {
            zIsMute = bannerViewModel.isMuteBanner();
        } else {
            BannerDataBean bannerDataBean = this.bannerDataBean;
            zIsMute = bannerDataBean != null ? bannerDataBean.isMute() : false;
        }
        ControlWrapper controlWrapper = this.mControlWrapper;
        ControlWrapper controlWrapper2 = null;
        if (controlWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper = null;
        }
        if (controlWrapper.isMute() != zIsMute) {
            ControlWrapper controlWrapper3 = this.mControlWrapper;
            if (controlWrapper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                controlWrapper3 = null;
            }
            controlWrapper3.setMute(zIsMute);
            ImageView imageView = this.muteBtn;
            ControlWrapper controlWrapper4 = this.mControlWrapper;
            if (controlWrapper4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            } else {
                controlWrapper2 = controlWrapper4;
            }
            imageView.setSelected(controlWrapper2.isMute());
        }
    }

    private final void toggleLandscape() {
        Activity activityScanForActivity = PlayerUtils.scanForActivity(getContext());
        if (isLandscape()) {
            activityScanForActivity.setRequestedOrientation(1);
            this.mFullScreen.setSelected(false);
        } else {
            activityScanForActivity.setRequestedOrientation(0);
            this.mFullScreen.setSelected(true);
        }
        initControllerBar();
    }

    private final void toggleMute() {
        ControlWrapper controlWrapper = this.mControlWrapper;
        ControlWrapper controlWrapper2 = null;
        if (controlWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper = null;
        }
        ControlWrapper controlWrapper3 = this.mControlWrapper;
        if (controlWrapper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper3 = null;
        }
        controlWrapper.setMute(!controlWrapper3.isMute());
        ImageView imageView = this.muteBtn;
        ControlWrapper controlWrapper4 = this.mControlWrapper;
        if (controlWrapper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper4 = null;
        }
        imageView.setSelected(controlWrapper4.isMute());
        BannerDataBean bannerDataBean = this.bannerDataBean;
        if (bannerDataBean != null) {
            ControlWrapper controlWrapper5 = this.mControlWrapper;
            if (controlWrapper5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                controlWrapper5 = null;
            }
            bannerDataBean.setMute(controlWrapper5.isMute());
        }
        BannerViewModel bannerViewModel = this.bannerViewModel;
        if (bannerViewModel != null) {
            ControlWrapper controlWrapper6 = this.mControlWrapper;
            if (controlWrapper6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            } else {
                controlWrapper2 = controlWrapper6;
            }
            bannerViewModel.setMuteBanner(controlWrapper2.isMute());
        }
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        Intrinsics.checkNotNullParameter(controlWrapper, "controlWrapper");
        this.mControlWrapper = controlWrapper;
    }

    public final BannerDataBean getBannerDataBean() {
        return this.bannerDataBean;
    }

    public final BannerViewModel getBannerViewModel() {
        return this.bannerViewModel;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public View getView() {
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        NBSActionInstrumentation.onClickEventEnter(v);
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R$id.fullscreen) {
            toggleLandscape();
        } else if (id == R$id.iv_play) {
            ControlWrapper controlWrapper = this.mControlWrapper;
            if (controlWrapper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                controlWrapper = null;
            }
            controlWrapper.togglePlay();
        } else if (id == R$id.mute_btn) {
            toggleMute();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(v);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        initControllerBar();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onLockStateChanged(boolean isLocked) {
        onVisibilityChanged(!isLocked, (Animation) null);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayStateChanged(int playState) {
        ControlWrapper controlWrapper = null;
        switch (playState) {
            case -1:
                setVisibility(8);
                analyticsVideoPlay(this.videoPlayProgress, false);
                break;
            case 0:
                resetVideoProgress();
                break;
            case 1:
                setVisibility(8);
                analyticsVideoPlay(0, true);
                break;
            case 2:
            case 8:
                setVisibility(8);
                break;
            case 3:
                setVisibility(0);
                this.mPlayButton.setSelected(true);
                if (this.mIsShowBottomProgress) {
                    ControlWrapper controlWrapper2 = this.mControlWrapper;
                    if (controlWrapper2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                        controlWrapper2 = null;
                    }
                    if (controlWrapper2.isShowing()) {
                        this.mBottomProgress.setVisibility(8);
                        this.mBottomContainer.setVisibility(0);
                    } else {
                        this.mBottomContainer.setVisibility(8);
                        this.mBottomProgress.setVisibility(0);
                    }
                } else {
                    this.mBottomContainer.setVisibility(8);
                }
                ControlWrapper controlWrapper3 = this.mControlWrapper;
                if (controlWrapper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                } else {
                    controlWrapper = controlWrapper3;
                }
                controlWrapper.startProgress();
                synchronizeMute();
                initControllerBar();
                break;
            case 4:
                this.mPlayButton.setSelected(false);
                analyticsVideoPlay(this.videoPlayProgress, false);
                break;
            case 5:
                resetVideoProgress();
                analyticsVideoPlay(1000, false);
                break;
            case 6:
            case 7:
                ImageView imageView = this.mPlayButton;
                ControlWrapper controlWrapper4 = this.mControlWrapper;
                if (controlWrapper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                } else {
                    controlWrapper = controlWrapper4;
                }
                imageView.setSelected(controlWrapper.isPlaying());
                break;
        }
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayerStateChanged(int playerState) {
        if (playerState == 10) {
            this.mFullScreen.setSelected(false);
        } else if (playerState == 11) {
            this.mFullScreen.setSelected(true);
        }
        Activity activityScanForActivity = PlayerUtils.scanForActivity(getContext());
        if (activityScanForActivity != null) {
            ControlWrapper controlWrapper = this.mControlWrapper;
            ControlWrapper controlWrapper2 = null;
            if (controlWrapper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                controlWrapper = null;
            }
            if (controlWrapper.hasCutout()) {
                int requestedOrientation = activityScanForActivity.getRequestedOrientation();
                ControlWrapper controlWrapper3 = this.mControlWrapper;
                if (controlWrapper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                } else {
                    controlWrapper2 = controlWrapper3;
                }
                int cutoutHeight = controlWrapper2.getCutoutHeight();
                if (requestedOrientation == 0) {
                    this.mBottomContainer.setPadding(cutoutHeight, 0, 0, 0);
                    this.mBottomProgress.setPadding(cutoutHeight, 0, 0, 0);
                } else if (requestedOrientation == 1) {
                    this.mBottomContainer.setPadding(0, 0, 0, 0);
                    this.mBottomProgress.setPadding(0, 0, 0, 0);
                } else {
                    if (requestedOrientation != 8) {
                        return;
                    }
                    this.mBottomContainer.setPadding(0, 0, cutoutHeight, 0);
                    this.mBottomProgress.setPadding(0, 0, cutoutHeight, 0);
                }
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        if (fromUser) {
            ControlWrapper controlWrapper = this.mControlWrapper;
            if (controlWrapper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                controlWrapper = null;
            }
            this.mCurrTime.setText(PlayerUtils.stringForTime((int) ((controlWrapper.getDuration() * ((long) progress)) / ((long) this.mVideoProgress.getMax()))));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.mIsDragging = true;
        ControlWrapper controlWrapper = this.mControlWrapper;
        ControlWrapper controlWrapper2 = null;
        if (controlWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper = null;
        }
        controlWrapper.stopProgress();
        ControlWrapper controlWrapper3 = this.mControlWrapper;
        if (controlWrapper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
        } else {
            controlWrapper2 = controlWrapper3;
        }
        controlWrapper2.stopFadeOut();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        ControlWrapper controlWrapper = this.mControlWrapper;
        ControlWrapper controlWrapper2 = null;
        if (controlWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper = null;
        }
        long duration = (controlWrapper.getDuration() * ((long) seekBar.getProgress())) / ((long) this.mVideoProgress.getMax());
        ControlWrapper controlWrapper3 = this.mControlWrapper;
        if (controlWrapper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper3 = null;
        }
        controlWrapper3.seekTo(duration);
        this.mIsDragging = false;
        ControlWrapper controlWrapper4 = this.mControlWrapper;
        if (controlWrapper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper4 = null;
        }
        controlWrapper4.startProgress();
        ControlWrapper controlWrapper5 = this.mControlWrapper;
        if (controlWrapper5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
        } else {
            controlWrapper2 = controlWrapper5;
        }
        controlWrapper2.startFadeOut();
        SensorsDataAutoTrackHelper.trackViewOnClick(seekBar);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onVisibilityChanged(boolean isVisible, Animation anim) {
        if (isVisible) {
            this.mBottomContainer.setVisibility(0);
            this.mBottomContainer.startAnimation(anim);
            if (this.mIsShowBottomProgress) {
                this.mBottomProgress.setVisibility(8);
                return;
            }
            return;
        }
        this.mBottomContainer.setVisibility(8);
        this.mBottomContainer.startAnimation(anim);
        if (this.mIsShowBottomProgress) {
            this.mBottomProgress.setVisibility(0);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            this.mBottomProgress.startAnimation(alphaAnimation);
        }
    }

    public final void setBannerDataBean(BannerDataBean bannerDataBean) {
        if (bannerDataBean != null) {
            post(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerControlBarView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.synchronizeMute();
                }
            });
        }
        this.bannerDataBean = bannerDataBean;
    }

    public final void setBannerViewModel(BannerViewModel bannerViewModel) {
        if (bannerViewModel != null) {
            post(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerControlBarView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.synchronizeMute();
                }
            });
        }
        this.bannerViewModel = bannerViewModel;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void setProgress(int duration, int position) {
        if (this.mIsDragging) {
            return;
        }
        if (duration > 0) {
            this.mVideoProgress.setEnabled(true);
            int max = (int) (((((double) position) * 1.0d) / ((double) duration)) * ((double) this.mVideoProgress.getMax()));
            this.videoPlayProgress = max;
            this.mVideoProgress.setProgress(max);
            this.mBottomProgress.setProgress(this.videoPlayProgress);
        } else {
            this.mVideoProgress.setEnabled(false);
        }
        ControlWrapper controlWrapper = this.mControlWrapper;
        if (controlWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper = null;
        }
        int bufferedPercentage = controlWrapper.getBufferedPercentage();
        if (bufferedPercentage >= 95) {
            SeekBar seekBar = this.mVideoProgress;
            seekBar.setSecondaryProgress(seekBar.getMax());
            ProgressBar progressBar = this.mBottomProgress;
            progressBar.setSecondaryProgress(progressBar.getMax());
        } else {
            int i = bufferedPercentage * 10;
            this.mVideoProgress.setSecondaryProgress(i);
            this.mBottomProgress.setSecondaryProgress(i);
        }
        this.mTotalTime.setText(PlayerUtils.stringForTime(duration));
        this.mCurrTime.setText(PlayerUtils.stringForTime(position));
    }
}
