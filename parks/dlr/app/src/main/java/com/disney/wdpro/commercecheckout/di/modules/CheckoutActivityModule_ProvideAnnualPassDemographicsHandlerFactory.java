package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassDemographicsHandler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideAnnualPassDemographicsHandlerFactory implements e<AnnualPassDemographicsHandler> {
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvideAnnualPassDemographicsHandlerFactory(CheckoutActivityModule checkoutActivityModule) {
        this.module = checkoutActivityModule;
    }

    public static CheckoutActivityModule_ProvideAnnualPassDemographicsHandlerFactory create(CheckoutActivityModule checkoutActivityModule) {
        return new CheckoutActivityModule_ProvideAnnualPassDemographicsHandlerFactory(checkoutActivityModule);
    }

    public static AnnualPassDemographicsHandler provideAnnualPassDemographicsHandler(CheckoutActivityModule checkoutActivityModule) {
        return (AnnualPassDemographicsHandler) i.e(checkoutActivityModule.provideAnnualPassDemographicsHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnnualPassDemographicsHandler m4get() {
        return provideAnnualPassDemographicsHandler(this.module);
    }
}
