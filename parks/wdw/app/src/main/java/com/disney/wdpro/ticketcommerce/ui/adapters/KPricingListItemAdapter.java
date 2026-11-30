package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalListItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricingListItemAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/BaseCommerceRecyclerViewAdapter;", "<init>", "()V", "kPricingParkViewDelegateAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricingItemViewDelegateAdapter;", "initDelegateAdapters", "", "initAccessibilityDelegates", "addPricingModalItemList", "pricingModalItemList", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalListItem;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KPricingListItemAdapter extends BaseCommerceRecyclerViewAdapter {

    @Nullable
    private KPricingItemViewDelegateAdapter kPricingParkViewDelegateAdapter = new KPricingItemViewDelegateAdapter();

    public KPricingListItemAdapter() {
        initDelegateAdapters();
        initAccessibilityDelegates();
    }

    private final void initAccessibilityDelegates() {
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.PRICE_CHANGE_ITEM, this.kPricingParkViewDelegateAdapter);
    }

    private final void initDelegateAdapters() {
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.PRICE_CHANGE_ITEM, this.kPricingParkViewDelegateAdapter);
    }

    public final void addPricingModalItemList(@NotNull KPricingModalListItem pricingModalItemList) {
        Intrinsics.checkNotNullParameter(pricingModalItemList, "pricingModalItemList");
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(pricingModalItemList.getPricingModalItemList());
        notifyDataSetChanged();
    }
}
