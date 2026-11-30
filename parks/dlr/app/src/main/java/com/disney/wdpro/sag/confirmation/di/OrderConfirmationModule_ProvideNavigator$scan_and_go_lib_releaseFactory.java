package com.disney.wdpro.sag.confirmation.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class OrderConfirmationModule_ProvideNavigator$scan_and_go_lib_releaseFactory implements e<NavigationProvider> {
    private final OrderConfirmationModule module;

    private OrderConfirmationModule_ProvideNavigator$scan_and_go_lib_releaseFactory(OrderConfirmationModule orderConfirmationModule) {
        this.module = orderConfirmationModule;
    }

    public static OrderConfirmationModule_ProvideNavigator$scan_and_go_lib_releaseFactory create(OrderConfirmationModule orderConfirmationModule) {
        return new OrderConfirmationModule_ProvideNavigator$scan_and_go_lib_releaseFactory(orderConfirmationModule);
    }

    public static NavigationProvider provideNavigator$scan_and_go_lib_release(OrderConfirmationModule orderConfirmationModule) {
        return (NavigationProvider) i.e(orderConfirmationModule.provideNavigator$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m160get() {
        return provideNavigator$scan_and_go_lib_release(this.module);
    }
}
