package com.disney.wdpro.media_player_lib.banner.adapter.imp;

import com.disney.wdpro.media_player_lib.banner.adapter.BaseBannerAdapter;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager;
import com.disney.wdpro.media_player_lib.player.ProgressManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BaseBannerDataBeanAdapter extends BaseBannerAdapter {
    private int increaseCount;
    private final ProgressManager processManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBannerDataBeanAdapter(List data, ProgressManager processManager) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(processManager, "processManager");
        this.processManager = processManager;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.BaseAdapter
    public int getIncreaseCount() {
        return this.increaseCount;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.BaseAdapter
    public BannerDataBean getItem(int i) {
        BannerPreloadManager preloadManager;
        BannerDataBean bannerDataBean = (BannerDataBean) super.getItem(i);
        if (bannerDataBean.getViewType() == BannerMediaType.VIDEO && (preloadManager = getPreloadManager()) != null) {
            preloadManager.addPreloadTaskNotStart(bannerDataBean.getUrl(), i);
            bannerDataBean.setPreloadVideoUrl(preloadManager.getPlayUrlWithCache(bannerDataBean.getUrl()));
        }
        return bannerDataBean;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return getItem(i).getId();
    }

    public final ProgressManager getProcessManager$shdr_media_player_lib_release() {
        return this.processManager;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.BaseAdapter
    public void setIncreaseCount(int i) {
        if (!hasObservers()) {
            setHasStableIds(getIncreaseCount() <= 0);
        }
        this.increaseCount = i;
    }
}
