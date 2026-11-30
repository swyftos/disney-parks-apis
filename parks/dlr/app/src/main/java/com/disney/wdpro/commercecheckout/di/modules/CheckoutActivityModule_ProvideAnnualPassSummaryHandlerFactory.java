package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassSummaryHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.ImportantDetailsHandler;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideAnnualPassSummaryHandlerFactory implements e<AnnualPassSummaryHandler> {
    private final j<ImportantDetailsHandler> importantDetailsHandlerProvider;
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvideAnnualPassSummaryHandlerFactory(CheckoutActivityModule checkoutActivityModule, j<ImportantDetailsHandler> jVar) {
        this.module = checkoutActivityModule;
        this.importantDetailsHandlerProvider = jVar;
    }

    public static CheckoutActivityModule_ProvideAnnualPassSummaryHandlerFactory create(CheckoutActivityModule checkoutActivityModule, j<ImportantDetailsHandler> jVar) {
        return new CheckoutActivityModule_ProvideAnnualPassSummaryHandlerFactory(checkoutActivityModule, jVar);
    }

    public static AnnualPassSummaryHandler provideAnnualPassSummaryHandler(CheckoutActivityModule checkoutActivityModule, ImportantDetailsHandler importantDetailsHandler) {
        return (AnnualPassSummaryHandler) i.e(checkoutActivityModule.provideAnnualPassSummaryHandler(importantDetailsHandler));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnnualPassSummaryHandler m5get() {
        return provideAnnualPassSummaryHandler(this.module, (ImportantDetailsHandler) this.importantDetailsHandlerProvider.get());
    }
}
