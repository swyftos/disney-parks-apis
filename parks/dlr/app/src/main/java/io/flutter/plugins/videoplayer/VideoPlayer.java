package io.flutter.plugins.videoplayer;

import androidx.media3.exoplayer.ExoPlayer;
import e6.f0;
import e6.h0;
import e6.r;
import e6.y;
import io.flutter.view.TextureRegistry;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class VideoPlayer implements VideoPlayerInstanceApi {
    private DisposeHandler disposeHandler;
    protected ExoPlayer exoPlayer;
    protected final TextureRegistry.SurfaceProducer surfaceProducer;
    protected e7.n trackSelector;
    protected final VideoPlayerCallbacks videoPlayerEvents;

    public interface DisposeHandler {
        void onDispose();
    }

    public interface ExoPlayerProvider {
        ExoPlayer get();
    }

    public VideoPlayer(VideoPlayerCallbacks videoPlayerCallbacks, r rVar, VideoPlayerOptions videoPlayerOptions, TextureRegistry.SurfaceProducer surfaceProducer, ExoPlayerProvider exoPlayerProvider) {
        this.videoPlayerEvents = videoPlayerCallbacks;
        this.surfaceProducer = surfaceProducer;
        ExoPlayer exoPlayer = exoPlayerProvider.get();
        this.exoPlayer = exoPlayer;
        if (exoPlayer.getTrackSelector() instanceof e7.n) {
            this.trackSelector = this.exoPlayer.getTrackSelector();
        }
        this.exoPlayer.c(rVar);
        this.exoPlayer.prepare();
        ExoPlayer exoPlayer2 = this.exoPlayer;
        exoPlayer2.i(createExoPlayerEventListener(exoPlayer2, surfaceProducer));
        setAudioAttributes(this.exoPlayer, videoPlayerOptions.mixWithOthers);
    }

    private static void setAudioAttributes(ExoPlayer exoPlayer, boolean z) {
        exoPlayer.e(new e6.c.d().b(3).a(), !z);
    }

    protected abstract ExoPlayerEventListener createExoPlayerEventListener(ExoPlayer exoPlayer, TextureRegistry.SurfaceProducer surfaceProducer);

    public void dispose() {
        DisposeHandler disposeHandler = this.disposeHandler;
        if (disposeHandler != null) {
            disposeHandler.onDispose();
        }
        this.exoPlayer.release();
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public NativeAudioTrackData getAudioTracks() {
        ArrayList arrayList = new ArrayList();
        h0 h0VarD = this.exoPlayer.d();
        int i = 0;
        while (i < h0VarD.a().size()) {
            h0.a aVar = (h0.a) h0VarD.a().get(i);
            if (aVar.c() == 1) {
                int i2 = 0;
                while (i2 < aVar.a) {
                    androidx.media3.common.a aVarB = aVar.b(i2);
                    boolean zG = aVar.g(i2);
                    long j = i;
                    long j2 = i2;
                    String str = aVarB.b;
                    String str2 = aVarB.d;
                    int i3 = aVarB.j;
                    int i4 = i;
                    Long lValueOf = i3 != -1 ? Long.valueOf(i3) : null;
                    int i5 = aVarB.H;
                    h0.a aVar2 = aVar;
                    Long lValueOf2 = i5 != -1 ? Long.valueOf(i5) : null;
                    int i6 = aVarB.G;
                    Long lValueOf3 = i6 != -1 ? Long.valueOf(i6) : null;
                    String str3 = aVarB.k;
                    arrayList.add(new ExoPlayerAudioTrackData(j, j2, str, str2, zG, lValueOf, lValueOf2, lValueOf3, str3 != null ? str3 : null));
                    i2++;
                    i = i4;
                    aVar = aVar2;
                }
            }
            i++;
        }
        return new NativeAudioTrackData(arrayList);
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public long getBufferedPosition() {
        return this.exoPlayer.getBufferedPosition();
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public long getCurrentPosition() {
        return this.exoPlayer.getCurrentPosition();
    }

    public ExoPlayer getExoPlayer() {
        return this.exoPlayer;
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void pause() {
        this.exoPlayer.pause();
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void play() {
        this.exoPlayer.play();
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void seekTo(long j) {
        this.exoPlayer.seekTo(j);
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void selectAudioTrack(long j, long j2) {
        int i;
        if (this.trackSelector == null) {
            throw new IllegalStateException("Cannot select audio track: track selector is null");
        }
        h0 h0VarD = this.exoPlayer.d();
        if (j < 0 || j >= h0VarD.a().size()) {
            throw new IllegalArgumentException("Cannot select audio track: groupIndex " + j + " is out of bounds (available groups: " + h0VarD.a().size() + ")");
        }
        h0.a aVar = (h0.a) h0VarD.a().get((int) j);
        if (aVar.c() != 1) {
            throw new IllegalArgumentException("Cannot select audio track: group at index " + j + " is not an audio track (type: " + aVar.c() + ")");
        }
        if (j2 >= 0 && (i = (int) j2) < aVar.a) {
            f0 f0Var = new f0(aVar.a(), i);
            e7.n nVar = this.trackSelector;
            nVar.m(nVar.I().u0(f0Var).m0());
        } else {
            throw new IllegalArgumentException("Cannot select audio track: trackIndex " + j2 + " is out of bounds (available tracks in group: " + aVar.a + ")");
        }
    }

    public void setDisposeHandler(DisposeHandler disposeHandler) {
        this.disposeHandler = disposeHandler;
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void setLooping(boolean z) {
        this.exoPlayer.setRepeatMode(z ? 2 : 0);
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void setPlaybackSpeed(double d) {
        this.exoPlayer.b(new y((float) d));
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void setVolume(double d) {
        this.exoPlayer.setVolume((float) Math.max(0.0d, Math.min(1.0d, d)));
    }
}
