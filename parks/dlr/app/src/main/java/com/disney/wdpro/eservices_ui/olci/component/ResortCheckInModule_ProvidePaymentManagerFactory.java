package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.PaymentManager;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidePaymentManagerFactory implements e<PaymentManager> {
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvidePaymentManagerFactory(ResortCheckInModule resortCheckInModule) {
        this.module = resortCheckInModule;
    }

    public static ResortCheckInModule_ProvidePaymentManagerFactory create(ResortCheckInModule resortCheckInModule) {
        return new ResortCheckInModule_ProvidePaymentManagerFactory(resortCheckInModule);
    }

    public static PaymentManager providePaymentManager(ResortCheckInModule resortCheckInModule) {
        return (PaymentManager) i.e(resortCheckInModule.providePaymentManager());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentManager m116get() {
        return providePaymentManager(this.module);
    }
}
