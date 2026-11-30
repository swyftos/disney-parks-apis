package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.bookingservices.utils.ServiceDateFormatter;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideServiceDateFormatterFactory implements e<ServiceDateFormatter> {
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvideServiceDateFormatterFactory(CheckoutActivityModule checkoutActivityModule) {
        this.module = checkoutActivityModule;
    }

    public static CheckoutActivityModule_ProvideServiceDateFormatterFactory create(CheckoutActivityModule checkoutActivityModule) {
        return new CheckoutActivityModule_ProvideServiceDateFormatterFactory(checkoutActivityModule);
    }

    public static ServiceDateFormatter provideServiceDateFormatter(CheckoutActivityModule checkoutActivityModule) {
        return (ServiceDateFormatter) i.e(checkoutActivityModule.provideServiceDateFormatter());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ServiceDateFormatter m22get() {
        return provideServiceDateFormatter(this.module);
    }
}
