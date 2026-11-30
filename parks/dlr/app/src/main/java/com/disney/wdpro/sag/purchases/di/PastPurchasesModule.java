package com.disney.wdpro.sag.purchases.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.common.adapter.ScanAndGoSectionNoticeDelegateAdapter;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorderImpl;
import com.disney.wdpro.sag.purchases.PastPurchasesFragment;
import com.disney.wdpro.sag.purchases.adapter.ScanAndGoPastOrderDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/purchases/di/PastPurchasesModule;", "", "Lcom/disney/wdpro/sag/purchases/PastPurchasesFragment;", "pastPurchasesFragment", "<init>", "(Lcom/disney/wdpro/sag/purchases/PastPurchasesFragment;)V", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator", "()Lcom/disney/wdpro/sag/common/NavigationProvider;", "Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter;", "sectionNoticeDelegateAdapter", "Lcom/disney/wdpro/commons/adapter/c;", "providesSectionNoticeDelegateAdapter$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "providesSectionNoticeDelegateAdapter", "providesScanAndGoOrderDelegateAdapter$scan_and_go_lib_release", "()Lcom/disney/wdpro/commons/adapter/c;", "providesScanAndGoOrderDelegateAdapter", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorderImpl;", "impl", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "providePastOrdersEventRecorder", "(Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorderImpl;)Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "Lcom/disney/wdpro/sag/purchases/PastPurchasesFragment;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PastPurchasesModule {

    @NotNull
    public static final String PAST_ORDER_ADAPTER_MAP = "PAST_ORDER_ADAPTER_MAP";

    @NotNull
    private final PastPurchasesFragment pastPurchasesFragment;
    public static final int $stable = 8;

    public PastPurchasesModule(@NotNull PastPurchasesFragment pastPurchasesFragment) {
        Intrinsics.checkNotNullParameter(pastPurchasesFragment, "pastPurchasesFragment");
        this.pastPurchasesFragment = pastPurchasesFragment;
    }

    @NotNull
    public final NavigationProvider provideNavigator() {
        NavigationProvider activity = this.pastPurchasesFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return activity;
    }

    @NotNull
    public final MobileCheckoutPastOrdersEventRecorder providePastOrdersEventRecorder(@NotNull MobileCheckoutPastOrdersEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(PAST_ORDER_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> providesScanAndGoOrderDelegateAdapter$scan_and_go_lib_release() {
        return new ScanAndGoPastOrderDelegateAdapter(this.pastPurchasesFragment);
    }

    @Named(PAST_ORDER_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> providesSectionNoticeDelegateAdapter$scan_and_go_lib_release(@NotNull ScanAndGoSectionNoticeDelegateAdapter sectionNoticeDelegateAdapter) {
        Intrinsics.checkNotNullParameter(sectionNoticeDelegateAdapter, "sectionNoticeDelegateAdapter");
        return sectionNoticeDelegateAdapter;
    }
}
