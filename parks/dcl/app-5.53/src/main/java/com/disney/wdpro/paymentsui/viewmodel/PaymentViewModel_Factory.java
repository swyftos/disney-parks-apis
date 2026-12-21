package com.disney.wdpro.paymentsui.viewmodel;

import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PaymentViewModel_Factory implements Factory<PaymentViewModel> {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<PaymentsEnvironment> envProvider;
    private final Provider<PaymentsManager> paymentsManagerProvider;

    public PaymentViewModel_Factory(Provider<StickyEventBus> provider, Provider<PaymentsManager> provider2, Provider<PaymentsEnvironment> provider3) {
        this.busProvider = provider;
        this.paymentsManagerProvider = provider2;
        this.envProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentViewModel m9928get() {
        return provideInstance(this.busProvider, this.paymentsManagerProvider, this.envProvider);
    }

    public static PaymentViewModel provideInstance(Provider<StickyEventBus> provider, Provider<PaymentsManager> provider2, Provider<PaymentsEnvironment> provider3) {
        return new PaymentViewModel((StickyEventBus) provider.get(), (PaymentsManager) provider2.get(), (PaymentsEnvironment) provider3.get());
    }

    public static PaymentViewModel_Factory create(Provider<StickyEventBus> provider, Provider<PaymentsManager> provider2, Provider<PaymentsEnvironment> provider3) {
        return new PaymentViewModel_Factory(provider, provider2, provider3);
    }
}
