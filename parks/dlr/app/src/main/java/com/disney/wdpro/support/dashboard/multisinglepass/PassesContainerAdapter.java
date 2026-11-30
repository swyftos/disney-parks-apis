package com.disney.wdpro.support.dashboard.multisinglepass;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.VerticalModuleSubCardItem;
import h70.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/dashboard/multisinglepass/PassesContainerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/support/dashboard/multisinglepass/CardPassesViewHolder;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/support/dashboard/VerticalModuleSubCardItem;", "Lkotlin/collections/ArrayList;", "list", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Ljava/util/ArrayList;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "", "newList", "", "setData", "(Ljava/util/List;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/dashboard/multisinglepass/CardPassesViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/support/dashboard/multisinglepass/CardPassesViewHolder;I)V", "onViewRecycled", "(Lcom/disney/wdpro/support/dashboard/multisinglepass/CardPassesViewHolder;)V", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class PassesContainerAdapter extends RecyclerView.h<CardPassesViewHolder> {

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final ArrayList<VerticalModuleSubCardItem> list;

    public PassesContainerAdapter(@NotNull ArrayList<VerticalModuleSubCardItem> arrayList, @NotNull ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(arrayList, "list");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.list = arrayList;
        this.actionHandler = actionHandler;
    }

    public int getItemCount() {
        return this.list.size();
    }

    public final void setData(@NotNull List<VerticalModuleSubCardItem> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.list.clear();
        this.list.addAll(newList);
    }

    public void onBindViewHolder(@NotNull CardPassesViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        VerticalModuleSubCardItem verticalModuleSubCardItem = this.list.get(position);
        Intrinsics.checkNotNullExpressionValue(verticalModuleSubCardItem, "get(...)");
        holder.bind(verticalModuleSubCardItem);
    }

    @NotNull
    public CardPassesViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i.template_passes_sub_card, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new CardPassesViewHolder(viewInflate, this.actionHandler);
    }

    public void onViewRecycled(@NotNull CardPassesViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.clearLottieAnimationOnViewRecycled();
    }
}
