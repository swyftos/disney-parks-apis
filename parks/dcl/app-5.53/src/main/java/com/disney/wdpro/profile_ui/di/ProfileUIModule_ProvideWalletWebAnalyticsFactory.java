package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideWalletWebAnalyticsFactory implements Factory<WalletWebAnalytics> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final ProfileUIModule module;

    public ProfileUIModule_ProvideWalletWebAnalyticsFactory(ProfileUIModule profileUIModule, Provider<AnalyticsHelper> provider) {
        this.module = profileUIModule;
        this.analyticsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public WalletWebAnalytics get() {
        return provideWalletWebAnalytics(this.module, this.analyticsHelperProvider.get());
    }

    public static ProfileUIModule_ProvideWalletWebAnalyticsFactory create(ProfileUIModule profileUIModule, Provider<AnalyticsHelper> provider) {
        return new ProfileUIModule_ProvideWalletWebAnalyticsFactory(profileUIModule, provider);
    }

    public static WalletWebAnalytics provideWalletWebAnalytics(ProfileUIModule profileUIModule, AnalyticsHelper analyticsHelper) {
        return (WalletWebAnalytics) Preconditions.checkNotNullFromProvides(profileUIModule.provideWalletWebAnalytics(analyticsHelper));
    }
}
