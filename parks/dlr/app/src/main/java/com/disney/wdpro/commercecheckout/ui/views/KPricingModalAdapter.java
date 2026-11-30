package com.disney.wdpro.commercecheckout.ui.views;

import androidx.collection.m1;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.delegates.TextDelegateAdapter;
import com.disney.wdpro.commercecheckout.ui.model.KPricingModalListItem;
import com.disney.wdpro.commercecheckout.ui.model.TextItem;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\nJ\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003R\u001f\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/views/KPricingModalAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "<init>", "()V", "", "initDelegateAdapters", "initAccessibilityDelegates", "Lcom/disney/wdpro/commercecheckout/ui/model/TextItem;", "pricingModalDescriptionItem", "addPricingModalDescription", "(Lcom/disney/wdpro/commercecheckout/ui/model/TextItem;)V", "Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalListItem;", "pricingModalItemList", "addPricingModalItemList", "(Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalListItem;)V", "pricingModalInformation", "addPricingModalInformation", "showLoader", "clear", "hideLoader", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListDelegateAdapter;", "kPricingListDelegateAdapter", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingListDelegateAdapter;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KPricingModalAdapter extends b {
    private final String TAG = KPricingModalAdapter.class.getSimpleName();

    @Nullable
    private KPricingListDelegateAdapter kPricingListDelegateAdapter = new KPricingListDelegateAdapter();

    public KPricingModalAdapter() {
        new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView);
        initDelegateAdapters();
        initAccessibilityDelegates();
    }

    private final void initAccessibilityDelegates() {
        m1<com.disney.wdpro.commons.adapter.a> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.accessibilityDelegateAdapters = m1Var;
        m1Var.k(7, this.kPricingListDelegateAdapter);
    }

    private final void initDelegateAdapters() {
        m1<c> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.delegateAdapters = m1Var;
        m1Var.k(6, new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView));
        this.delegateAdapters.k(7, this.kPricingListDelegateAdapter);
        this.delegateAdapters.k(8, new TextDelegateAdapter(R.layout.item_generic_text, R.id.textView));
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
        this.items.clear();
        notifyDataSetChanged();
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void hideLoader() {
        clear();
    }

    public final void showLoader() {
        clear();
        addViewTypeOnceAndNotify(new d(4));
    }
}
