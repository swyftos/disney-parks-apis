package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.handlers.ImportantDetailsHandler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideImportantDetailsHandlerFactory implements e<ImportantDetailsHandler> {
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvideImportantDetailsHandlerFactory(CheckoutActivityModule checkoutActivityModule) {
        this.module = checkoutActivityModule;
    }

    public static CheckoutActivityModule_ProvideImportantDetailsHandlerFactory create(CheckoutActivityModule checkoutActivityModule) {
        return new CheckoutActivityModule_ProvideImportantDetailsHandlerFactory(checkoutActivityModule);
    }

    public static ImportantDetailsHandler provideImportantDetailsHandler(CheckoutActivityModule checkoutActivityModule) {
        return (ImportantDetailsHandler) i.e(checkoutActivityModule.provideImportantDetailsHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ImportantDetailsHandler m15get() {
        return provideImportantDetailsHandler(this.module);
    }
}
