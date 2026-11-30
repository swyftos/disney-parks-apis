package com.disney.wdpro.support.widget.video;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoMediaStreamPlayable.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0010H&J\b\u0010\u0018\u001a\u00020\u0010H&J\b\u0010\u0019\u001a\u00020\u0010H&J\b\u0010\u001a\u001a\u00020\u0010H&J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\tH&J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\tH&J\b\u0010\u001e\u001a\u00020\u000bH&J\b\u0010\u001f\u001a\u00020\u000bH&J\b\u0010 \u001a\u00020\u000bH&J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\rH&J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0010H&J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0010H&J\u0018\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\rH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/widget/video/VideoMediaStreamPlayable;", "", "videoMediaStreamListener", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "getVideoMediaStreamListener", "()Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "setVideoMediaStreamListener", "(Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;)V", "calculateVideoPercentageProgress", "", "cancelPendingProgressUpdates", "", "getCurrentVideoPosition", "", "getVideoDuration", "hasSubtitle", "", "initVideo", "videoUrl", "", "initVideoWithConfig", "config", "Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;", "isVideoEnded", "isVideoInitialized", "isVideoMuted", "isVideoPlaying", "onVideoBackgroundResource", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "onVideoShutterBackgroundColor", "pause", "play", "release", "seek", "time", "toggleSound", "muted", "toggleSubtitleDisplay", "show", "updateProgress", "updateProgressAction", "Ljava/lang/Runnable;", "preferredUpdateDelay", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface VideoMediaStreamPlayable {
    int calculateVideoPercentageProgress();

    void cancelPendingProgressUpdates();

    long getCurrentVideoPosition();

    long getVideoDuration();

    VideoMediaStreamListener getVideoMediaStreamListener();

    boolean hasSubtitle();

    void initVideo(String videoUrl);

    void initVideoWithConfig(DisneyVideoPlayerConfig config);

    boolean isVideoEnded();

    boolean isVideoInitialized();

    boolean isVideoMuted();

    boolean isVideoPlaying();

    void onVideoBackgroundResource(int backgroundColor);

    void onVideoShutterBackgroundColor(int backgroundColor);

    void pause();

    void play();

    void release();

    void seek(long time);

    void setVideoMediaStreamListener(VideoMediaStreamListener videoMediaStreamListener);

    void toggleSound(boolean muted);

    void toggleSubtitleDisplay(boolean show);

    void updateProgress(Runnable updateProgressAction, long preferredUpdateDelay);

    /* JADX INFO: compiled from: VideoMediaStreamPlayable.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static int calculateVideoPercentageProgress(VideoMediaStreamPlayable videoMediaStreamPlayable) {
            return (int) ((videoMediaStreamPlayable.getCurrentVideoPosition() * 100.0d) / videoMediaStreamPlayable.getVideoDuration());
        }
    }
}
