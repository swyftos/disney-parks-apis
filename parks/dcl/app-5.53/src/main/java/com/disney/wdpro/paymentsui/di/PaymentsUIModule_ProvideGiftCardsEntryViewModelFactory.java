package com.disney.wdpro.paymentsui.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory implements Factory<ViewModel> {
    private final Provider<GiftCardsEntryViewModel> modelProvider;
    private final PaymentsUIModule module;

    public PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory(PaymentsUIModule paymentsUIModule, Provider<GiftCardsEntryViewModel> provider) {
        this.module = paymentsUIModule;
        this.modelProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewModel m9835get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ViewModel provideInstance(PaymentsUIModule paymentsUIModule, Provider<GiftCardsEntryViewModel> provider) {
        return proxyProvideGiftCardsEntryViewModel(paymentsUIModule, (GiftCardsEntryViewModel) provider.get());
    }

    public static PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory create(PaymentsUIModule paymentsUIModule, Provider<GiftCardsEntryViewModel> provider) {
        return new PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory(paymentsUIModule, provider);
    }

    public static ViewModel proxyProvideGiftCardsEntryViewModel(PaymentsUIModule paymentsUIModule, GiftCardsEntryViewModel giftCardsEntryViewModel) {
        return (ViewModel) Preconditions.checkNotNull(paymentsUIModule.provideGiftCardsEntryViewModel(giftCardsEntryViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
