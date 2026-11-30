package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ProfileUIModule_ProvideWalletWebAnalyticsFactory implements e<WalletWebAnalytics> {
    private final j<qm.j> analyticsHelperProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvideWalletWebAnalyticsFactory(ProfileUIModule profileUIModule, j<qm.j> jVar) {
        this.module = profileUIModule;
        this.analyticsHelperProvider = jVar;
    }

    public static ProfileUIModule_ProvideWalletWebAnalyticsFactory create(ProfileUIModule profileUIModule, j<qm.j> jVar) {
        return new ProfileUIModule_ProvideWalletWebAnalyticsFactory(profileUIModule, jVar);
    }

    public static WalletWebAnalytics provideWalletWebAnalytics(ProfileUIModule profileUIModule, qm.j jVar) {
        return (WalletWebAnalytics) i.e(profileUIModule.provideWalletWebAnalytics(jVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalletWebAnalytics m35get() {
        return provideWalletWebAnalytics(this.module, (qm.j) this.analyticsHelperProvider.get());
    }
}
