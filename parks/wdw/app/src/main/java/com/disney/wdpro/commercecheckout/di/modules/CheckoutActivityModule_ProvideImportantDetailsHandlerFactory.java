package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.handlers.ImportantDetailsHandler;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes35.dex */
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
    public ImportantDetailsHandler m51get() {
        return provideImportantDetailsHandler(this.module);
    }
}
