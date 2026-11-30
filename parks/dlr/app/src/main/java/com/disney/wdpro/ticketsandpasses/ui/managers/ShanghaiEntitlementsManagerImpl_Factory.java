package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManager;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ShanghaiEntitlementsManagerImpl_Factory implements tk0.e<ShanghaiEntitlementsManagerImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<o> crashHelperProvider;
    private final j<FriendsAndFamilyManager> friendsAndFamilyManagerProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketsAndPassesApiClient> ticketsAndPassesApiClientProvider;
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final j<TicketsAndPassesTmsApiClient> ticketsAndPassesTmsApiClientProvider;
    private final j<x> timeProvider;
    private final j<TnPClientServicesNewRelicCrashHelper> tnPClientServicesNewRelicCrashHelperProvider;
    private final j<UserApiClient> userApiClientProvider;

    private ShanghaiEntitlementsManagerImpl_Factory(j<UserApiClient> jVar, j<ProfileManager> jVar2, j<TicketsAndPassesApiClient> jVar3, j<TicketsAndPassesTmsApiClient> jVar4, j<FriendsAndFamilyManager> jVar5, j<o> jVar6, j<TicketsAndPassesConfiguration> jVar7, j<x> jVar8, j<TnPClientServicesNewRelicCrashHelper> jVar9, j<AvatarApiClient> jVar10, j<com.disney.wdpro.httpclient.authentication.f> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.commons.utils.a> jVar13) {
        this.userApiClientProvider = jVar;
        this.profileManagerProvider = jVar2;
        this.ticketsAndPassesApiClientProvider = jVar3;
        this.ticketsAndPassesTmsApiClientProvider = jVar4;
        this.friendsAndFamilyManagerProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.ticketsAndPassesConfigurationProvider = jVar7;
        this.timeProvider = jVar8;
        this.tnPClientServicesNewRelicCrashHelperProvider = jVar9;
        this.avatarApiClientProvider = jVar10;
        this.authenticationManagerProvider = jVar11;
        this.remoteConfigurationProvider = jVar12;
        this.appVersionUtilsProvider = jVar13;
    }

    public static ShanghaiEntitlementsManagerImpl_Factory create(j<UserApiClient> jVar, j<ProfileManager> jVar2, j<TicketsAndPassesApiClient> jVar3, j<TicketsAndPassesTmsApiClient> jVar4, j<FriendsAndFamilyManager> jVar5, j<o> jVar6, j<TicketsAndPassesConfiguration> jVar7, j<x> jVar8, j<TnPClientServicesNewRelicCrashHelper> jVar9, j<AvatarApiClient> jVar10, j<com.disney.wdpro.httpclient.authentication.f> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.commons.utils.a> jVar13) {
        return new ShanghaiEntitlementsManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static ShanghaiEntitlementsManagerImpl newInstance(UserApiClient userApiClient, ProfileManager profileManager, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, FriendsAndFamilyManager friendsAndFamilyManager, o oVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, AvatarApiClient avatarApiClient, com.disney.wdpro.httpclient.authentication.f fVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new ShanghaiEntitlementsManagerImpl(userApiClient, profileManager, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, friendsAndFamilyManager, oVar, ticketsAndPassesConfiguration, xVar, tnPClientServicesNewRelicCrashHelper, avatarApiClient, fVar, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShanghaiEntitlementsManagerImpl m58get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (TicketsAndPassesApiClient) this.ticketsAndPassesApiClientProvider.get(), (TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (FriendsAndFamilyManager) this.friendsAndFamilyManagerProvider.get(), (o) this.crashHelperProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (x) this.timeProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.tnPClientServicesNewRelicCrashHelperProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
