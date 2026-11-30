package com.disney.wdpro.profile_ui.wallet.web;

import android.content.Context;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.profile_ui.wallet.rest.WalletIdApiClient;
import dl0.e;
import dl0.j;
import so.a;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class WalletUIWebManager_Factory implements e<WalletUIWebManager> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<a> disneyLocaleProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<ProfileConfiguration> profileConfigProvider;
    private final j<WalletIdApiClient> walletIdApiClientProvider;
    private final j<WalletWebAnalytics> walletWebAnalyticsProvider;

    private WalletUIWebManager_Factory(j<Context> jVar, j<WalletIdApiClient> jVar2, j<ProfileConfiguration> jVar3, j<IdentityManager> jVar4, j<qm.j> jVar5, j<WalletWebAnalytics> jVar6, j<a> jVar7) {
        this.contextProvider = jVar;
        this.walletIdApiClientProvider = jVar2;
        this.profileConfigProvider = jVar3;
        this.identityManagerProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.walletWebAnalyticsProvider = jVar6;
        this.disneyLocaleProvider = jVar7;
    }

    public static WalletUIWebManager_Factory create(j<Context> jVar, j<WalletIdApiClient> jVar2, j<ProfileConfiguration> jVar3, j<IdentityManager> jVar4, j<qm.j> jVar5, j<WalletWebAnalytics> jVar6, j<a> jVar7) {
        return new WalletUIWebManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static WalletUIWebManager newInstance(Context context, WalletIdApiClient walletIdApiClient, ProfileConfiguration profileConfiguration, IdentityManager identityManager, qm.j jVar, WalletWebAnalytics walletWebAnalytics, a aVar) {
        return new WalletUIWebManager(context, walletIdApiClient, profileConfiguration, identityManager, jVar, walletWebAnalytics, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalletUIWebManager m77get() {
        return newInstance((Context) this.contextProvider.get(), (WalletIdApiClient) this.walletIdApiClientProvider.get(), (ProfileConfiguration) this.profileConfigProvider.get(), (IdentityManager) this.identityManagerProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (WalletWebAnalytics) this.walletWebAnalyticsProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
