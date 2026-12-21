package com.disney.wdpro.paymentsui.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PaymentsUIModule_ProvideCreditCardEntryViewModelFactory implements Factory<ViewModel> {
    private final Provider<CreditCardEntryViewModel> modelProvider;
    private final PaymentsUIModule module;

    public PaymentsUIModule_ProvideCreditCardEntryViewModelFactory(PaymentsUIModule paymentsUIModule, Provider<CreditCardEntryViewModel> provider) {
        this.module = paymentsUIModule;
        this.modelProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewModel m9834get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ViewModel provideInstance(PaymentsUIModule paymentsUIModule, Provider<CreditCardEntryViewModel> provider) {
        return proxyProvideCreditCardEntryViewModel(paymentsUIModule, (CreditCardEntryViewModel) provider.get());
    }

    public static PaymentsUIModule_ProvideCreditCardEntryViewModelFactory create(PaymentsUIModule paymentsUIModule, Provider<CreditCardEntryViewModel> provider) {
        return new PaymentsUIModule_ProvideCreditCardEntryViewModelFactory(paymentsUIModule, provider);
    }

    public static ViewModel proxyProvideCreditCardEntryViewModel(PaymentsUIModule paymentsUIModule, CreditCardEntryViewModel creditCardEntryViewModel) {
        return (ViewModel) Preconditions.checkNotNull(paymentsUIModule.provideCreditCardEntryViewModel(creditCardEntryViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
