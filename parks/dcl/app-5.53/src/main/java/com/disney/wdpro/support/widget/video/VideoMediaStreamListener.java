package com.disney.wdpro.support.widget.video;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoMediaStreamPlayable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "", "onLoadingChanged", "", "isLoading", "", "onPlaybackError", "onSeekProcessed", "onTimelineChanged", "durationInMs", "", "onVideoStateBuffering", "onVideoStateEnded", "onVideoStateIdle", "onVideoStateReady", "onVideoStateStarted", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface VideoMediaStreamListener {

    /* JADX INFO: compiled from: VideoMediaStreamPlayable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        public static void onTimelineChanged(VideoMediaStreamListener videoMediaStreamListener, long j) {
        }

        public static void onVideoStateStarted(VideoMediaStreamListener videoMediaStreamListener) {
        }
    }

    void onLoadingChanged(boolean isLoading);

    void onPlaybackError();

    void onSeekProcessed();

    void onTimelineChanged(long durationInMs);

    void onVideoStateBuffering();

    void onVideoStateEnded();

    void onVideoStateIdle();

    void onVideoStateReady();

    void onVideoStateStarted();
}
