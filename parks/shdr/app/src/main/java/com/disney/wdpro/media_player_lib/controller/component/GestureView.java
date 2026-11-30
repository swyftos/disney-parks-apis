package com.disney.wdpro.media_player_lib.controller.component;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.disney.wdpro.media_player_lib.R$drawable;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.controller.base.ControlWrapper;
import com.disney.wdpro.media_player_lib.controller.base.IGestureComponent;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GestureView extends FrameLayout implements IGestureComponent {
    private LinearLayout mCenterContainer;
    private ControlWrapper mControlWrapper;
    private ImageView mIcon;
    private ProgressBar mProgressPercent;
    private TextView mTextPercent;

    public GestureView(Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(R$layout.dkplayer_layout_gesture_control_view, (ViewGroup) this, true);
        this.mIcon = (ImageView) findViewById(R$id.iv_icon);
        this.mProgressPercent = (ProgressBar) findViewById(R$id.pro_percent);
        this.mTextPercent = (TextView) findViewById(R$id.tv_percent);
        this.mCenterContainer = (LinearLayout) findViewById(R$id.center_container);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        this.mControlWrapper = controlWrapper;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public View getView() {
        return this;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IGestureComponent
    public void onBrightnessChange(int i) {
        this.mProgressPercent.setVisibility(0);
        this.mIcon.setImageResource(R$drawable.dkplayer_ic_action_brightness);
        this.mTextPercent.setText(i + "%");
        this.mProgressPercent.setProgress(i);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onLockStateChanged(boolean z) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayStateChanged(int i) {
        if (i == 0 || i == 8 || i == 1 || i == 2 || i == -1 || i == 5) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayerStateChanged(int i) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IGestureComponent
    public void onPositionChange(int i, int i2, int i3) {
        this.mProgressPercent.setVisibility(8);
        if (i > i2) {
            this.mIcon.setImageResource(R$drawable.dkplayer_ic_action_fast_forward);
        } else {
            this.mIcon.setImageResource(R$drawable.dkplayer_ic_action_fast_rewind);
        }
        this.mTextPercent.setText(String.format("%s/%s", PlayerUtils.stringForTime(i), PlayerUtils.stringForTime(i3)));
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IGestureComponent
    public void onStartSlide() {
        this.mControlWrapper.hide();
        this.mCenterContainer.setVisibility(0);
        this.mCenterContainer.setAlpha(1.0f);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IGestureComponent
    public void onStopSlide() {
        this.mCenterContainer.animate().alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.media_player_lib.controller.component.GestureView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                GestureView.this.mCenterContainer.setVisibility(8);
            }
        }).start();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onVisibilityChanged(boolean z, Animation animation) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IGestureComponent
    public void onVolumeChange(int i) {
        this.mProgressPercent.setVisibility(0);
        if (i <= 0) {
            this.mIcon.setImageResource(R$drawable.dkplayer_ic_action_volume_off);
        } else {
            this.mIcon.setImageResource(R$drawable.dkplayer_ic_action_volume_up);
        }
        this.mTextPercent.setText(i + "%");
        this.mProgressPercent.setProgress(i);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void setProgress(int i, int i2) {
    }
}
