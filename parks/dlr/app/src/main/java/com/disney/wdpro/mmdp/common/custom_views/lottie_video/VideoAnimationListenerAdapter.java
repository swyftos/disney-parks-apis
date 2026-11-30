package com.disney.wdpro.mmdp.common.custom_views.lottie_video;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.widget.video.l;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/common/custom_views/lottie_video/VideoAnimationListenerAdapter;", "Lcom/disney/wdpro/support/widget/video/l;", "<init>", "()V", "", "isLoading", "", "onLoadingChanged", "(Z)V", "onPlaybackError", "onSeekProcessed", "onVideoStateBuffering", "onVideoStateEnded", "onVideoStateIdle", "onVideoStateReady", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class VideoAnimationListenerAdapter implements l {
    public void onLoadingChanged(boolean isLoading) {
    }

    public void onPlaybackError() {
    }

    public void onSeekProcessed() {
    }

    public /* bridge */ /* synthetic */ void onTimelineChanged(long j) {
        super.onTimelineChanged(j);
    }

    public void onVideoStateBuffering() {
    }

    public void onVideoStateEnded() {
    }

    public void onVideoStateIdle() {
    }

    public void onVideoStateReady() {
    }

    public /* bridge */ /* synthetic */ void onVideoStateStarted() {
        super.onVideoStateStarted();
    }
}
