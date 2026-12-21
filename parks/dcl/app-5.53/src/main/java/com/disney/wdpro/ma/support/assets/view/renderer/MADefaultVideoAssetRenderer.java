package com.disney.wdpro.ma.support.assets.view.renderer;

import android.view.View;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.video.MASimpleVideoView;
import com.disney.wdpro.ma.support.assets.view.video.MAVideoView$MAPlaybackEvents;
import com.disney.wdpro.ma.support.assets.view.video.MAVideoView$MAVideoPlaybackEventsObserver;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAVideoAssetRenderer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\n\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultVideoAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "crossFadeAnimator", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "(Lcom/disney/wdpro/analytics/CrashHelper;Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;)V", "placeholderView", "Landroid/view/View;", "playbackEventsObserver", "com/disney/wdpro/ma/support/assets/view/renderer/MADefaultVideoAssetRenderer$playbackEventsObserver$1", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultVideoAssetRenderer$playbackEventsObserver$1;", "videoView", "Lcom/disney/wdpro/ma/support/assets/view/video/MASimpleVideoView;", "clearState", "", "drawAsset", "videoAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MADefaultVideoAssetRenderer implements MAVideoAssetRenderer {
    private final CrashHelper crashHelper;
    private final MACrossFadeAnimator crossFadeAnimator;
    private View placeholderView;
    private final MADefaultVideoAssetRenderer$playbackEventsObserver$1 playbackEventsObserver;
    private MASimpleVideoView videoView;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.ma.support.assets.view.renderer.MADefaultVideoAssetRenderer$playbackEventsObserver$1] */
    @Inject
    public MADefaultVideoAssetRenderer(CrashHelper crashHelper, MACrossFadeAnimator crossFadeAnimator) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(crossFadeAnimator, "crossFadeAnimator");
        this.crashHelper = crashHelper;
        this.crossFadeAnimator = crossFadeAnimator;
        this.playbackEventsObserver = new MAVideoView$MAVideoPlaybackEventsObserver() { // from class: com.disney.wdpro.ma.support.assets.view.renderer.MADefaultVideoAssetRenderer$playbackEventsObserver$1
            @Override // com.disney.wdpro.ma.support.assets.view.video.MAVideoView$MAVideoPlaybackEventsObserver
            public void onPlaybackEvent(MAVideoView$MAPlaybackEvents event) {
                Intrinsics.checkNotNullParameter(event, "event");
                MASimpleVideoView mASimpleVideoView = this.this$0.videoView;
                View view = this.this$0.placeholderView;
                MADefaultVideoAssetRenderer mADefaultVideoAssetRenderer = this.this$0;
                if (mASimpleVideoView == null || view == null) {
                    return;
                }
                if (Intrinsics.areEqual(event, MAVideoView$MAPlaybackEvents.Started.INSTANCE)) {
                    MACrossFadeAnimator.crossFade$default(mADefaultVideoAssetRenderer.crossFadeAnimator, mASimpleVideoView, view, 0L, null, 12, null);
                } else {
                    if (Intrinsics.areEqual(event, MAVideoView$MAPlaybackEvents.Ended.INSTANCE) || !(event instanceof MAVideoView$MAPlaybackEvents.Error)) {
                        return;
                    }
                    MACrossFadeAnimator.crossFade$default(mADefaultVideoAssetRenderer.crossFadeAnimator, view, mASimpleVideoView, 0L, null, 12, null);
                    mADefaultVideoAssetRenderer.crashHelper.recordHandledException(((MAVideoView$MAPlaybackEvents.Error) event).getException());
                }
            }
        };
    }

    @Override // com.disney.wdpro.ma.support.assets.view.renderer.MAVideoAssetRenderer
    public void drawAsset(MAAssetType.MAVideoAsset videoAsset, MASimpleVideoView videoView, View placeholderView) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
        this.placeholderView = placeholderView;
        this.videoView = videoView;
        videoView.addObserver(this.playbackEventsObserver);
        videoView.play(videoAsset);
    }

    @Override // com.disney.wdpro.ma.support.assets.view.renderer.MAVideoAssetRenderer
    public void clearState() {
        MASimpleVideoView mASimpleVideoView = this.videoView;
        if (mASimpleVideoView != null) {
            mASimpleVideoView.stop();
        }
        MASimpleVideoView mASimpleVideoView2 = this.videoView;
        if (mASimpleVideoView2 != null) {
            mASimpleVideoView2.removeObserver(this.playbackEventsObserver);
        }
        this.videoView = null;
    }
}
