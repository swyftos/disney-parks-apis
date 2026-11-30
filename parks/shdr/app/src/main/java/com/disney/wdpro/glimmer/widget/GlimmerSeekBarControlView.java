package com.disney.wdpro.glimmer.widget;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatImageView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.glimmer.databinding.ViewSeekbarControllerBinding;
import com.disney.wdpro.glimmer.di.GlimmerComponentProvider;
import com.disney.wdpro.media_player_lib.controller.base.ControlWrapper;
import com.disney.wdpro.media_player_lib.controller.base.IControlComponent;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u000fH\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0016J\u001a\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\tH\u0016J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\tH\u0016J\u0018\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0016J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\rH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/glimmer/widget/GlimmerSeekBarControlView;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/media_player_lib/controller/base/IControlComponent;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mIsDragging", "", "mControlWrapper", "Lcom/disney/wdpro/media_player_lib/controller/base/ControlWrapper;", "viewBinding", "Lcom/disney/wdpro/glimmer/databinding/ViewSeekbarControllerBinding;", "initListener", "", "onClick", "v", "Landroid/view/View;", "attach", "controlWrapper", "getView", "onVisibilityChanged", "isVisible", MapBundleKey.MapObjKey.OBJ_ANIMATION, "Landroid/view/animation/Animation;", "onPlayStateChanged", "playState", "onPlayerStateChanged", "playerState", "setProgress", "duration", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onLockStateChanged", "isLocked", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GlimmerSeekBarControlView extends FrameLayout implements IControlComponent, View.OnClickListener {
    private ControlWrapper mControlWrapper;
    private boolean mIsDragging;
    private final ViewSeekbarControllerBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlimmerSeekBarControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ComponentCallbacks2 application = ((Activity) context).getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.glimmer.di.GlimmerComponentProvider");
        ((GlimmerComponentProvider) application).getGlimmerComponent().inject(this);
        this.viewBinding = ViewSeekbarControllerBinding.inflate(LayoutInflater.from(context), this, true);
        setVisibility(8);
        initListener();
    }

    public /* synthetic */ GlimmerSeekBarControlView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void initListener() {
        this.viewBinding.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerSeekBarControlView.initListener.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    ControlWrapper controlWrapper = GlimmerSeekBarControlView.this.mControlWrapper;
                    if (controlWrapper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                        controlWrapper = null;
                    }
                    GlimmerSeekBarControlView.this.viewBinding.currTimeTextView.setText(PlayerUtils.stringForTime((int) ((controlWrapper.getDuration() * ((long) i)) / ((long) GlimmerSeekBarControlView.this.viewBinding.seekBar.getMax()))));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                GlimmerSeekBarControlView.this.mIsDragging = true;
                ControlWrapper controlWrapper = GlimmerSeekBarControlView.this.mControlWrapper;
                ControlWrapper controlWrapper2 = null;
                if (controlWrapper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                    controlWrapper = null;
                }
                controlWrapper.stopProgress();
                ControlWrapper controlWrapper3 = GlimmerSeekBarControlView.this.mControlWrapper;
                if (controlWrapper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                } else {
                    controlWrapper2 = controlWrapper3;
                }
                controlWrapper2.stopFadeOut();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                ControlWrapper controlWrapper = GlimmerSeekBarControlView.this.mControlWrapper;
                ControlWrapper controlWrapper2 = null;
                if (controlWrapper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                    controlWrapper = null;
                }
                long duration = controlWrapper.getDuration();
                Integer numValueOf = seekBar != null ? Integer.valueOf(seekBar.getProgress()) : null;
                Intrinsics.checkNotNull(numValueOf);
                long jIntValue = (duration * ((long) numValueOf.intValue())) / ((long) GlimmerSeekBarControlView.this.viewBinding.seekBar.getMax());
                ControlWrapper controlWrapper3 = GlimmerSeekBarControlView.this.mControlWrapper;
                if (controlWrapper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                    controlWrapper3 = null;
                }
                controlWrapper3.seekTo((int) jIntValue);
                GlimmerSeekBarControlView.this.mIsDragging = false;
                ControlWrapper controlWrapper4 = GlimmerSeekBarControlView.this.mControlWrapper;
                if (controlWrapper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                    controlWrapper4 = null;
                }
                controlWrapper4.startProgress();
                ControlWrapper controlWrapper5 = GlimmerSeekBarControlView.this.mControlWrapper;
                if (controlWrapper5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                } else {
                    controlWrapper2 = controlWrapper5;
                }
                controlWrapper2.startFadeOut();
                SensorsDataAutoTrackHelper.trackViewOnClick(seekBar);
            }
        });
        this.viewBinding.playImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerSeekBarControlView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerSeekBarControlView.initListener$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$0(GlimmerSeekBarControlView glimmerSeekBarControlView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ControlWrapper controlWrapper = glimmerSeekBarControlView.mControlWrapper;
        if (controlWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper = null;
        }
        controlWrapper.togglePlay();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        Intrinsics.checkNotNullParameter(controlWrapper, "controlWrapper");
        this.mControlWrapper = controlWrapper;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public View getView() {
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        NBSActionInstrumentation.onClickEventEnter(v);
        NotImplementedError notImplementedError = new NotImplementedError("An operation is not implemented: Not yet implemented");
        SensorsDataAutoTrackHelper.trackViewOnClick(v);
        NBSActionInstrumentation.onClickEventExit();
        throw notImplementedError;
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
            case 1:
            case 2:
            case 8:
                setVisibility(8);
                break;
            case 0:
            case 5:
                setVisibility(8);
                SeekBar seekBar = this.viewBinding.seekBar;
                seekBar.setProgress(0);
                seekBar.setSecondaryProgress(0);
                break;
            case 3:
                setVisibility(0);
                this.viewBinding.playImageView.setSelected(true);
                ControlWrapper controlWrapper2 = this.mControlWrapper;
                if (controlWrapper2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                    controlWrapper2 = null;
                }
                if (controlWrapper2.isShowing()) {
                    this.viewBinding.bottomContainer.setVisibility(0);
                } else {
                    this.viewBinding.bottomContainer.setVisibility(8);
                }
                ControlWrapper controlWrapper3 = this.mControlWrapper;
                if (controlWrapper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                } else {
                    controlWrapper = controlWrapper3;
                }
                controlWrapper.startProgress();
                break;
            case 4:
                this.viewBinding.playImageView.setSelected(false);
                break;
            case 6:
            case 7:
                AppCompatImageView appCompatImageView = this.viewBinding.playImageView;
                ControlWrapper controlWrapper4 = this.mControlWrapper;
                if (controlWrapper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
                } else {
                    controlWrapper = controlWrapper4;
                }
                appCompatImageView.setSelected(controlWrapper.isPlaying());
                break;
        }
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayerStateChanged(int playerState) {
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
                    this.viewBinding.bottomContainer.setPadding(cutoutHeight, 0, 0, 0);
                } else if (requestedOrientation == 1) {
                    this.viewBinding.bottomContainer.setPadding(0, 0, 0, 0);
                } else {
                    if (requestedOrientation != 8) {
                        return;
                    }
                    this.viewBinding.bottomContainer.setPadding(0, 0, cutoutHeight, 0);
                }
            }
        }
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onVisibilityChanged(boolean isVisible, Animation anim) {
        if (isVisible) {
            this.viewBinding.bottomContainer.setVisibility(0);
            if (anim != null) {
                this.viewBinding.bottomContainer.startAnimation(anim);
                return;
            }
            return;
        }
        this.viewBinding.bottomContainer.setVisibility(8);
        if (anim != null) {
            this.viewBinding.bottomContainer.startAnimation(anim);
        }
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void setProgress(int duration, int position) {
        if (this.mIsDragging) {
            return;
        }
        SeekBar seekBar = this.viewBinding.seekBar;
        if (duration > 0) {
            seekBar.setEnabled(true);
            seekBar.setProgress((int) (((((double) position) * 1.0d) / ((double) duration)) * ((double) seekBar.getMax())));
        } else {
            seekBar.setEnabled(false);
        }
        this.viewBinding.totalTimeTextView.setText(PlayerUtils.stringForTime(duration));
        this.viewBinding.currTimeTextView.setText(PlayerUtils.stringForTime(position));
    }
}
