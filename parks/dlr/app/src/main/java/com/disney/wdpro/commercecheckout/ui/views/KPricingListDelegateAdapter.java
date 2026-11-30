package com.disney.wdpro.commercecheckout.ui.views;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.decorators.VerticalMarginDecorator;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.delegates.KNoSelectedItemAccessibilityDelegate;
import com.disney.wdpro.commercecheckout.ui.model.KPricingModalListItem;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u0012\u0012\b\u0012\u00060\u0003R\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0012\b\u0012\u00060\u0003R\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0005:\u0001\u0012B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0003R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListDelegateAdapter$KPricingModalDelegateViewHolder;", "Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalListItem;", "Lcom/disney/wdpro/commons/adapter/a;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListDelegateAdapter$KPricingModalDelegateViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListDelegateAdapter$KPricingModalDelegateViewHolder;Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalListItem;)V", "onBindViewHolderAccessibility", "KPricingModalDelegateViewHolder", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KPricingListDelegateAdapter extends b implements c<KPricingModalDelegateViewHolder, KPricingModalListItem>, com.disney.wdpro.commons.adapter.a<KPricingModalDelegateViewHolder, KPricingModalListItem> {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListDelegateAdapter$KPricingModalDelegateViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "", "verticalSpaceHeight", "I", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListItemAdapter;", "pricingModalItemListAdapter", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListItemAdapter;", "getPricingModalItemListAdapter", "()Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListItemAdapter;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class KPricingModalDelegateViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LinearLayoutManager linearLayoutManager;

        @NotNull
        private final KPricingListItemAdapter pricingModalItemListAdapter;

        @NotNull
        private final RecyclerView recyclerView;
        final /* synthetic */ KPricingListDelegateAdapter this$0;
        private final int verticalSpaceHeight;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KPricingModalDelegateViewHolder(@NotNull KPricingListDelegateAdapter kPricingListDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_pricing_modal_item_list, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            this.this$0 = kPricingListDelegateAdapter;
            RecyclerView recyclerViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.recycler_view_pricing_item);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            RecyclerView recyclerView = recyclerViewFindViewById;
            this.recyclerView = recyclerView;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.g0) this).itemView.getContext(), 1, false);
            this.linearLayoutManager = linearLayoutManager;
            int dimensionPixelOffset = ((RecyclerView.g0) this).itemView.getContext().getResources().getDimensionPixelOffset(R.dimen.margin_normal);
            this.verticalSpaceHeight = dimensionPixelOffset;
            KPricingListItemAdapter kPricingListItemAdapter = new KPricingListItemAdapter();
            this.pricingModalItemListAdapter = kPricingListItemAdapter;
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(kPricingListItemAdapter);
            recyclerView.addItemDecoration(new VerticalMarginDecorator(dimensionPixelOffset));
        }

        @NotNull
        public final KPricingListItemAdapter getPricingModalItemListAdapter() {
            return this.pricingModalItemListAdapter;
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, (List<Object>) list);
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@Nullable KPricingModalDelegateViewHolder holder, @Nullable KPricingModalListItem item) {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public KPricingModalDelegateViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new KPricingModalDelegateViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull KPricingModalDelegateViewHolder holder, @NotNull KPricingModalListItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getPricingModalItemListAdapter().addPricingModalItemList(item);
        ((RecyclerView.g0) holder).itemView.setAccessibilityDelegate(new KNoSelectedItemAccessibilityDelegate());
    }
}
