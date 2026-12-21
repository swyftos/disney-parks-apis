package com.disney.wdpro.paymentsui.viewmodel;

import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class GiftCardsEntryViewModel_Factory implements Factory<GiftCardsEntryViewModel> {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<PaymentsManager> paymentsManagerProvider;

    public GiftCardsEntryViewModel_Factory(Provider<StickyEventBus> provider, Provider<PaymentsManager> provider2) {
        this.busProvider = provider;
        this.paymentsManagerProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GiftCardsEntryViewModel m9927get() {
        return provideInstance(this.busProvider, this.paymentsManagerProvider);
    }

    public static GiftCardsEntryViewModel provideInstance(Provider<StickyEventBus> provider, Provider<PaymentsManager> provider2) {
        return new GiftCardsEntryViewModel((StickyEventBus) provider.get(), (PaymentsManager) provider2.get());
    }

    public static GiftCardsEntryViewModel_Factory create(Provider<StickyEventBus> provider, Provider<PaymentsManager> provider2) {
        return new GiftCardsEntryViewModel_Factory(provider, provider2);
    }
}
