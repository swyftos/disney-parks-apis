package com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.banner.adapter.BaseAdapter;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.banner.bean.TypeData;
import com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.viewHolder.ImageCoverHolder;
import com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.viewHolder.VideoCoverHolder;
import com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.data.AlbumViewData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AlbumAdapter extends BaseAdapter {
    private int currentSelectPosition;
    private ItemClickListener listener;

    public interface ItemClickListener {
        void onItemClick(RecyclerView.ViewHolder viewHolder, AlbumViewData albumViewData, int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumAdapter(List dataList) {
        super(dataList);
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.currentSelectPosition = -1;
        this.listener = new ItemClickListener() { // from class: com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.AlbumAdapter$listener$1
            @Override // com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.AlbumAdapter.ItemClickListener
            public void onItemClick(RecyclerView.ViewHolder holder, AlbumViewData data, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                AlbumAdapter.refershSelect$default(this.this$0, i, null, 2, null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindView$lambda$0(AlbumAdapter albumAdapter, RecyclerView.ViewHolder viewHolder, AlbumViewData albumViewData, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        albumAdapter.onItemClick(viewHolder, albumViewData, i);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void onItemClick(RecyclerView.ViewHolder viewHolder, AlbumViewData albumViewData, int i) {
        ItemClickListener itemClickListener = this.listener;
        if (itemClickListener != null) {
            itemClickListener.onItemClick(viewHolder, albumViewData, i);
        }
    }

    public static /* synthetic */ void refershSelect$default(AlbumAdapter albumAdapter, int i, RecyclerView recyclerView, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            recyclerView = null;
        }
        albumAdapter.refershSelect(i, recyclerView);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.BaseAdapter
    public void onBindView(final RecyclerView.ViewHolder holder, final AlbumViewData data, final int i, int i2) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBindView(holder, (TypeData) data, i, i2);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.AlbumAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumAdapter.onBindView$lambda$0(this.f$0, holder, data, i, view);
            }
        });
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.IAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_image_cover, parent, false);
        if (i == BannerMediaType.VIDEO.getCode()) {
            Intrinsics.checkNotNull(viewInflate);
            return new VideoCoverHolder(viewInflate);
        }
        Intrinsics.checkNotNull(viewInflate);
        return new ImageCoverHolder(viewInflate);
    }

    public final void refershSelect(int i, RecyclerView recyclerView) {
        if (i < 0 || i >= getRealTotalCount()) {
            return;
        }
        int realTotalCount = getRealTotalCount();
        int i2 = this.currentSelectPosition;
        if (i2 >= 0 && i2 < realTotalCount) {
            AlbumViewData albumViewData = (AlbumViewData) getItem(i2);
            albumViewData.setSelected(false);
            albumViewData.setPlaying(false);
            notifyItemChanged(this.currentSelectPosition);
        }
        this.currentSelectPosition = i;
        ((AlbumViewData) getItem(i)).setSelected(true);
        notifyItemChanged(this.currentSelectPosition);
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(this.currentSelectPosition);
        }
    }

    public final void setListener(ItemClickListener itemClickListener) {
        this.listener = itemClickListener;
    }
}
