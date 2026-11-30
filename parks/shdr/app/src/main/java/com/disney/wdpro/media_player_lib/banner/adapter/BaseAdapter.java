package com.disney.wdpro.media_player_lib.banner.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder;
import com.disney.wdpro.media_player_lib.banner.bean.TypeData;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BaseAdapter extends RecyclerView.Adapter implements IAdapter {
    private int increaseCount;
    private List<TypeData> mData;

    public BaseAdapter(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mData = CollectionsKt.emptyList();
        setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY);
        setData(data);
    }

    public int getIncreaseCount() {
        return this.increaseCount;
    }

    public TypeData getItem(int i) {
        return this.mData.get(getRealPosition(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getRealTotalCount() > 1 ? getRealTotalCount() + getIncreaseCount() : getRealTotalCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return getItem(i).getItemViewType();
    }

    public final List getItems() {
        return this.mData;
    }

    public int getRealPosition(int i) {
        return BannerUtils.getRealPosition(getIncreaseCount() > 1, i, getRealTotalCount());
    }

    public int getRealTotalCount() {
        return this.mData.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindView(RecyclerView.ViewHolder holder, TypeData data, int i, int i2) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        IViewHolder iViewHolder = (IViewHolder) holder;
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iViewHolder.bindView(context, data);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        NBSActionInstrumentation.setRowTagForList(holder, i);
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindView(holder, getItem(i), i, getRealTotalCount());
        View view = holder.itemView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (RecyclerView.ViewHolder) onCreateHolder(parent, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        IViewHolder iViewHolder = holder instanceof IViewHolder ? (IViewHolder) holder : null;
        if (iViewHolder != null) {
            iViewHolder.onViewRecycled();
        }
        super.onViewRecycled(holder);
    }

    public void setData(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mData = data;
        notifyDataSetChanged();
    }

    public abstract void setIncreaseCount(int i);

    protected final void setMData(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mData = list;
    }
}
