package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory implements Factory<PaymentViewModelFactory> {
    private final PaymentsUIModule module;
    private final Provider<PaymentViewModel> providerProvider;

    public PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory(PaymentsUIModule paymentsUIModule, Provider<PaymentViewModel> provider) {
        this.module = paymentsUIModule;
        this.providerProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentViewModelFactory m9839get() {
        return provideInstance(this.module, this.providerProvider);
    }

    public static PaymentViewModelFactory provideInstance(PaymentsUIModule paymentsUIModule, Provider<PaymentViewModel> provider) {
        return proxyProvidePaymentsViewModelFactory(paymentsUIModule, provider);
    }

    public static PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory create(PaymentsUIModule paymentsUIModule, Provider<PaymentViewModel> provider) {
        return new PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory(paymentsUIModule, provider);
    }

    public static PaymentViewModelFactory proxyProvidePaymentsViewModelFactory(PaymentsUIModule paymentsUIModule, Provider<PaymentViewModel> provider) {
        return (PaymentViewModelFactory) Preconditions.checkNotNull(paymentsUIModule.providePaymentsViewModelFactory(provider), "Cannot return null from a non-@Nullable @Provides method");
    }
}
