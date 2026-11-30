package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.manager.PaymentsManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PaymentsUIModule_ProvidePaymentManager$dpay_ui_releaseFactory implements e<PaymentsManager> {
    private final PaymentsUIModule module;
    private final j<PaymentsManagerImpl> paymentsManagerImplProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PaymentsUIModule_ProvidePaymentManager$dpay_ui_releaseFactory(PaymentsUIModule paymentsUIModule, j<ProxyFactory> jVar, j<PaymentsManagerImpl> jVar2) {
        this.module = paymentsUIModule;
        this.proxyFactoryProvider = jVar;
        this.paymentsManagerImplProvider = jVar2;
    }

    public static PaymentsUIModule_ProvidePaymentManager$dpay_ui_releaseFactory create(PaymentsUIModule paymentsUIModule, j<ProxyFactory> jVar, j<PaymentsManagerImpl> jVar2) {
        return new PaymentsUIModule_ProvidePaymentManager$dpay_ui_releaseFactory(paymentsUIModule, jVar, jVar2);
    }

    public static PaymentsManager providePaymentManager$dpay_ui_release(PaymentsUIModule paymentsUIModule, ProxyFactory proxyFactory, PaymentsManagerImpl paymentsManagerImpl) {
        return (PaymentsManager) i.e(paymentsUIModule.providePaymentManager$dpay_ui_release(proxyFactory, paymentsManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentsManager m17get() {
        return providePaymentManager$dpay_ui_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (PaymentsManagerImpl) this.paymentsManagerImplProvider.get());
    }
}
