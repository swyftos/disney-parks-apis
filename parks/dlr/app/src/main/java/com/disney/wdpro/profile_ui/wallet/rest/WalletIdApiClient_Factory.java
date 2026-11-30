package com.disney.wdpro.profile_ui.wallet.rest;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class WalletIdApiClient_Factory implements e<WalletIdApiClient> {
    private final j<y> oAuthApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<ProfileConfiguration> profileConfigProvider;

    private WalletIdApiClient_Factory(j<y> jVar, j<ProfileConfiguration> jVar2, j<n> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.profileConfigProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static WalletIdApiClient_Factory create(j<y> jVar, j<ProfileConfiguration> jVar2, j<n> jVar3) {
        return new WalletIdApiClient_Factory(jVar, jVar2, jVar3);
    }

    public static WalletIdApiClient newInstance(y yVar, ProfileConfiguration profileConfiguration, n nVar) {
        return new WalletIdApiClient(yVar, profileConfiguration, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalletIdApiClient m562get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (ProfileConfiguration) this.profileConfigProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
