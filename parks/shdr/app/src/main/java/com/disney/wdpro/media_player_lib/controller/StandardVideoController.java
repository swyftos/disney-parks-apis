package com.disney.wdpro.media_player_lib.controller;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.R$string;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.controller.base.GestureVideoController;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class StandardVideoController extends GestureVideoController implements View.OnClickListener {
    private BannerViewModel bannerViewModel;
    private BannerDataBean itemBannerBean;
    protected ProgressBar mLoadingProgress;
    protected ImageView mLockButton;
    private OnBackPressedListener onBackPressedListener;
    private int videoPlayProgress;

    public interface OnBackPressedListener {
        void onBack();
    }

    public StandardVideoController(Context context) {
        this(context, null);
    }

    public StandardVideoController(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StandardVideoController(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public StandardVideoController(Context context, BannerViewModel bannerViewModel, BannerDataBean bannerDataBean) {
        this(context, null);
        this.bannerViewModel = bannerViewModel;
        this.itemBannerBean = bannerDataBean;
    }

    private void analyticsVideoPlay(int i, boolean z) {
        BannerDataBean bannerDataBean = this.itemBannerBean;
        if (bannerDataBean == null || this.bannerViewModel == null) {
            return;
        }
        bannerDataBean.setVideoStartPlayTrack(Boolean.valueOf(z));
        this.itemBannerBean.setVideoCompletePercentage(i / 10);
        this.bannerViewModel.postIsVideoPlayTrackModel(this.itemBannerBean);
    }

    private boolean isBackArea(MotionEvent motionEvent) {
        return motionEvent.getRawY() < ((float) (((double) getBottom()) * 0.4d)) || motionEvent.getRawY() > ((float) (((double) getBottom()) * 0.7d));
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.BaseVideoController
    protected int getLayoutId() {
        return R$layout.dkplayer_layout_standard_controller;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.GestureVideoController, com.disney.wdpro.media_player_lib.controller.base.BaseVideoController
    protected void initView() {
        super.initView();
        ImageView imageView = (ImageView) findViewById(R$id.lock);
        this.mLockButton = imageView;
        imageView.setOnClickListener(this);
        this.mLoadingProgress = (ProgressBar) findViewById(R$id.loading);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.BaseVideoController
    public boolean onBackPressed() {
        if (!isLocked()) {
            return this.mControlWrapper.isFullScreen() ? stopFullScreen() : super.onBackPressed();
        }
        show();
        Toast.makeText(getContext(), R$string.dkplayer_lock_tip, 0).show();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == R$id.lock) {
            this.mControlWrapper.toggleLockState();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.GestureVideoController, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        OnBackPressedListener onBackPressedListener;
        if (isBackArea(motionEvent) && (onBackPressedListener = this.onBackPressedListener) != null) {
            onBackPressedListener.onBack();
        }
        return super.onDown(motionEvent);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.BaseVideoController
    protected void onLockStateChanged(boolean z) {
        if (z) {
            this.mLockButton.setSelected(true);
            Toast.makeText(getContext(), R$string.dkplayer_locked, 0).show();
        } else {
            this.mLockButton.setSelected(false);
            Toast.makeText(getContext(), R$string.dkplayer_unlocked, 0).show();
        }
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.BaseVideoController
    protected void onPlayStateChanged(int i) {
        super.onPlayStateChanged(i);
        switch (i) {
            case -1:
            case 4:
                this.mLoadingProgress.setVisibility(8);
                analyticsVideoPlay(this.videoPlayProgress, false);
                break;
            case 0:
                this.mLockButton.setSelected(false);
                this.mLoadingProgress.setVisibility(8);
                break;
            case 1:
                analyticsVideoPlay(0, true);
                this.mLoadingProgress.setVisibility(0);
                break;
            case 2:
            case 7:
                this.mLoadingProgress.setVisibility(8);
                break;
            case 3:
                this.mLoadingProgress.setVisibility(8);
                this.mControlWrapper.startProgress();
                break;
            case 5:
                this.mLoadingProgress.setVisibility(8);
                this.mLockButton.setVisibility(8);
                this.mLockButton.setSelected(false);
                this.mControlWrapper.stopProgress();
                analyticsVideoPlay(1000, false);
                break;
            case 6:
                this.mLoadingProgress.setVisibility(0);
                break;
        }
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.BaseVideoController
    protected void onPlayerStateChanged(int i) {
        super.onPlayerStateChanged(i);
        if (i == 10) {
            setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.mLockButton.setVisibility(8);
        } else if (i == 11) {
            if (isShowing()) {
                this.mLockButton.setVisibility(0);
            } else {
                this.mLockButton.setVisibility(8);
            }
        }
        if (this.mActivity == null || !hasCutout()) {
            return;
        }
        int requestedOrientation = this.mActivity.getRequestedOrientation();
        int iDp2px = PlayerUtils.dp2px(getContext(), 24.0f);
        int cutoutHeight = getCutoutHeight();
        if (requestedOrientation == 1) {
            ((FrameLayout.LayoutParams) this.mLockButton.getLayoutParams()).setMargins(iDp2px, 0, iDp2px, 0);
            return;
        }
        if (requestedOrientation == 0) {
            int i2 = iDp2px + cutoutHeight;
            ((FrameLayout.LayoutParams) this.mLockButton.getLayoutParams()).setMargins(i2, 0, i2, 0);
        } else if (requestedOrientation == 8) {
            ((FrameLayout.LayoutParams) this.mLockButton.getLayoutParams()).setMargins(iDp2px, 0, iDp2px, 0);
        }
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.BaseVideoController
    protected void onVisibilityChanged(boolean z, Animation animation) {
        if (this.mControlWrapper.isFullScreen()) {
            if (!z) {
                this.mLockButton.setVisibility(8);
                if (animation != null) {
                    this.mLockButton.startAnimation(animation);
                    return;
                }
                return;
            }
            if (this.mLockButton.getVisibility() == 8) {
                this.mLockButton.setVisibility(0);
                if (animation != null) {
                    this.mLockButton.startAnimation(animation);
                }
            }
        }
    }

    public void setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.BaseVideoController
    protected void setProgress(int i, int i2) {
        super.setProgress(i, i2);
        this.videoPlayProgress = (int) (((((double) i2) * 1.0d) / ((double) i)) * 1000.0d);
    }
}
