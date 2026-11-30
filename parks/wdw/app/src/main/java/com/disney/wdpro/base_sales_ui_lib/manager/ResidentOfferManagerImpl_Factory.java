package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes34.dex */
public final class ResidentOfferManagerImpl_Factory implements jm0.e<ResidentOfferManagerImpl> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.profile_ui.manager.ProfileManager> profileManagerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;

    private ResidentOfferManagerImpl_Factory(jm0.j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<RemoteConfiguration> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.profileManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static ResidentOfferManagerImpl_Factory create(jm0.j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<RemoteConfiguration> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new ResidentOfferManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ResidentOfferManagerImpl newInstance(com.disney.wdpro.profile_ui.manager.ProfileManager profileManager, AuthenticationManager authenticationManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new ResidentOfferManagerImpl(profileManager, authenticationManager, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResidentOfferManagerImpl m16get() {
        return newInstance((com.disney.wdpro.profile_ui.manager.ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
