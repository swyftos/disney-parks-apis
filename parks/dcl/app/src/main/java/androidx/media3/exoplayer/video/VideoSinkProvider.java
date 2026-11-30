package androidx.media3.exoplayer.video;

/* JADX INFO: loaded from: classes.dex */
public interface VideoSinkProvider {
    VideoSink getSink();

    VideoFrameReleaseControl getVideoFrameReleaseControl();
}
