package com.disney.wdpro.sag.checkout.di;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.CheckoutFragment;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorderImpl;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/checkout/di/CheckoutModule;", "", "fragment", "Lcom/disney/wdpro/sag/checkout/CheckoutFragment;", "<init>", "(Lcom/disney/wdpro/sag/checkout/CheckoutFragment;)V", "getFragment", "()Lcom/disney/wdpro/sag/checkout/CheckoutFragment;", "provideNavigator", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideCheckoutEventRecorder", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;", "impl", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorderImpl;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class CheckoutModule {
    public static final int $stable = 8;

    @NotNull
    private final CheckoutFragment fragment;

    public CheckoutModule(@NotNull CheckoutFragment checkoutFragment) {
        Intrinsics.checkNotNullParameter(checkoutFragment, "fragment");
        this.fragment = checkoutFragment;
    }

    @NotNull
    public final CheckoutFragment getFragment() {
        return this.fragment;
    }

    @NotNull
    public final MobileCheckoutCheckoutEventRecorder provideCheckoutEventRecorder(@NotNull MobileCheckoutCheckoutEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final NavigationProvider provideNavigator() {
        NavigationProvider activity = this.fragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return activity;
    }
}
