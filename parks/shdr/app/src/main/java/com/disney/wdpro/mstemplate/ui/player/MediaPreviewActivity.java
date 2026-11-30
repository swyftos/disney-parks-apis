package com.disney.wdpro.mstemplate.ui.player;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.BaseActivity;
import com.disney.wdpro.mstemplate.common.Constant;
import com.disney.wdpro.mstemplate.databinding.ActivityMediaPreviewBinding;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.mstemplate.utils.ImageViewExtKt;
import com.disney.wdpro.park.finder.BaymaxTabViewModel;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0013\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0014J\u0018\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0017J\u0018\u0010!\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0016J\u0018\u0010$\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\tH\u0016J\b\u0010&\u001a\u00020\u0016H\u0014J\u0012\u0010'\u001a\u00020\u00162\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020\u0016H\u0016J\b\u0010+\u001a\u00020\u0016H\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006,"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/player/MediaPreviewActivity;", "Lcom/disney/wdpro/mstemplate/base/BaseActivity;", "Lcom/disney/wdpro/mstemplate/databinding/ActivityMediaPreviewBinding;", "Landroidx/media3/exoplayer/analytics/AnalyticsListener;", "<init>", "()V", "mPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "isFirstResume", "", "previewUrl", "", "isVideo", "handler", "Landroid/os/Handler;", BaymaxTabViewModel.STATE_CURRENT_TAB, "", "total", "updateRunnable", "com/disney/wdpro/mstemplate/ui/player/MediaPreviewActivity$updateRunnable$1", "Lcom/disney/wdpro/mstemplate/ui/player/MediaPreviewActivity$updateRunnable$1;", "backPressed", "", "initListener", "initializePlayer", "startPLayer", "stopPLayer", "onStop", "onPlaybackStateChanged", "eventTime", "Landroidx/media3/exoplayer/analytics/AnalyticsListener$EventTime;", "state", "", "onPlayerError", "error", "Landroidx/media3/common/PlaybackException;", "onIsPlayingChanged", "isPlaying", "onResume", "initData", "savedInstanceState", "Landroid/os/Bundle;", "initView", "onDestroy", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@UnstableApi
public final class MediaPreviewActivity extends BaseActivity<ActivityMediaPreviewBinding> implements AnalyticsListener {
    private long current;
    private Handler handler;
    private boolean isVideo;
    private ExoPlayer mPlayer;
    private String previewUrl;
    private long total;
    private boolean isFirstResume = true;
    private final MediaPreviewActivity$updateRunnable$1 updateRunnable = new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.player.MediaPreviewActivity$updateRunnable$1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MediaPreviewActivity mediaPreviewActivity = this.this$0;
            ExoPlayer exoPlayer = mediaPreviewActivity.mPlayer;
            mediaPreviewActivity.current = exoPlayer != null ? exoPlayer.getCurrentPosition() : 0L;
            MediaPreviewActivity mediaPreviewActivity2 = this.this$0;
            ExoPlayer exoPlayer2 = mediaPreviewActivity2.mPlayer;
            mediaPreviewActivity2.total = exoPlayer2 != null ? exoPlayer2.getDuration() : 0L;
            MediaPreviewActivity.access$getMBinding(this.this$0).textCurrentTime.setText(ExtendedKt.formatTime(this.this$0.current));
            MediaPreviewActivity.access$getMBinding(this.this$0).seekBarVideo.setMax((int) this.this$0.total);
            MediaPreviewActivity.access$getMBinding(this.this$0).seekBarVideo.setProgress((int) this.this$0.current);
            Handler handler = this.this$0.handler;
            if (handler != null) {
                handler.postDelayed(this, 1000L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    public static final /* synthetic */ ActivityMediaPreviewBinding access$getMBinding(MediaPreviewActivity mediaPreviewActivity) {
        return mediaPreviewActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$0(MediaPreviewActivity mediaPreviewActivity, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mediaPreviewActivity.backPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$1(MediaPreviewActivity mediaPreviewActivity, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ExoPlayer exoPlayer = mediaPreviewActivity.mPlayer;
        if (exoPlayer == null || !exoPlayer.isPlaying()) {
            mediaPreviewActivity.startPLayer();
        } else {
            mediaPreviewActivity.stopPLayer();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initializePlayer() {
        String str;
        if (this.isVideo && (str = this.previewUrl) != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this).build();
                this.mPlayer = exoPlayerBuild;
                if (exoPlayerBuild != null) {
                    exoPlayerBuild.addAnalyticsListener(this);
                    ((ActivityMediaPreviewBinding) getMBinding()).playerView.setPlayer(exoPlayerBuild);
                    try {
                        MediaItem mediaItemFromUri = MediaItem.fromUri(str);
                        Intrinsics.checkNotNullExpressionValue(mediaItemFromUri, "fromUri(...)");
                        exoPlayerBuild.setMediaItem(mediaItemFromUri);
                        exoPlayerBuild.prepare();
                        exoPlayerBuild.setRepeatMode(1);
                        exoPlayerBuild.setPlayWhenReady(true);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    private final void startPLayer() {
        getMBinding().imagePlayer.setImageResource(R.drawable.ic_player_start);
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
        ExoPlayer exoPlayer2 = this.mPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.play();
        }
    }

    private final void stopPLayer() {
        getMBinding().imagePlayer.setImageResource(R.drawable.ic_player_stop);
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
        ExoPlayer exoPlayer2 = this.mPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.pause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void backPressed() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initData(Bundle savedInstanceState) {
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("previewUrl");
            if (stringExtra == null) {
                return;
            }
            this.previewUrl = stringExtra;
            boolean z = intent.getIntExtra(Constant.MEDIA_TYPE, 1) == 1;
            this.isVideo = z;
            if (z) {
                String str = this.previewUrl;
                this.isVideo = !(str != null ? ExtendedKt.isGif(str) : false);
            }
        }
        if (this.handler == null) {
            this.handler = new Handler(Looper.getMainLooper());
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initListener() {
        super.initListener();
        ExtendedKt.clickWithTrigger$default(getMBinding().includeTitle.icBaseBack, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.player.MediaPreviewActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaPreviewActivity.initListener$lambda$0(this.f$0, (AppCompatImageView) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(getMBinding().imagePlayer, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.player.MediaPreviewActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaPreviewActivity.initListener$lambda$1(this.f$0, (AppCompatImageView) obj);
            }
        }, 1, null);
        getMBinding().seekBarVideo.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.disney.wdpro.mstemplate.ui.player.MediaPreviewActivity.initListener.3
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    ExoPlayer exoPlayer = MediaPreviewActivity.this.mPlayer;
                    long duration = exoPlayer != null ? exoPlayer.getDuration() : 0L;
                    if (duration > 0) {
                        long max = (long) ((duration * ((long) progress)) / MediaPreviewActivity.access$getMBinding(MediaPreviewActivity.this).seekBarVideo.getMax());
                        ExoPlayer exoPlayer2 = MediaPreviewActivity.this.mPlayer;
                        if (exoPlayer2 != null) {
                            exoPlayer2.seekTo(max);
                        }
                    }
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            @SensorsDataInstrumented
            public void onStopTrackingTouch(SeekBar seekBar) {
                SensorsDataAutoTrackHelper.trackViewOnClick(seekBar);
            }
        });
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initView() {
        ActivityMediaPreviewBinding mBinding = getMBinding();
        mBinding.groupPlayer.setVisibility(this.isVideo ? 0 : 4);
        mBinding.playerView.setVisibility(this.isVideo ? 0 : 8);
        mBinding.imagePreview.setVisibility(this.isVideo ? 8 : 0);
        String str = this.previewUrl;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        AppCompatImageView imagePreview = getMBinding().imagePreview;
        Intrinsics.checkNotNullExpressionValue(imagePreview, "imagePreview");
        String str2 = this.previewUrl;
        int i = R.color.black;
        ImageViewExtKt.loadImage((ImageView) imagePreview, str2, false, i, i);
        initializePlayer();
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        try {
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacks(this.updateRunnable);
            }
            this.handler = null;
            ExoPlayer exoPlayer = this.mPlayer;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            ExoPlayer exoPlayer2 = this.mPlayer;
            if (exoPlayer2 != null) {
                exoPlayer2.removeAnalyticsListener(this);
            }
            ExoPlayer exoPlayer3 = this.mPlayer;
            if (exoPlayer3 != null) {
                exoPlayer3.release();
            }
            this.mPlayer = null;
            this.previewUrl = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onIsPlayingChanged(AnalyticsListener.EventTime eventTime, boolean isPlaying) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        super.onIsPlayingChanged(eventTime, isPlaying);
        if (isPlaying) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(this.updateRunnable);
                return;
            }
            return;
        }
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.removeCallbacks(this.updateRunnable);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    @SuppressLint({"SetTextI18n"})
    public void onPlaybackStateChanged(AnalyticsListener.EventTime eventTime, int state) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        super.onPlaybackStateChanged(eventTime, state);
        if (state == 3) {
            ExoPlayer exoPlayer = this.mPlayer;
            getMBinding().textDuration.setText(ExtendedKt.formatTime(exoPlayer != null ? exoPlayer.getDuration() : 0L));
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(this.updateRunnable);
                return;
            }
            return;
        }
        if (state != 4) {
            return;
        }
        stopPLayer();
        ExoPlayer exoPlayer2 = this.mPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.seekTo(0L);
        }
        getMBinding().seekBarVideo.setProgress(0);
        getMBinding().textCurrentTime.setText("00:00");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onPlayerError(AnalyticsListener.EventTime eventTime, PlaybackException error) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(error, "error");
        super.onPlayerError(eventTime, error);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        if (this.isFirstResume) {
            this.isFirstResume = false;
        } else {
            this.isFirstResume = false;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onStop() {
        super.onStop();
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }
}
