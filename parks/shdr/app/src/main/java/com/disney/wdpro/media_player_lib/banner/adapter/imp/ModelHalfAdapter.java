package com.disney.wdpro.media_player_lib.banner.adapter.imp;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.CarouselImageViewHolder;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.GravityImageViewHolder;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.ImageViewHolder;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp.video.VideoViewHolder;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerVideoProgressManager;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ModelHalfAdapter extends BaseBannerDataBeanAdapter {
    private Float aspectRatio;
    private BannerViewModel bannerViewModel;
    private BannerUtils.BannerViewType bannerViewType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelHalfAdapter(List data, BannerVideoProgressManager processManager) {
        super(data, processManager);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(processManager, "processManager");
        this.bannerViewType = BannerUtils.BannerViewType.FINDER_DETAIL;
    }

    public /* synthetic */ ModelHalfAdapter(List list, BannerVideoProgressManager bannerVideoProgressManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? new BannerVideoProgressManager() : bannerVideoProgressManager);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModelHalfAdapter(List data, BannerVideoProgressManager processManager, BannerViewModel bannerViewModel) {
        this(data, processManager);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(processManager, "processManager");
        this.bannerViewModel = bannerViewModel;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModelHalfAdapter(List data, BannerVideoProgressManager processManager, BannerViewModel bannerViewModel, BannerUtils.BannerViewType bannerViewType) {
        this(data, processManager, bannerViewModel);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(processManager, "processManager");
        Intrinsics.checkNotNullParameter(bannerViewType, "bannerViewType");
        this.bannerViewModel = bannerViewModel;
        this.bannerViewType = bannerViewType;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModelHalfAdapter(List data, BannerVideoProgressManager processManager, BannerViewModel bannerViewModel, BannerUtils.BannerViewType bannerViewType, float f) {
        this(data, processManager, bannerViewModel, bannerViewType);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(processManager, "processManager");
        Intrinsics.checkNotNullParameter(bannerViewType, "bannerViewType");
        this.bannerViewModel = bannerViewModel;
        this.bannerViewType = bannerViewType;
        this.aspectRatio = Float.valueOf(f);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.IAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == BannerMediaType.IMAGE.getCode()) {
            return new ImageViewHolder(BannerUtils.getView(parent, R$layout.banner_image));
        }
        if (i == BannerMediaType.VIDEO.getCode()) {
            return new VideoViewHolder(BannerUtils.getView(parent, R$layout.banner_video), getProcessManager$shdr_media_player_lib_release(), this.bannerViewModel, this.aspectRatio, this.bannerViewType);
        }
        if (i == BannerMediaType.GRAVITY_IMAGE.getCode()) {
            return new GravityImageViewHolder(BannerUtils.getView(parent, R$layout.banner_gravity_image));
        }
        return i == BannerMediaType.CAROUSEL_IMAGE.getCode() ? new CarouselImageViewHolder(BannerUtils.getView(parent, R$layout.carousel_image_banner)) : new ImageViewHolder(BannerUtils.getView(parent, R$layout.banner_image));
    }
}
