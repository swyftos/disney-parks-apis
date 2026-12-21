package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.manager.PaymentsManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PaymentsUIModule_ProvidePaymentManager$dpay_ui_releaseFactory implements Factory<PaymentsManager> {
    private final PaymentsUIModule module;
    private final Provider<PaymentsManagerImpl> paymentsManagerImplProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public PaymentsUIModule_ProvidePaymentManager$dpay_ui_releaseFactory(PaymentsUIModule paymentsUIModule, Provider<ProxyFactory> provider, Provider<PaymentsManagerImpl> provider2) {
        this.module = paymentsUIModule;
        this.proxyFactoryProvider = provider;
        this.paymentsManagerImplProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentsManager m9837get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.paymentsManagerImplProvider);
    }

    public static PaymentsManager provideInstance(PaymentsUIModule paymentsUIModule, Provider<ProxyFactory> provider, Provider<PaymentsManagerImpl> provider2) {
        return proxyProvidePaymentManager$dpay_ui_release(paymentsUIModule, (ProxyFactory) provider.get(), (PaymentsManagerImpl) provider2.get());
    }

    public static PaymentsUIModule_ProvidePaymentManager$dpay_ui_releaseFactory create(PaymentsUIModule paymentsUIModule, Provider<ProxyFactory> provider, Provider<PaymentsManagerImpl> provider2) {
        return new PaymentsUIModule_ProvidePaymentManager$dpay_ui_releaseFactory(paymentsUIModule, provider, provider2);
    }

    public static PaymentsManager proxyProvidePaymentManager$dpay_ui_release(PaymentsUIModule paymentsUIModule, ProxyFactory proxyFactory, PaymentsManagerImpl paymentsManagerImpl) {
        return (PaymentsManager) Preconditions.checkNotNull(paymentsUIModule.providePaymentManager$dpay_ui_release(proxyFactory, paymentsManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }
}
