package io.flutter.plugins.videoplayer;

import androidx.media3.exoplayer.ExoPlayer;
import com.google.common.collect.b2;
import java.util.List;
import x5.d0;
import x5.g0;
import x5.h0;
import x5.m0;
import x5.r;
import x5.x;
import x5.y;
import x5.z;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class ExoPlayerEventListener implements z.d {
    protected final VideoPlayerCallbacks events;
    protected final ExoPlayer exoPlayer;
    private boolean isInitialized = false;

    protected enum RotationDegrees {
        ROTATE_0(0),
        ROTATE_90(90),
        ROTATE_180(180),
        ROTATE_270(270);

        private final int degrees;

        RotationDegrees(int i) {
            this.degrees = i;
        }

        public static RotationDegrees fromDegrees(int i) {
            for (RotationDegrees rotationDegrees : values()) {
                if (rotationDegrees.degrees == i) {
                    return rotationDegrees;
                }
            }
            throw new IllegalArgumentException("Invalid rotation degrees specified: " + i);
        }

        public int getDegrees() {
            return this.degrees;
        }
    }

    public ExoPlayerEventListener(ExoPlayer exoPlayer, VideoPlayerCallbacks videoPlayerCallbacks) {
        this.exoPlayer = exoPlayer;
        this.events = videoPlayerCallbacks;
    }

    private String findSelectedAudioTrackId(h0 h0Var) {
        b2 b2VarH = h0Var.a().h();
        int i = 0;
        while (b2VarH.hasNext()) {
            h0.a aVar = (h0.a) b2VarH.next();
            if (aVar.d() == 1 && aVar.f()) {
                for (int i2 = 0; i2 < aVar.a; i2++) {
                    if (aVar.h(i2)) {
                        return i + "_" + i2;
                    }
                }
            }
            i++;
        }
        return null;
    }

    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(x5.c cVar) {
        super.onAudioAttributesChanged(cVar);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
        super.onAudioSessionIdChanged(i);
    }

    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(z.b bVar) {
        super.onAvailableCommandsChanged(bVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
        super.onCues(list);
    }

    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(x5.k kVar) {
        super.onDeviceInfoChanged(kVar);
    }

    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        super.onDeviceVolumeChanged(i, z);
    }

    public /* bridge */ /* synthetic */ void onEvents(z zVar, z.c cVar) {
        super.onEvents(zVar, cVar);
    }

    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        super.onIsLoadingChanged(z);
    }

    public void onIsPlayingChanged(boolean z) {
        this.events.onIsPlayingStateUpdate(z);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
        super.onLoadingChanged(z);
    }

    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
        super.onMaxSeekToPreviousPositionChanged(j);
    }

    public /* bridge */ /* synthetic */ void onMediaItemTransition(r rVar, int i) {
        super.onMediaItemTransition(rVar, i);
    }

    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(x5.t tVar) {
        super.onMediaMetadataChanged(tVar);
    }

    public /* bridge */ /* synthetic */ void onMetadata(x5.u uVar) {
        super.onMetadata(uVar);
    }

    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        super.onPlayWhenReadyChanged(z, i);
    }

    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(y yVar) {
        super.onPlaybackParametersChanged(yVar);
    }

    public void onPlaybackStateChanged(int i) {
        PlatformPlaybackState platformPlaybackState = PlatformPlaybackState.UNKNOWN;
        if (i == 1) {
            platformPlaybackState = PlatformPlaybackState.IDLE;
        } else if (i == 2) {
            platformPlaybackState = PlatformPlaybackState.BUFFERING;
        } else if (i == 3) {
            platformPlaybackState = PlatformPlaybackState.READY;
            if (!this.isInitialized) {
                this.isInitialized = true;
                sendInitialized();
            }
        } else if (i == 4) {
            platformPlaybackState = PlatformPlaybackState.ENDED;
        }
        this.events.onPlaybackStateChanged(platformPlaybackState);
    }

    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        super.onPlaybackSuppressionReasonChanged(i);
    }

    public void onPlayerError(x xVar) {
        if (xVar.a == 1002) {
            this.exoPlayer.I();
            this.exoPlayer.f();
            return;
        }
        this.events.onError("VideoError", "Video player had error " + xVar, null);
    }

    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(x xVar) {
        super.onPlayerErrorChanged(xVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        super.onPlayerStateChanged(z, i);
    }

    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(x5.t tVar) {
        super.onPlaylistMetadataChanged(tVar);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
        super.onPositionDiscontinuity(i);
    }

    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
    }

    public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
        super.onRepeatModeChanged(i);
    }

    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
        super.onSeekBackIncrementChanged(j);
    }

    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
        super.onSeekForwardIncrementChanged(j);
    }

    public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        super.onShuffleModeEnabledChanged(z);
    }

    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        super.onSkipSilenceEnabledChanged(z);
    }

    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        super.onSurfaceSizeChanged(i, i2);
    }

    public /* bridge */ /* synthetic */ void onTimelineChanged(d0 d0Var, int i) {
        super.onTimelineChanged(d0Var, i);
    }

    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(g0 g0Var) {
        super.onTrackSelectionParametersChanged(g0Var);
    }

    public void onTracksChanged(h0 h0Var) {
        this.events.onAudioTrackChanged(findSelectedAudioTrackId(h0Var));
    }

    public /* bridge */ /* synthetic */ void onVideoSizeChanged(m0 m0Var) {
        super.onVideoSizeChanged(m0Var);
    }

    public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
        super.onVolumeChanged(f);
    }

    protected abstract void sendInitialized();

    public /* bridge */ /* synthetic */ void onCues(y5.c cVar) {
        super.onCues(cVar);
    }

    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(z.e eVar, z.e eVar2, int i) {
        super.onPositionDiscontinuity(eVar, eVar2, i);
    }
}
