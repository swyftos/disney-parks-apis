package com.disney.wdpro.profile_ui.wallet.web;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.profile_ui.wallet.rest.WalletIdApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class WalletUIWebManager_Factory implements e<WalletUIWebManager> {
    private final j<k> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<a> disneyLocaleProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<ProfileConfiguration> profileConfigProvider;
    private final j<WalletIdApiClient> walletIdApiClientProvider;
    private final j<WalletWebAnalytics> walletWebAnalyticsProvider;

    private WalletUIWebManager_Factory(j<Context> jVar, j<WalletIdApiClient> jVar2, j<ProfileConfiguration> jVar3, j<IdentityManager> jVar4, j<k> jVar5, j<WalletWebAnalytics> jVar6, j<a> jVar7) {
        this.contextProvider = jVar;
        this.walletIdApiClientProvider = jVar2;
        this.profileConfigProvider = jVar3;
        this.identityManagerProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.walletWebAnalyticsProvider = jVar6;
        this.disneyLocaleProvider = jVar7;
    }

    public static WalletUIWebManager_Factory create(j<Context> jVar, j<WalletIdApiClient> jVar2, j<ProfileConfiguration> jVar3, j<IdentityManager> jVar4, j<k> jVar5, j<WalletWebAnalytics> jVar6, j<a> jVar7) {
        return new WalletUIWebManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static WalletUIWebManager newInstance(Context context, WalletIdApiClient walletIdApiClient, ProfileConfiguration profileConfiguration, IdentityManager identityManager, k kVar, WalletWebAnalytics walletWebAnalytics, a aVar) {
        return new WalletUIWebManager(context, walletIdApiClient, profileConfiguration, identityManager, kVar, walletWebAnalytics, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalletUIWebManager m563get() {
        return newInstance((Context) this.contextProvider.get(), (WalletIdApiClient) this.walletIdApiClientProvider.get(), (ProfileConfiguration) this.profileConfigProvider.get(), (IdentityManager) this.identityManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (WalletWebAnalytics) this.walletWebAnalyticsProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
