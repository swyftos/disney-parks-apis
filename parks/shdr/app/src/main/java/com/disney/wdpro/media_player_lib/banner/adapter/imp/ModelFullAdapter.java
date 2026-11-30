package com.disney.wdpro.media_player_lib.banner.adapter.imp;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.ImageViewHolderForFull;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.ImageViewHolderForZoom;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.video.VideoViewHolderForFull;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.disney.wdpro.media_player_lib.controller.StandardVideoController;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ModelFullAdapter extends BaseBannerDataBeanAdapter {
    private final StandardVideoController.OnBackPressedListener onBackPressedListener;
    private final BannerViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelFullAdapter(List data, BannerViewModel viewModel, StandardVideoController.OnBackPressedListener onBackPressedListener) {
        super(data, viewModel.getProcessManager());
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBackPressedListener, "onBackPressedListener");
        this.viewModel = viewModel;
        this.onBackPressedListener = onBackPressedListener;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.IAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == BannerMediaType.IMAGE.getCode()) {
            return new ImageViewHolderForZoom(BannerUtils.getView(parent, R$layout.banner_image_zoom));
        }
        return i == BannerMediaType.VIDEO.getCode() ? new VideoViewHolderForFull(BannerUtils.getView(parent, R$layout.banner_video), this.viewModel, this.onBackPressedListener) : new ImageViewHolderForFull(BannerUtils.getView(parent, R$layout.banner_image));
    }
}
