package com.disney.wdpro.zootopia_ui_lib.mailbox.adapter;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J&\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/ZootopiaMailListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder;", "<init>", "()V", "mItemClickListener", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/OnItemClickLister;", "setOnItemClickListener", "", "listener", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "payloads", "", "", "getItemViewType", "Companion", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaMailListAdapter extends ListAdapter {
    private static final ZootopiaMailListAdapter$Companion$DIFF_CALLBACK$1 DIFF_CALLBACK = new ZootopiaMailListAdapter$Companion$DIFF_CALLBACK$1();
    private OnItemClickLister mItemClickListener;

    public ZootopiaMailListAdapter() {
        super(DIFF_CALLBACK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$0(ZootopiaMailListAdapter zootopiaMailListAdapter, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnItemClickLister onItemClickLister = zootopiaMailListAdapter.mItemClickListener;
        if (onItemClickLister != null) {
            Object item = zootopiaMailListAdapter.getItem(i);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            onItemClickLister.onItemClick(i, (ZootopiaMailBoxListItemModel) item);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$1(ZootopiaMailListAdapter zootopiaMailListAdapter, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnItemClickLister onItemClickLister = zootopiaMailListAdapter.mItemClickListener;
        if (onItemClickLister != null) {
            Object item = zootopiaMailListAdapter.getItem(i);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            onItemClickLister.onItemDelete(i, (ZootopiaMailBoxListItemModel) item);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ((ZootopiaMailBoxListItemModel) getItem(position)).getItemViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((MailBoxListViewHolder) viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((MailBoxListViewHolder) viewHolder, i, (List<Object>) list);
    }

    public void onBindViewHolder(MailBoxListViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.onBindItemData(position, (ZootopiaMailBoxListItemModel) item);
        if ((holder instanceof MailBoxListViewHolder.BroadcastViewHolder) || (holder instanceof MailBoxListViewHolder.CouponViewHolder)) {
            View itemView = holder.getItemView();
            if (itemView != null) {
                itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.ZootopiaMailListAdapter$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ZootopiaMailListAdapter.onBindViewHolder$lambda$0(this.f$0, position, view);
                    }
                });
            }
            View deleteView = holder.getDeleteView();
            if (deleteView != null) {
                deleteView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.ZootopiaMailListAdapter$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ZootopiaMailListAdapter.onBindViewHolder$lambda$1(this.f$0, position, view);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindViewHolder(MailBoxListViewHolder holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder((RecyclerView.ViewHolder) holder, position, payloads);
            return;
        }
        for (Object obj : payloads) {
            if (obj instanceof Bundle) {
                boolean z = ((Bundle) obj).getBoolean(DIFF_CALLBACK.getKeyIsRead(), false);
                if (holder instanceof SyncReadStatus) {
                    ((SyncReadStatus) holder).syncReadStatus(z);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MailBoxListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return MailBoxListViewHolder.INSTANCE.createViewHolder(parent, viewType);
    }

    public final void setOnItemClickListener(OnItemClickLister listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mItemClickListener = listener;
    }
}
