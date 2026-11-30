package com.disney.wdpro.zootopia_ui_lib.ticketlist;

import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketListItemModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaChooseTicketListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "getItemViewType", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaChooseTicketListAdapter extends ListAdapter {
    public ZootopiaChooseTicketListAdapter() {
        super(CreatePartyDiffCallback.INSTANCE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Object obj = getCurrentList().get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ZootopiaChooseTicketListAdaptorKt.getViewTypeWrapper((ZootopiaTicketListItemModel) obj).getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((SHDRCreatePartyViewHolder) viewHolder, i);
    }

    public void onBindViewHolder(SHDRCreatePartyViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = getCurrentList().get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.bind((ZootopiaTicketListItemModel) obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SHDRCreatePartyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return SHDRCreatePartyViewHolder.INSTANCE.from(ZootopiaChooseTicketListAdaptorKt.toCreatePartyViewTypeWrapper(viewType), parent);
    }
}
