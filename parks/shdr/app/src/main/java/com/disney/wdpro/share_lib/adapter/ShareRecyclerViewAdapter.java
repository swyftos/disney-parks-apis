package com.disney.wdpro.share_lib.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.share_lib.databinding.ShareItemLayoutBinding;
import com.disney.wdpro.share_lib.response.ChannelMethods;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/share_lib/adapter/ShareRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/share_lib/adapter/ShareRecyclerViewAdapter$ShareItemViewHolder;", "<init>", "()V", "imageTypeOval", "", "models", "", "Lcom/disney/wdpro/share_lib/response/ChannelMethods;", "clickListener", "Lcom/disney/wdpro/share_lib/adapter/ShareRecyclerViewAdapter$OnItemClickListener;", "setModels", "", "datas", "", "setOnItemClickListener", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "getItemCount", "ShareItemViewHolder", "OnItemClickListener", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShareRecyclerViewAdapter extends RecyclerView.Adapter {
    private OnItemClickListener clickListener;
    private final int imageTypeOval = 2;
    private List<ChannelMethods> models = new ArrayList();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/share_lib/adapter/ShareRecyclerViewAdapter$OnItemClickListener;", "", "itemClick", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "shareItemModel", "Lcom/disney/wdpro/share_lib/response/ChannelMethods;", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnItemClickListener {
        void itemClick(int position, ChannelMethods shareItemModel);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/share_lib/adapter/ShareRecyclerViewAdapter$ShareItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemViewViewBinding", "Lcom/disney/wdpro/share_lib/databinding/ShareItemLayoutBinding;", "<init>", "(Lcom/disney/wdpro/share_lib/databinding/ShareItemLayoutBinding;)V", "getItemViewViewBinding", "()Lcom/disney/wdpro/share_lib/databinding/ShareItemLayoutBinding;", "setItemViewViewBinding", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShareItemViewHolder extends RecyclerView.ViewHolder {
        private ShareItemLayoutBinding itemViewViewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareItemViewHolder(ShareItemLayoutBinding itemViewViewBinding) {
            super(itemViewViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemViewViewBinding, "itemViewViewBinding");
            this.itemViewViewBinding = itemViewViewBinding;
        }

        public final ShareItemLayoutBinding getItemViewViewBinding() {
            return this.itemViewViewBinding;
        }

        public final void setItemViewViewBinding(ShareItemLayoutBinding shareItemLayoutBinding) {
            Intrinsics.checkNotNullParameter(shareItemLayoutBinding, "<set-?>");
            this.itemViewViewBinding = shareItemLayoutBinding;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$1$lambda$0(ShareRecyclerViewAdapter shareRecyclerViewAdapter, int i, ChannelMethods channelMethods, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnItemClickListener onItemClickListener = shareRecyclerViewAdapter.clickListener;
        if (onItemClickListener != null) {
            onItemClickListener.itemClick(i, channelMethods);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.models.isEmpty()) {
            return 0;
        }
        return this.models.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((ShareItemViewHolder) viewHolder, i);
    }

    public void onBindViewHolder(ShareItemViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ChannelMethods channelMethods = this.models.get(position);
        ShareItemLayoutBinding itemViewViewBinding = holder.getItemViewViewBinding();
        TextView textView = itemViewViewBinding.shareTextTv;
        String title = channelMethods.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        Glide.with(holder.itemView.getContext()).load(channelMethods.getIconUrl()).into(itemViewViewBinding.shareIconIv);
        itemViewViewBinding.shareIconIv.setType(this.imageTypeOval);
        itemViewViewBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.share_lib.adapter.ShareRecyclerViewAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareRecyclerViewAdapter.onBindViewHolder$lambda$1$lambda$0(this.f$0, position, channelMethods, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ShareItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ShareItemLayoutBinding shareItemLayoutBindingInflate = ShareItemLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(shareItemLayoutBindingInflate, "inflate(...)");
        return new ShareItemViewHolder(shareItemLayoutBindingInflate);
    }

    public final void setModels(List<ChannelMethods> datas) {
        if (datas != null) {
            this.models.addAll(datas);
            notifyDataSetChanged();
        }
    }

    public final void setOnItemClickListener(OnItemClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.clickListener = clickListener;
    }
}
