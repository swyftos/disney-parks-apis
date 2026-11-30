package com.disney.wdpro.paymentsui.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory implements Factory<ViewModel> {
    private final Provider<RewardsCardEntryViewModel> modelProvider;
    private final PaymentsUIModule module;

    public PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory(PaymentsUIModule paymentsUIModule, Provider<RewardsCardEntryViewModel> provider) {
        this.module = paymentsUIModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ViewModel provideInstance(PaymentsUIModule paymentsUIModule, Provider<RewardsCardEntryViewModel> provider) {
        return proxyProvideRewardsCardEntryViewModel(paymentsUIModule, provider.get());
    }

    public static PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory create(PaymentsUIModule paymentsUIModule, Provider<RewardsCardEntryViewModel> provider) {
        return new PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory(paymentsUIModule, provider);
    }

    public static ViewModel proxyProvideRewardsCardEntryViewModel(PaymentsUIModule paymentsUIModule, RewardsCardEntryViewModel rewardsCardEntryViewModel) {
        return (ViewModel) Preconditions.checkNotNull(paymentsUIModule.provideRewardsCardEntryViewModel(rewardsCardEntryViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
