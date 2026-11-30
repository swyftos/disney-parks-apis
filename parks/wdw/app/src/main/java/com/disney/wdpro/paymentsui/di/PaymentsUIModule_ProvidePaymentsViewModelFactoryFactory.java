package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import javax.inject.Provider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory implements e<PaymentViewModelFactory> {
    private final PaymentsUIModule module;
    private final j<PaymentViewModel> providerProvider;

    private PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory(PaymentsUIModule paymentsUIModule, j<PaymentViewModel> jVar) {
        this.module = paymentsUIModule;
        this.providerProvider = jVar;
    }

    public static PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory create(PaymentsUIModule paymentsUIModule, j<PaymentViewModel> jVar) {
        return new PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory(paymentsUIModule, jVar);
    }

    public static PaymentViewModelFactory providePaymentsViewModelFactory(PaymentsUIModule paymentsUIModule, Provider<PaymentViewModel> provider) {
        return (PaymentViewModelFactory) i.e(paymentsUIModule.providePaymentsViewModelFactory(provider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentViewModelFactory m19get() {
        return providePaymentsViewModelFactory(this.module, this.providerProvider);
    }
}
