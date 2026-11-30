package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.commons.config.RemoteConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ResidentOfferManagerImpl_Factory implements tk0.e<ResidentOfferManagerImpl> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.profile_ui.manager.ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;

    private ResidentOfferManagerImpl_Factory(tk0.j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<RemoteConfiguration> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.profileManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static ResidentOfferManagerImpl_Factory create(tk0.j<com.disney.wdpro.profile_ui.manager.ProfileManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<RemoteConfiguration> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new ResidentOfferManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ResidentOfferManagerImpl newInstance(com.disney.wdpro.profile_ui.manager.ProfileManager profileManager, com.disney.wdpro.httpclient.authentication.f fVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new ResidentOfferManagerImpl(profileManager, fVar, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResidentOfferManagerImpl m246get() {
        return newInstance((com.disney.wdpro.profile_ui.manager.ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
