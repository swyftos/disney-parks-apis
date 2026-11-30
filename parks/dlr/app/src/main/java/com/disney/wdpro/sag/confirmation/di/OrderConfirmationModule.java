package com.disney.wdpro.sag.confirmation.di;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorder;
import com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorderImpl;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/di/OrderConfirmationModule;", "", "fragment", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationFragment;", "<init>", "(Lcom/disney/wdpro/sag/confirmation/OrderConfirmationFragment;)V", "getFragment", "()Lcom/disney/wdpro/sag/confirmation/OrderConfirmationFragment;", "provideNavigator", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator$scan_and_go_lib_release", "provideEventRecorder", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder;", "impl", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorderImpl;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class OrderConfirmationModule {
    public static final int $stable = 8;

    @NotNull
    private final OrderConfirmationFragment fragment;

    public OrderConfirmationModule(@NotNull OrderConfirmationFragment orderConfirmationFragment) {
        Intrinsics.checkNotNullParameter(orderConfirmationFragment, "fragment");
        this.fragment = orderConfirmationFragment;
    }

    @NotNull
    public final OrderConfirmationFragment getFragment() {
        return this.fragment;
    }

    @NotNull
    public final MobileCheckoutConfirmationEventRecorder provideEventRecorder(@NotNull MobileCheckoutConfirmationEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final NavigationProvider provideNavigator$scan_and_go_lib_release() {
        NavigationProvider activity = this.fragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return activity;
    }
}
