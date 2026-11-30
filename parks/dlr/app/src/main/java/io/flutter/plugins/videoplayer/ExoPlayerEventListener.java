package io.flutter.plugins.videoplayer;

import androidx.media3.exoplayer.ExoPlayer;
import com.google.common.collect.d3;
import com.snap.camerakit.internal.n36;
import e6.d0;
import e6.g0;
import e6.h0;
import e6.m0;
import e6.r;
import e6.x;
import e6.y;
import e6.z;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ExoPlayerEventListener implements z.d {
    protected final VideoPlayerCallbacks events;
    protected final ExoPlayer exoPlayer;
    private boolean isInitialized = false;

    protected enum RotationDegrees {
        ROTATE_0(0),
        ROTATE_90(90),
        ROTATE_180(n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER),
        ROTATE_270(n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER);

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
        d3 d3VarJ = h0Var.a().j();
        int i = 0;
        while (d3VarJ.hasNext()) {
            h0.a aVar = (h0.a) d3VarJ.next();
            if (aVar.c() == 1 && aVar.e()) {
                for (int i2 = 0; i2 < aVar.a; i2++) {
                    if (aVar.g(i2)) {
                        return i + "_" + i2;
                    }
                }
            }
            i++;
        }
        return null;
    }

    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(e6.c cVar) {
        super.onAudioAttributesChanged(cVar);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
        super.onAudioSessionIdChanged(i);
    }

    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(z.b bVar) {
        super.onAvailableCommandsChanged(bVar);
    }

    public /* bridge */ /* synthetic */ void onCues(g6.c cVar) {
        super.onCues(cVar);
    }

    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(e6.k kVar) {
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

    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(e6.t tVar) {
        super.onMediaMetadataChanged(tVar);
    }

    public /* bridge */ /* synthetic */ void onMetadata(e6.u uVar) {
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
            this.exoPlayer.seekToDefaultPosition();
            this.exoPlayer.prepare();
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

    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(e6.t tVar) {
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

    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
        super.onCues(list);
    }

    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(z.e eVar, z.e eVar2, int i) {
        super.onPositionDiscontinuity(eVar, eVar2, i);
    }
}
