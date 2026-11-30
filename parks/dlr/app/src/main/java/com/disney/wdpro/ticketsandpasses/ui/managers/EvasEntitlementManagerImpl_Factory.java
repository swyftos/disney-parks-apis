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
public final class EvasEntitlementManagerImpl_Factory implements tk0.e<EvasEntitlementManagerImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<CalendarDataManager> calendarDataManagerProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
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

    private EvasEntitlementManagerImpl_Factory(j<UserApiClient> jVar, j<ProfileManager> jVar2, j<TicketsAndPassesApiClient> jVar3, j<TicketsAndPassesTmsApiClient> jVar4, j<CalendarDataManager> jVar5, j<FriendsAndFamilyManager> jVar6, j<o> jVar7, j<RemoteConfiguration> jVar8, j<com.disney.wdpro.commons.utils.a> jVar9, j<TicketsAndPassesConfiguration> jVar10, j<x> jVar11, j<TnPClientServicesNewRelicCrashHelper> jVar12, j<AvatarApiClient> jVar13, j<CouchbaseResourceManager> jVar14, j<com.disney.wdpro.httpclient.authentication.f> jVar15) {
        this.userApiClientProvider = jVar;
        this.profileManagerProvider = jVar2;
        this.ticketsAndPassesApiClientProvider = jVar3;
        this.ticketsAndPassesTmsApiClientProvider = jVar4;
        this.calendarDataManagerProvider = jVar5;
        this.friendsAndFamilyManagerProvider = jVar6;
        this.crashHelperProvider = jVar7;
        this.remoteConfigurationProvider = jVar8;
        this.appVersionUtilsProvider = jVar9;
        this.ticketsAndPassesConfigurationProvider = jVar10;
        this.timeProvider = jVar11;
        this.tnPClientServicesNewRelicCrashHelperProvider = jVar12;
        this.avatarApiClientProvider = jVar13;
        this.couchbaseResourceManagerProvider = jVar14;
        this.authenticationManagerProvider = jVar15;
    }

    public static EvasEntitlementManagerImpl_Factory create(j<UserApiClient> jVar, j<ProfileManager> jVar2, j<TicketsAndPassesApiClient> jVar3, j<TicketsAndPassesTmsApiClient> jVar4, j<CalendarDataManager> jVar5, j<FriendsAndFamilyManager> jVar6, j<o> jVar7, j<RemoteConfiguration> jVar8, j<com.disney.wdpro.commons.utils.a> jVar9, j<TicketsAndPassesConfiguration> jVar10, j<x> jVar11, j<TnPClientServicesNewRelicCrashHelper> jVar12, j<AvatarApiClient> jVar13, j<CouchbaseResourceManager> jVar14, j<com.disney.wdpro.httpclient.authentication.f> jVar15) {
        return new EvasEntitlementManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static EvasEntitlementManagerImpl newInstance(UserApiClient userApiClient, ProfileManager profileManager, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, CalendarDataManager calendarDataManager, FriendsAndFamilyManager friendsAndFamilyManager, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, AvatarApiClient avatarApiClient, CouchbaseResourceManager couchbaseResourceManager, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new EvasEntitlementManagerImpl(userApiClient, profileManager, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, calendarDataManager, friendsAndFamilyManager, oVar, remoteConfiguration, aVar, ticketsAndPassesConfiguration, xVar, tnPClientServicesNewRelicCrashHelper, avatarApiClient, couchbaseResourceManager, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EvasEntitlementManagerImpl m54get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (TicketsAndPassesApiClient) this.ticketsAndPassesApiClientProvider.get(), (TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (CalendarDataManager) this.calendarDataManagerProvider.get(), (FriendsAndFamilyManager) this.friendsAndFamilyManagerProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (x) this.timeProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.tnPClientServicesNewRelicCrashHelperProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
