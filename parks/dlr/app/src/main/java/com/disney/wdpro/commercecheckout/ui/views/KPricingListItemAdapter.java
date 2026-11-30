package com.disney.wdpro.commercecheckout.ui.views;

import androidx.collection.m1;
import com.disney.wdpro.commercecheckout.ui.model.KPricingModalListItem;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListItemAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "<init>", "()V", "", "initDelegateAdapters", "initAccessibilityDelegates", "Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalListItem;", "pricingModalItemList", "addPricingModalItemList", "(Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalListItem;)V", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingItemViewDelegateAdapter;", "kPricingParkViewDelegateAdapter", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingItemViewDelegateAdapter;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KPricingListItemAdapter extends b {

    @Nullable
    private KPricingItemViewDelegateAdapter kPricingParkViewDelegateAdapter = new KPricingItemViewDelegateAdapter();

    public KPricingListItemAdapter() {
        initDelegateAdapters();
        initAccessibilityDelegates();
    }

    private final void initAccessibilityDelegates() {
        m1<com.disney.wdpro.commons.adapter.a> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.accessibilityDelegateAdapters = m1Var;
        m1Var.k(7, this.kPricingParkViewDelegateAdapter);
    }

    private final void initDelegateAdapters() {
        m1<c> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.delegateAdapters = m1Var;
        m1Var.k(7, this.kPricingParkViewDelegateAdapter);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void addPricingModalItemList(@NotNull KPricingModalListItem pricingModalItemList) {
        Intrinsics.checkNotNullParameter(pricingModalItemList, "pricingModalItemList");
        this.items.addAll(pricingModalItemList.getPricingModalItemList());
        notifyDataSetChanged();
    }
}
