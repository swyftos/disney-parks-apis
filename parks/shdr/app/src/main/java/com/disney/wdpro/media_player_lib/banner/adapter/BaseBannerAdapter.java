package com.disney.wdpro.media_player_lib.banner.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.banner.bean.TypeData;
import com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BaseBannerAdapter extends BaseAdapter {
    private BannerClickListener bannerClickListener;
    private BannerPreloadManager preloadManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBannerAdapter(List data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1$lambda$0(BannerClickListener bannerClickListener, View view, TypeData typeData, int i, View view2) {
        NBSActionInstrumentation.onClickEventEnter(view);
        bannerClickListener.onClick(view, typeData, i);
        SensorsDataAutoTrackHelper.trackViewOnClick(view2);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final BannerPreloadManager getPreloadManager() {
        return this.preloadManager;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        NBSActionInstrumentation.setRowTagForList(holder, i);
        Intrinsics.checkNotNullParameter(holder, "holder");
        final TypeData item = getItem(i);
        onBindView(holder, item, i, getRealTotalCount());
        final View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        final BannerClickListener bannerClickListener = this.bannerClickListener;
        if (bannerClickListener != null) {
            itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.media_player_lib.banner.adapter.BaseBannerAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseBannerAdapter.onBindViewHolder$lambda$1$lambda$0(bannerClickListener, itemView, item, i, view);
                }
            });
        }
    }

    public final void setBannerClickListener(BannerClickListener bannerClickListener) {
        this.bannerClickListener = bannerClickListener;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.BaseAdapter
    public void setData(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        setMData(data);
        BannerPreloadManager bannerPreloadManager = this.preloadManager;
        if (bannerPreloadManager != null) {
            bannerPreloadManager.removeAllPreloadTask();
        }
        notifyDataSetChanged();
    }

    public final void setPreloadManager(BannerPreloadManager bannerPreloadManager) {
        this.preloadManager = bannerPreloadManager;
    }
}
