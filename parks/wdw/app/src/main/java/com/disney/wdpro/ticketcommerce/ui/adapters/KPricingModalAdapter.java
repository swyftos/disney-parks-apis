package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalListItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricingModalAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/BaseCommerceRecyclerViewAdapter;", "<init>", "()V", "kPricingListDelegateAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricingListDelegateAdapter;", "initDelegateAdapters", "", "initAccessibilityDelegates", "addPricingModalDescription", "pricingModalDescriptionItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;", "addPricingModalItemList", "pricingModalItemList", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalListItem;", "addPricingModalInformation", "pricingModalInformation", "showLoader", "clear", "hideLoader", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KPricingModalAdapter extends BaseCommerceRecyclerViewAdapter {

    @Nullable
    private KPricingListDelegateAdapter kPricingListDelegateAdapter = new KPricingListDelegateAdapter();

    public KPricingModalAdapter() {
        new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView);
        initDelegateAdapters();
        initAccessibilityDelegates();
    }

    private final void initAccessibilityDelegates() {
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.PRICE_CHANGE_ITEM, this.kPricingListDelegateAdapter);
    }

    private final void initDelegateAdapters() {
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.PRICE_CHANGE_DESCRIPTION_ITEM, new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.PRICE_CHANGE_ITEM, this.kPricingListDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.PRICE_CHANGE_INFORMATION_ITEM, new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView));
    }

    public final void addPricingModalDescription(@Nullable TextItem pricingModalDescriptionItem) {
        addViewTypeOnceAndNotify(pricingModalDescriptionItem);
    }

    public final void addPricingModalInformation(@Nullable TextItem pricingModalInformation) {
        addViewTypeOnceAndNotify(pricingModalInformation);
    }

    public final void addPricingModalItemList(@NotNull KPricingModalListItem pricingModalItemList) {
        Intrinsics.checkNotNullParameter(pricingModalItemList, "pricingModalItemList");
        addViewTypeOnceAndNotify(pricingModalItemList);
    }

    public final void clear() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        notifyDataSetChanged();
    }

    public final void hideLoader() {
        clear();
    }

    public final void showLoader() {
        clear();
        addViewTypeOnceAndNotify(new com.disney.wdpro.commons.adapter.d(10));
    }
}
