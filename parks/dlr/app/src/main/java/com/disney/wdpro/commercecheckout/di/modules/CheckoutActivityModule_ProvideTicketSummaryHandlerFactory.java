package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.handlers.ImportantDetailsHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.TicketSalesSummaryHandler;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideTicketSummaryHandlerFactory implements e<TicketSalesSummaryHandler> {
    private final j<ImportantDetailsHandler> importantDetailsHandlerProvider;
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvideTicketSummaryHandlerFactory(CheckoutActivityModule checkoutActivityModule, j<ImportantDetailsHandler> jVar) {
        this.module = checkoutActivityModule;
        this.importantDetailsHandlerProvider = jVar;
    }

    public static CheckoutActivityModule_ProvideTicketSummaryHandlerFactory create(CheckoutActivityModule checkoutActivityModule, j<ImportantDetailsHandler> jVar) {
        return new CheckoutActivityModule_ProvideTicketSummaryHandlerFactory(checkoutActivityModule, jVar);
    }

    public static TicketSalesSummaryHandler provideTicketSummaryHandler(CheckoutActivityModule checkoutActivityModule, ImportantDetailsHandler importantDetailsHandler) {
        return (TicketSalesSummaryHandler) i.e(checkoutActivityModule.provideTicketSummaryHandler(importantDetailsHandler));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesSummaryHandler m23get() {
        return provideTicketSummaryHandler(this.module, (ImportantDetailsHandler) this.importantDetailsHandlerProvider.get());
    }
}
