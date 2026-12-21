package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PaymentMethodActivityViewModel_Factory implements Factory<PaymentMethodActivityViewModel> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentMethodActivityViewModel m1468get() {
        return newInstance();
    }

    public static PaymentMethodActivityViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PaymentMethodActivityViewModel newInstance() {
        return new PaymentMethodActivityViewModel();
    }

    private static final class InstanceHolder {
        static final PaymentMethodActivityViewModel_Factory INSTANCE = new PaymentMethodActivityViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
