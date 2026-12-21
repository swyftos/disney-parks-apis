package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.payments.business.NodePaymentApiClient;
import com.disney.wdpro.payments.business.PaymentApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PaymentsUIModule_ProvidePaymentApiClient$dpay_ui_releaseFactory implements Factory<PaymentApiClient> {
    private final PaymentsUIModule module;
    private final Provider<NodePaymentApiClient> paymentApiClientProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public PaymentsUIModule_ProvidePaymentApiClient$dpay_ui_releaseFactory(PaymentsUIModule paymentsUIModule, Provider<ProxyFactory> provider, Provider<NodePaymentApiClient> provider2) {
        this.module = paymentsUIModule;
        this.proxyFactoryProvider = provider;
        this.paymentApiClientProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentApiClient m9836get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.paymentApiClientProvider);
    }

    public static PaymentApiClient provideInstance(PaymentsUIModule paymentsUIModule, Provider<ProxyFactory> provider, Provider<NodePaymentApiClient> provider2) {
        return proxyProvidePaymentApiClient$dpay_ui_release(paymentsUIModule, (ProxyFactory) provider.get(), (NodePaymentApiClient) provider2.get());
    }

    public static PaymentsUIModule_ProvidePaymentApiClient$dpay_ui_releaseFactory create(PaymentsUIModule paymentsUIModule, Provider<ProxyFactory> provider, Provider<NodePaymentApiClient> provider2) {
        return new PaymentsUIModule_ProvidePaymentApiClient$dpay_ui_releaseFactory(paymentsUIModule, provider, provider2);
    }

    public static PaymentApiClient proxyProvidePaymentApiClient$dpay_ui_release(PaymentsUIModule paymentsUIModule, ProxyFactory proxyFactory, NodePaymentApiClient nodePaymentApiClient) {
        return (PaymentApiClient) Preconditions.checkNotNull(paymentsUIModule.providePaymentApiClient$dpay_ui_release(proxyFactory, nodePaymentApiClient), "Cannot return null from a non-@Nullable @Provides method");
    }
}
