package com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.video;

import android.content.Context;
import android.view.View;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerControlBarView;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.controlComponent.BannerPrepareView;
import com.disney.wdpro.media_player_lib.controller.StandardVideoController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class VideoViewHolderForFull extends BaseVideoViewHolder {
    private final StandardVideoController.OnBackPressedListener onBackPressedListener;
    private final BannerViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoViewHolderForFull(View itemView, BannerViewModel viewModel, StandardVideoController.OnBackPressedListener onBackPressedListener) {
        super(itemView, viewModel.getProcessManager());
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBackPressedListener, "onBackPressedListener");
        this.viewModel = viewModel;
        this.onBackPressedListener = onBackPressedListener;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder
    public void bindView(Context context, BannerDataBean data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        super.bindView(context, data);
        BannerControlBarView bannerControlBarView = new BannerControlBarView(context, null, 0, data, 6, null);
        bannerControlBarView.setBannerViewModel(this.viewModel);
        StandardVideoController standardVideoController = new StandardVideoController(context);
        initController(context, data, standardVideoController, 0.5625f);
        BannerPrepareView bannerPrepareView = (BannerPrepareView) standardVideoController.getController(BannerPrepareView.class);
        if (bannerPrepareView != null) {
            bannerPrepareView.setCover(null);
        }
        standardVideoController.addControlComponent(bannerControlBarView);
        initVideoView(standardVideoController);
        standardVideoController.setOnBackPressedListener(this.onBackPressedListener);
    }
}
