package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class PaymentMethodActivityViewModel_Factory implements Factory<PaymentMethodActivityViewModel> {
    @Override // javax.inject.Provider
    public PaymentMethodActivityViewModel get() {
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
