package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideWalletWebAnalyticsFactory implements e<WalletWebAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvideWalletWebAnalyticsFactory(ProfileUIModule profileUIModule, j<k> jVar) {
        this.module = profileUIModule;
        this.analyticsHelperProvider = jVar;
    }

    public static ProfileUIModule_ProvideWalletWebAnalyticsFactory create(ProfileUIModule profileUIModule, j<k> jVar) {
        return new ProfileUIModule_ProvideWalletWebAnalyticsFactory(profileUIModule, jVar);
    }

    public static WalletWebAnalytics provideWalletWebAnalytics(ProfileUIModule profileUIModule, k kVar) {
        return (WalletWebAnalytics) i.e(profileUIModule.provideWalletWebAnalytics(kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalletWebAnalytics m521get() {
        return provideWalletWebAnalytics(this.module, (k) this.analyticsHelperProvider.get());
    }
}
