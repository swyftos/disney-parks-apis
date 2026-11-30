package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.handlers.ApsContractHandler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideApsContractHandlerFactory implements e<ApsContractHandler> {
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvideApsContractHandlerFactory(CheckoutActivityModule checkoutActivityModule) {
        this.module = checkoutActivityModule;
    }

    public static CheckoutActivityModule_ProvideApsContractHandlerFactory create(CheckoutActivityModule checkoutActivityModule) {
        return new CheckoutActivityModule_ProvideApsContractHandlerFactory(checkoutActivityModule);
    }

    public static ApsContractHandler provideApsContractHandler(CheckoutActivityModule checkoutActivityModule) {
        return (ApsContractHandler) i.e(checkoutActivityModule.provideApsContractHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ApsContractHandler m6get() {
        return provideApsContractHandler(this.module);
    }
}
