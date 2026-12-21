package com.disney.wdpro.ma.support.assets.view.support;

import com.disney.wdpro.support.widget.video.VideoMediaStreamListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoMediaStreamListenerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/support/VideoMediaStreamListenerAdapter;", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "()V", "onLoadingChanged", "", "isLoading", "", "onPlaybackError", "onSeekProcessed", "onVideoStateBuffering", "onVideoStateEnded", "onVideoStateIdle", "onVideoStateReady", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class VideoMediaStreamListenerAdapter implements VideoMediaStreamListener {
    public void onLoadingChanged(boolean isLoading) {
    }

    public void onPlaybackError() {
    }

    public void onSeekProcessed() {
    }

    public void onVideoStateBuffering() {
    }

    public void onVideoStateEnded() {
    }

    public void onVideoStateIdle() {
    }

    public void onVideoStateReady() {
    }

    public void onTimelineChanged(long j) {
        VideoMediaStreamListener.DefaultImpls.onTimelineChanged(this, j);
    }

    public void onVideoStateStarted() {
        VideoMediaStreamListener.DefaultImpls.onVideoStateStarted(this);
    }
}
