package com.disney.wdpro.ma.support.assets.view.renderer;

import android.view.View;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.video.MASimpleVideoView;
import com.disney.wdpro.ma.support.assets.view.video.MAVideoView;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\b\u0004*\u0001\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultVideoAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "crossFadeAnimator", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "videoAsset", "Lcom/disney/wdpro/ma/support/assets/view/video/MASimpleVideoView;", "videoView", "Landroid/view/View;", "placeholderView", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "drawAsset", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;Lcom/disney/wdpro/ma/support/assets/view/video/MASimpleVideoView;Landroid/view/View;)V", "clearState", "()V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "Lcom/disney/wdpro/ma/support/assets/view/video/MASimpleVideoView;", "Landroid/view/View;", "com/disney/wdpro/ma/support/assets/view/renderer/MADefaultVideoAssetRenderer$playbackEventsObserver$1", "playbackEventsObserver", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultVideoAssetRenderer$playbackEventsObserver$1;", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADefaultVideoAssetRenderer implements MAVideoAssetRenderer {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MACrossFadeAnimator crossFadeAnimator;

    @Nullable
    private View placeholderView;

    @NotNull
    private final MADefaultVideoAssetRenderer$playbackEventsObserver$1 playbackEventsObserver;

    @Nullable
    private MASimpleVideoView videoView;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.ma.support.assets.view.renderer.MADefaultVideoAssetRenderer$playbackEventsObserver$1] */
    @Inject
    public MADefaultVideoAssetRenderer(@NotNull o oVar, @NotNull MACrossFadeAnimator mACrossFadeAnimator) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mACrossFadeAnimator, "crossFadeAnimator");
        this.crashHelper = oVar;
        this.crossFadeAnimator = mACrossFadeAnimator;
        this.playbackEventsObserver = new MAVideoView.MAVideoPlaybackEventsObserver() { // from class: com.disney.wdpro.ma.support.assets.view.renderer.MADefaultVideoAssetRenderer$playbackEventsObserver$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.disney.wdpro.ma.support.assets.view.video.MAVideoView.MAVideoPlaybackEventsObserver
            public void onPlaybackEvent(MAVideoView.MAPlaybackEvents event) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(event, "event");
                MASimpleVideoView mASimpleVideoView = this.this$0.videoView;
                View view = this.this$0.placeholderView;
                MADefaultVideoAssetRenderer mADefaultVideoAssetRenderer = this.this$0;
                if (mASimpleVideoView == null || view == null) {
                    return;
                }
                if (Intrinsics.areEqual(event, MAVideoView.MAPlaybackEvents.Started.INSTANCE)) {
                    MACrossFadeAnimator.crossFade$default(mADefaultVideoAssetRenderer.crossFadeAnimator, mASimpleVideoView, view, 0L, (Function0) null, 12, (Object) null);
                } else {
                    if (Intrinsics.areEqual(event, MAVideoView.MAPlaybackEvents.Ended.INSTANCE)) {
                        return;
                    }
                    if (!(event instanceof MAVideoView.MAPlaybackEvents.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MACrossFadeAnimator.crossFade$default(mADefaultVideoAssetRenderer.crossFadeAnimator, view, mASimpleVideoView, 0L, (Function0) null, 12, (Object) null);
                    mADefaultVideoAssetRenderer.crashHelper.recordHandledException(((MAVideoView.MAPlaybackEvents.Error) event).getException());
                }
            }
        };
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

    @Override // com.disney.wdpro.ma.support.assets.view.renderer.MAVideoAssetRenderer
    public void drawAsset(@NotNull MAAssetType.MAVideoAsset videoAsset, @NotNull MASimpleVideoView videoView, @NotNull View placeholderView) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
        this.placeholderView = placeholderView;
        this.videoView = videoView;
        videoView.addObserver(this.playbackEventsObserver);
        videoView.play(videoAsset);
    }
}
