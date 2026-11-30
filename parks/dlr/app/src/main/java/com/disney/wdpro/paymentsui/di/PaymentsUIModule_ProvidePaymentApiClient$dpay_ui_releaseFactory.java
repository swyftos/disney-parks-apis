package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.payments.business.NodePaymentApiClient;
import com.disney.wdpro.payments.business.PaymentApiClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PaymentsUIModule_ProvidePaymentApiClient$dpay_ui_releaseFactory implements e<PaymentApiClient> {
    private final PaymentsUIModule module;
    private final j<NodePaymentApiClient> paymentApiClientProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PaymentsUIModule_ProvidePaymentApiClient$dpay_ui_releaseFactory(PaymentsUIModule paymentsUIModule, j<ProxyFactory> jVar, j<NodePaymentApiClient> jVar2) {
        this.module = paymentsUIModule;
        this.proxyFactoryProvider = jVar;
        this.paymentApiClientProvider = jVar2;
    }

    public static PaymentsUIModule_ProvidePaymentApiClient$dpay_ui_releaseFactory create(PaymentsUIModule paymentsUIModule, j<ProxyFactory> jVar, j<NodePaymentApiClient> jVar2) {
        return new PaymentsUIModule_ProvidePaymentApiClient$dpay_ui_releaseFactory(paymentsUIModule, jVar, jVar2);
    }

    public static PaymentApiClient providePaymentApiClient$dpay_ui_release(PaymentsUIModule paymentsUIModule, ProxyFactory proxyFactory, NodePaymentApiClient nodePaymentApiClient) {
        return (PaymentApiClient) i.e(paymentsUIModule.providePaymentApiClient$dpay_ui_release(proxyFactory, nodePaymentApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentApiClient m16get() {
        return providePaymentApiClient$dpay_ui_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (NodePaymentApiClient) this.paymentApiClientProvider.get());
    }
}
