package com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.controller.video.VideoAgency;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerCompleteView;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerErrorView;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerPrepareView;
import com.disney.wdpro.media_player_lib.controller.StandardVideoController;
import com.disney.wdpro.media_player_lib.controller.base.IControlComponent;
import com.disney.wdpro.media_player_lib.player.ProgressManager;
import com.disney.wdpro.media_player_lib.player.VideoView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BaseVideoViewHolder extends RecyclerView.ViewHolder implements IViewHolder, VideoAgency {
    private final ProgressManager mProgressManager;
    private VideoView<?> mVideoView;
    private String uuid;
    private String videoUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseVideoViewHolder(View itemView, ProgressManager mProgressManager) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mProgressManager, "mProgressManager");
        this.mProgressManager = mProgressManager;
        this.mVideoView = (VideoView) itemView;
        this.videoUrl = "";
        this.uuid = "";
    }

    public void bindView(Context context, BannerDataBean data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.videoUrl = data.getValidUrl();
        this.uuid = data.getUrl();
        this.mVideoView.release();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.video.VideoAgency
    public ProgressManager getProgressManager() {
        return this.mProgressManager;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.video.VideoAgency
    public VideoView getVideo() {
        return this.mVideoView;
    }

    protected final void initController(Context context, BannerDataBean data, StandardVideoController mController, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(mController, "mController");
        AttributeSet attributeSet = null;
        int i = 0;
        BannerPrepareView bannerPrepareView = new BannerPrepareView(context, attributeSet, i, f, 6, null);
        IControlComponent bannerCompleteView = new BannerCompleteView(context, null, 0, data, f, 6, null);
        IControlComponent bannerErrorView = new BannerErrorView(context, attributeSet, i, data, f, 6, null);
        bannerPrepareView.setCover(data.getCoverUri());
        mController.addControlComponent(bannerPrepareView, bannerCompleteView, bannerErrorView);
    }

    protected final VideoView initVideoView(StandardVideoController mController) {
        Intrinsics.checkNotNullParameter(mController, "mController");
        VideoView<?> videoView = this.mVideoView;
        videoView.setUrl(this.videoUrl);
        videoView.setUuid(this.uuid);
        videoView.setVideoController(mController);
        videoView.setProgressManager(this.mProgressManager);
        videoView.setMute(false);
        return videoView;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder
    public void onViewRecycled() {
        this.mVideoView.release();
    }
}
