package com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.video;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.disney.wdpro.media_player_lib.controller.StandardVideoController;
import com.disney.wdpro.media_player_lib.player.ProgressManager;
import com.disney.wdpro.media_player_lib.player.VideoView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class VideoViewHolder extends BaseVideoViewHolder {
    private float aspectRatio;
    private BannerViewModel bannerViewModel;
    private BannerUtils.BannerViewType bannerViewType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoViewHolder(View itemView, ProgressManager mProgressManager, BannerViewModel bannerViewModel) {
        super(itemView, mProgressManager);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mProgressManager, "mProgressManager");
        this.bannerViewModel = bannerViewModel;
        this.aspectRatio = 0.68f;
        this.bannerViewType = BannerUtils.BannerViewType.FINDER_DETAIL;
    }

    public /* synthetic */ VideoViewHolder(View view, ProgressManager progressManager, BannerViewModel bannerViewModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, progressManager, (i & 4) != 0 ? null : bannerViewModel);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoViewHolder(View itemView, ProgressManager mProgressManager, BannerViewModel bannerViewModel, Float f, BannerUtils.BannerViewType bannerViewType) {
        this(itemView, mProgressManager, (BannerViewModel) null, 4, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mProgressManager, "mProgressManager");
        Intrinsics.checkNotNullParameter(bannerViewType, "bannerViewType");
        if (f != null && f.floatValue() > 0.0f) {
            this.aspectRatio = f.floatValue();
        }
        this.bannerViewModel = bannerViewModel;
        this.bannerViewType = bannerViewType;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder
    public void bindView(final Context context, final BannerDataBean data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        super.bindView(context, data);
        final BannerViewModel bannerViewModel = this.bannerViewModel;
        StandardVideoController standardVideoController = new StandardVideoController(context, data, bannerViewModel) { // from class: com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.video.VideoViewHolder$bindView$mController$1
            @Override // com.disney.wdpro.media_player_lib.controller.base.GestureVideoController, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // com.disney.wdpro.media_player_lib.controller.base.GestureVideoController, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.itemView.callOnClick();
                return super.onSingleTapConfirmed(e);
            }
        };
        if (this.bannerViewType == BannerUtils.BannerViewType.FINDER_DETAIL) {
            initController(context, data, standardVideoController, this.aspectRatio);
        }
        VideoView videoViewInitVideoView = initVideoView(standardVideoController);
        videoViewInitVideoView.setMute(true);
        videoViewInitVideoView.setScreenScaleType(5);
        if (this.bannerViewType == BannerUtils.BannerViewType.HOME_PAGE) {
            videoViewInitVideoView.setPlayerBackgroundColor(-1);
        }
    }
}
