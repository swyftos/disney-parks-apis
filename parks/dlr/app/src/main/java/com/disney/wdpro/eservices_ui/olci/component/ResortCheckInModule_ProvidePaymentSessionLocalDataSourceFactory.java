package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidePaymentSessionLocalDataSourceFactory implements e<PaymentSessionLocalDataSource> {
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvidePaymentSessionLocalDataSourceFactory(ResortCheckInModule resortCheckInModule) {
        this.module = resortCheckInModule;
    }

    public static ResortCheckInModule_ProvidePaymentSessionLocalDataSourceFactory create(ResortCheckInModule resortCheckInModule) {
        return new ResortCheckInModule_ProvidePaymentSessionLocalDataSourceFactory(resortCheckInModule);
    }

    public static PaymentSessionLocalDataSource providePaymentSessionLocalDataSource(ResortCheckInModule resortCheckInModule) {
        return (PaymentSessionLocalDataSource) i.e(resortCheckInModule.providePaymentSessionLocalDataSource());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentSessionLocalDataSource m118get() {
        return providePaymentSessionLocalDataSource(this.module);
    }
}
