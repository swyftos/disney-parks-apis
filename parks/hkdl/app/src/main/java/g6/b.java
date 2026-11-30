package g6;

import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface b {

    public static final class a {
        public final long a;
        public final x5.d0 b;
        public final int c;
        public final z6.d0.b d;
        public final long e;
        public final x5.d0 f;
        public final int g;
        public final z6.d0.b h;
        public final long i;
        public final long j;

        public a(long j, x5.d0 d0Var, int i, z6.d0.b bVar, long j2, x5.d0 d0Var2, int i2, z6.d0.b bVar2, long j3, long j4) {
            this.a = j;
            this.b = d0Var;
            this.c = i;
            this.d = bVar;
            this.e = j2;
            this.f = d0Var2;
            this.g = i2;
            this.h = bVar2;
            this.i = j3;
            this.j = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a == aVar.a && this.c == aVar.c && this.e == aVar.e && this.g == aVar.g && this.i == aVar.i && this.j == aVar.j && Objects.equals(this.b, aVar.b) && Objects.equals(this.d, aVar.d) && Objects.equals(this.f, aVar.f) && Objects.equals(this.h, aVar.h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
        }
    }

    /* JADX INFO: renamed from: g6.b$b, reason: collision with other inner class name */
    public static final class C0176b {
        private final x5.n a;
        private final SparseArray<a> b;

        public C0176b(x5.n nVar, SparseArray<a> sparseArray) {
            this.a = nVar;
            SparseArray<a> sparseArray2 = new SparseArray<>(nVar.d());
            for (int i = 0; i < nVar.d(); i++) {
                int iC = nVar.c(i);
                sparseArray2.append(iC, (a) com.google.common.base.p.s(sparseArray.get(iC)));
            }
            this.b = sparseArray2;
        }

        public boolean a(int i) {
            return this.a.a(i);
        }

        public int b(int i) {
            return this.a.c(i);
        }

        public a c(int i) {
            return (a) com.google.common.base.p.s(this.b.get(i));
        }

        public int d() {
            return this.a.d();
        }
    }

    default void onAudioAttributesChanged(a aVar, x5.c cVar) {
    }

    default void onAudioCodecError(a aVar, Exception exc) {
    }

    default void onAudioDecoderInitialized(a aVar, String str, long j, long j2) {
    }

    default void onAudioDecoderReleased(a aVar, String str) {
    }

    default void onAudioDisabled(a aVar, f6.c cVar) {
    }

    default void onAudioEnabled(a aVar, f6.c cVar) {
    }

    default void onAudioInputFormatChanged(a aVar, androidx.media3.common.a aVar2, f6.d dVar) {
    }

    default void onAudioPositionAdvancing(a aVar, long j) {
    }

    default void onAudioSessionIdChanged(a aVar, int i) {
    }

    default void onAudioSinkError(a aVar, Exception exc) {
    }

    default void onAudioTrackInitialized(a aVar, h6.v.a aVar2) {
    }

    default void onAudioTrackReleased(a aVar, h6.v.a aVar2) {
    }

    default void onAudioUnderrun(a aVar, int i, long j, long j2) {
    }

    default void onAvailableCommandsChanged(a aVar, x5.z.b bVar) {
    }

    default void onBandwidthEstimate(a aVar, int i, long j, long j2) {
    }

    @Deprecated
    default void onCues(a aVar, List<y5.a> list) {
    }

    default void onDeviceInfoChanged(a aVar, x5.k kVar) {
    }

    default void onDeviceVolumeChanged(a aVar, int i, boolean z) {
    }

    default void onDownstreamFormatChanged(a aVar, z6.b0 b0Var) {
    }

    @Deprecated
    default void onDrmKeysLoaded(a aVar) {
    }

    default void onDrmKeysRemoved(a aVar) {
    }

    default void onDrmKeysRestored(a aVar) {
    }

    @Deprecated
    default void onDrmSessionAcquired(a aVar) {
    }

    default void onDrmSessionManagerError(a aVar, Exception exc) {
    }

    default void onDrmSessionReleased(a aVar) {
    }

    default void onDroppedSeeksWhileScrubbing(a aVar, int i) {
    }

    default void onDroppedVideoFrames(a aVar, int i, long j) {
    }

    default void onEvents(x5.z zVar, C0176b c0176b) {
    }

    default void onIsLoadingChanged(a aVar, boolean z) {
    }

    default void onIsPlayingChanged(a aVar, boolean z) {
    }

    default void onLoadCanceled(a aVar, z6.y yVar, z6.b0 b0Var) {
    }

    default void onLoadCompleted(a aVar, z6.y yVar, z6.b0 b0Var) {
    }

    default void onLoadError(a aVar, z6.y yVar, z6.b0 b0Var, IOException iOException, boolean z) {
    }

    @Deprecated
    default void onLoadStarted(a aVar, z6.y yVar, z6.b0 b0Var) {
    }

    @Deprecated
    default void onLoadingChanged(a aVar, boolean z) {
    }

    default void onMaxSeekToPreviousPositionChanged(a aVar, long j) {
    }

    default void onMediaItemTransition(a aVar, x5.r rVar, int i) {
    }

    default void onMediaMetadataChanged(a aVar, x5.t tVar) {
    }

    default void onMetadata(a aVar, x5.u uVar) {
    }

    default void onPlayWhenReadyChanged(a aVar, boolean z, int i) {
    }

    default void onPlaybackParametersChanged(a aVar, x5.y yVar) {
    }

    default void onPlaybackStateChanged(a aVar, int i) {
    }

    default void onPlaybackSuppressionReasonChanged(a aVar, int i) {
    }

    default void onPlayerError(a aVar, x5.x xVar) {
    }

    default void onPlayerErrorChanged(a aVar, x5.x xVar) {
    }

    default void onPlayerReleased(a aVar) {
    }

    @Deprecated
    default void onPlayerStateChanged(a aVar, boolean z, int i) {
    }

    default void onPlaylistMetadataChanged(a aVar, x5.t tVar) {
    }

    @Deprecated
    default void onPositionDiscontinuity(a aVar, int i) {
    }

    default void onRenderedFirstFrame(a aVar, Object obj, long j) {
    }

    default void onRendererReadyChanged(a aVar, int i, int i2, boolean z) {
    }

    default void onRepeatModeChanged(a aVar, int i) {
    }

    default void onSeekBackIncrementChanged(a aVar, long j) {
    }

    default void onSeekForwardIncrementChanged(a aVar, long j) {
    }

    @Deprecated
    default void onSeekStarted(a aVar) {
    }

    default void onShuffleModeChanged(a aVar, boolean z) {
    }

    default void onSkipSilenceEnabledChanged(a aVar, boolean z) {
    }

    default void onSurfaceSizeChanged(a aVar, int i, int i2) {
    }

    default void onTimelineChanged(a aVar, int i) {
    }

    default void onTrackSelectionParametersChanged(a aVar, x5.g0 g0Var) {
    }

    default void onTracksChanged(a aVar, x5.h0 h0Var) {
    }

    default void onUpstreamDiscarded(a aVar, z6.b0 b0Var) {
    }

    default void onVideoCodecError(a aVar, Exception exc) {
    }

    default void onVideoDecoderInitialized(a aVar, String str, long j, long j2) {
    }

    default void onVideoDecoderReleased(a aVar, String str) {
    }

    default void onVideoDisabled(a aVar, f6.c cVar) {
    }

    default void onVideoEnabled(a aVar, f6.c cVar) {
    }

    default void onVideoFrameProcessingOffset(a aVar, long j, int i) {
    }

    default void onVideoInputFormatChanged(a aVar, androidx.media3.common.a aVar2, f6.d dVar) {
    }

    default void onVideoSizeChanged(a aVar, x5.m0 m0Var) {
    }

    default void onVolumeChanged(a aVar, float f) {
    }

    @Deprecated
    default void onAudioDecoderInitialized(a aVar, String str, long j) {
    }

    default void onCues(a aVar, y5.c cVar) {
    }

    default void onDrmKeysLoaded(a aVar, l6.h0 h0Var) {
    }

    default void onDrmSessionAcquired(a aVar, int i) {
    }

    default void onLoadStarted(a aVar, z6.y yVar, z6.b0 b0Var, int i) {
    }

    default void onPositionDiscontinuity(a aVar, x5.z.e eVar, x5.z.e eVar2, int i) {
    }

    @Deprecated
    default void onVideoDecoderInitialized(a aVar, String str, long j) {
    }

    @Deprecated
    default void onVideoSizeChanged(a aVar, int i, int i2, int i3, float f) {
    }
}
