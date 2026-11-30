package com.disney.wdpro.support.widget.video;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoMediaStreamPlayable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H&¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\u0013H&¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0013H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H&¢\u0006\u0004\b \u0010\u0010J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0007H&¢\u0006\u0004\b&\u0010\u000eJ\u000f\u0010'\u001a\u00020\u0007H&¢\u0006\u0004\b'\u0010\u000eR\u001e\u0010-\u001a\u0004\u0018\u00010(8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/support/widget/video/VideoMediaStreamPlayable;", "", "Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "initVideoWithConfig", "(Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;)V", "", "muted", "toggleSound", "(Z)V", "show", "toggleSubtitleDisplay", "isVideoMuted", "()Z", "release", "()V", "play", "pause", "", "time", "seek", "(J)V", "getCurrentVideoPosition", "()J", "hasSubtitle", "getVideoDuration", "Ljava/lang/Runnable;", "updateProgressAction", "preferredUpdateDelay", "updateProgress", "(Ljava/lang/Runnable;J)V", "cancelPendingProgressUpdates", "", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "onVideoShutterBackgroundColor", "(I)V", "onVideoBackgroundResource", "isVideoPlaying", "isVideoEnded", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "getVideoMediaStreamListener", "()Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "setVideoMediaStreamListener", "(Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;)V", "videoMediaStreamListener", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface VideoMediaStreamPlayable {
    void cancelPendingProgressUpdates();

    long getCurrentVideoPosition();

    long getVideoDuration();

    boolean hasSubtitle();

    void initVideoWithConfig(DisneyVideoPlayerConfig config);

    boolean isVideoEnded();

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
}
