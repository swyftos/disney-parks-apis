package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class KTMSLinkManagerImpl_Factory implements e<KTMSLinkManagerImpl> {
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<TicketsAndPassesTmsApiClient> ticketsAndPassesTmsApiClientProvider;

    private KTMSLinkManagerImpl_Factory(j<TicketsAndPassesTmsApiClient> jVar, j<TnPClientServicesNewRelicCrashHelper> jVar2, j<ProfileManager> jVar3) {
        this.ticketsAndPassesTmsApiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.profileManagerProvider = jVar3;
    }

    public static KTMSLinkManagerImpl_Factory create(j<TicketsAndPassesTmsApiClient> jVar, j<TnPClientServicesNewRelicCrashHelper> jVar2, j<ProfileManager> jVar3) {
        return new KTMSLinkManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static KTMSLinkManagerImpl newInstance(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, ProfileManager profileManager) {
        return new KTMSLinkManagerImpl(ticketsAndPassesTmsApiClient, tnPClientServicesNewRelicCrashHelper, profileManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KTMSLinkManagerImpl m55get() {
        return newInstance((TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get(), (ProfileManager) this.profileManagerProvider.get());
    }
}
