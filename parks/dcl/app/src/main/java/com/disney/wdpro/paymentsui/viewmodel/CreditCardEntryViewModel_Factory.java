package com.disney.wdpro.paymentsui.viewmodel;

import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CreditCardEntryViewModel_Factory implements Factory<CreditCardEntryViewModel> {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<PaymentsManager> paymentsManagerProvider;

    public CreditCardEntryViewModel_Factory(Provider<StickyEventBus> provider, Provider<PaymentsManager> provider2) {
        this.busProvider = provider;
        this.paymentsManagerProvider = provider2;
    }

    @Override // javax.inject.Provider
    public CreditCardEntryViewModel get() {
        return provideInstance(this.busProvider, this.paymentsManagerProvider);
    }

    public static CreditCardEntryViewModel provideInstance(Provider<StickyEventBus> provider, Provider<PaymentsManager> provider2) {
        return new CreditCardEntryViewModel(provider.get(), provider2.get());
    }

    public static CreditCardEntryViewModel_Factory create(Provider<StickyEventBus> provider, Provider<PaymentsManager> provider2) {
        return new CreditCardEntryViewModel_Factory(provider, provider2);
    }
}
