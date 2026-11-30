package com.disney.wdpro.photopasslib.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.util.DateTimeFormatUtils;
import com.disney.wdpro.profile_ui.utils.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0014J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u001c\u001a\u00020\u0019J\u0006\u0010\u001d\u001a\u00020\u0019J\u0006\u0010\u001e\u001a\u00020\u0019J\u000e\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0014J\b\u0010!\u001a\u00020\u0019H\u0002J\u0016\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nJ \u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0014H\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/VideoControlsView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "seekBar", "Landroid/widget/SeekBar;", "currentTime", "Landroid/widget/TextView;", "durationTxt", "duration", "", "pausedForSeek", "", "isUserSeeking", "init", "", "onFinishInflate", "attachPlayer", "detachPlayer", "isVideoReady", "videoEnded", "updateDuration", "durationMs", "resetProgressControls", "updateProgressControls", "currentPosition", "bufferedPercentage", "updateProgressViews", "currentTimeMillis", "durationMillis", "bufferingPercentage", "formatTime", "", "ms", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoControlsView extends LinearLayout {
    private static final int SEEK_BAR_MAX_VALUE = 100;
    private TextView currentTime;
    private long duration;
    private TextView durationTxt;
    private boolean isUserSeeking;
    private boolean pausedForSeek;

    @Nullable
    private ExoPlayer player;
    private SeekBar seekBar;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoControlsView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatTime(long ms) {
        if (ms <= 0) {
            return "00:00";
        }
        long j = ms / ((long) Constants.MILLIS_PER_SECOND);
        long j2 = 60;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / j2), Long.valueOf(j % j2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void init(Context context) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.video_controls_view, this);
    }

    private final void resetProgressControls() {
        TextView textView = this.currentTime;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentTime");
            textView = null;
        }
        textView.setText(DateTimeFormatUtils.INSTANCE.formatTime(getContext(), 0));
    }

    private final void updateProgressViews(int currentTimeMillis, int durationMillis, int bufferingPercentage) {
        SeekBar seekBar = null;
        if (durationMillis > 0) {
            int i = (int) ((currentTimeMillis / durationMillis) * 100);
            SeekBar seekBar2 = this.seekBar;
            if (seekBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                seekBar2 = null;
            }
            seekBar2.setProgress(i);
            TextView textView = this.currentTime;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentTime");
                textView = null;
            }
            textView.setText(DateTimeFormatUtils.INSTANCE.formatTime(getContext(), currentTimeMillis));
        }
        if (bufferingPercentage > 0) {
            SeekBar seekBar3 = this.seekBar;
            if (seekBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            } else {
                seekBar = seekBar3;
            }
            seekBar.setSecondaryProgress(bufferingPercentage);
        }
    }

    public final void attachPlayer(@NotNull ExoPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.player = player;
    }

    public final void detachPlayer() {
        this.player = null;
        resetProgressControls();
    }

    public final void isVideoReady() {
        SeekBar seekBar = this.seekBar;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar = null;
        }
        seekBar.setEnabled(true);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.current_time);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.currentTime = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.duration);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.durationTxt = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.seek_bar);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.SeekBar");
        SeekBar seekBar = (SeekBar) viewFindViewById3;
        this.seekBar = seekBar;
        SeekBar seekBar2 = null;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar = null;
        }
        seekBar.setMax(100);
        SeekBar seekBar3 = this.seekBar;
        if (seekBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar3 = null;
        }
        seekBar3.setEnabled(false);
        SeekBar seekBar4 = this.seekBar;
        if (seekBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
        } else {
            seekBar2 = seekBar4;
        }
        seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.disney.wdpro.photopasslib.ui.view.VideoControlsView.onFinishInflate.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar5, int progress, boolean fromUser) {
                Intrinsics.checkNotNullParameter(seekBar5, "seekBar");
                if (fromUser) {
                    long progress2 = (long) ((seekBar5.getProgress() / 100.0f) * VideoControlsView.this.duration);
                    ExoPlayer exoPlayer = VideoControlsView.this.player;
                    if (exoPlayer != null) {
                        exoPlayer.seekTo(progress2);
                    }
                    TextView textView = VideoControlsView.this.currentTime;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentTime");
                        textView = null;
                    }
                    textView.setText(VideoControlsView.this.formatTime(progress));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar5) {
                Intrinsics.checkNotNullParameter(seekBar5, "seekBar");
                VideoControlsView.this.isUserSeeking = true;
                ExoPlayer exoPlayer = VideoControlsView.this.player;
                if (exoPlayer == null || !exoPlayer.isPlaying()) {
                    return;
                }
                ExoPlayer exoPlayer2 = VideoControlsView.this.player;
                if (exoPlayer2 != null) {
                    exoPlayer2.pause();
                }
                VideoControlsView.this.pausedForSeek = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar5) {
                Intrinsics.checkNotNullParameter(seekBar5, "seekBar");
                long progress = (long) ((seekBar5.getProgress() / 100.0f) * VideoControlsView.this.duration);
                ExoPlayer exoPlayer = VideoControlsView.this.player;
                if (exoPlayer != null) {
                    exoPlayer.seekTo(progress);
                }
                if (VideoControlsView.this.pausedForSeek) {
                    ExoPlayer exoPlayer2 = VideoControlsView.this.player;
                    if (exoPlayer2 != null) {
                        exoPlayer2.play();
                    }
                    VideoControlsView.this.pausedForSeek = false;
                }
                VideoControlsView.this.isUserSeeking = false;
            }
        });
    }

    public final void updateDuration(long durationMs) {
        this.duration = durationMs;
        TextView textView = this.durationTxt;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("durationTxt");
            textView = null;
        }
        textView.setText(formatTime(durationMs));
    }

    public final void updateProgressControls(int currentPosition, int bufferedPercentage) {
        if (this.isUserSeeking) {
            return;
        }
        updateProgressViews(currentPosition, (int) this.duration, bufferedPercentage);
    }

    public final void videoEnded() {
        resetProgressControls();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoControlsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoControlsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }
}
