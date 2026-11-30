package com.disney.wdpro.ticketsandpasses.di;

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
import com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.EntitlementsManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideEntitlementsManagerFactory implements tk0.e<EntitlementsManager> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<CalendarDataManager> calendarDataManagerProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<FriendsAndFamilyManager> friendsAndFamilyManagerProvider;
    private final TicketsAndPassesModule module;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketsAndPassesApiClient> ticketsAndPassesApiClientProvider;
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final j<TicketsAndPassesTmsApiClient> ticketsAndPassesTmsApiClientProvider;
    private final j<x> timeProvider;
    private final j<TnPClientServicesNewRelicCrashHelper> tnPClientServicesNewRelicCrashHelperProvider;
    private final j<UserApiClient> userApiClientProvider;

    private TicketsAndPassesModule_ProvideEntitlementsManagerFactory(TicketsAndPassesModule ticketsAndPassesModule, j<TicketsAndPassesConfiguration> jVar, j<UserApiClient> jVar2, j<ProfileManager> jVar3, j<TicketsAndPassesApiClient> jVar4, j<TicketsAndPassesTmsApiClient> jVar5, j<CalendarDataManager> jVar6, j<FriendsAndFamilyManager> jVar7, j<o> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<x> jVar11, j<TnPClientServicesNewRelicCrashHelper> jVar12, j<AvatarApiClient> jVar13, j<CouchbaseResourceManager> jVar14, j<com.disney.wdpro.httpclient.authentication.f> jVar15) {
        this.module = ticketsAndPassesModule;
        this.ticketsAndPassesConfigurationProvider = jVar;
        this.userApiClientProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.ticketsAndPassesApiClientProvider = jVar4;
        this.ticketsAndPassesTmsApiClientProvider = jVar5;
        this.calendarDataManagerProvider = jVar6;
        this.friendsAndFamilyManagerProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
        this.timeProvider = jVar11;
        this.tnPClientServicesNewRelicCrashHelperProvider = jVar12;
        this.avatarApiClientProvider = jVar13;
        this.couchbaseResourceManagerProvider = jVar14;
        this.authenticationManagerProvider = jVar15;
    }

    public static TicketsAndPassesModule_ProvideEntitlementsManagerFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<TicketsAndPassesConfiguration> jVar, j<UserApiClient> jVar2, j<ProfileManager> jVar3, j<TicketsAndPassesApiClient> jVar4, j<TicketsAndPassesTmsApiClient> jVar5, j<CalendarDataManager> jVar6, j<FriendsAndFamilyManager> jVar7, j<o> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<x> jVar11, j<TnPClientServicesNewRelicCrashHelper> jVar12, j<AvatarApiClient> jVar13, j<CouchbaseResourceManager> jVar14, j<com.disney.wdpro.httpclient.authentication.f> jVar15) {
        return new TicketsAndPassesModule_ProvideEntitlementsManagerFactory(ticketsAndPassesModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static EntitlementsManager provideEntitlementsManager(TicketsAndPassesModule ticketsAndPassesModule, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, UserApiClient userApiClient, ProfileManager profileManager, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, CalendarDataManager calendarDataManager, FriendsAndFamilyManager friendsAndFamilyManager, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, AvatarApiClient avatarApiClient, CouchbaseResourceManager couchbaseResourceManager, com.disney.wdpro.httpclient.authentication.f fVar) {
        return (EntitlementsManager) tk0.i.e(ticketsAndPassesModule.provideEntitlementsManager(ticketsAndPassesConfiguration, userApiClient, profileManager, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, calendarDataManager, friendsAndFamilyManager, oVar, remoteConfiguration, aVar, xVar, tnPClientServicesNewRelicCrashHelper, avatarApiClient, couchbaseResourceManager, fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementsManager m25get() {
        return provideEntitlementsManager(this.module, (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (TicketsAndPassesApiClient) this.ticketsAndPassesApiClientProvider.get(), (TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (CalendarDataManager) this.calendarDataManagerProvider.get(), (FriendsAndFamilyManager) this.friendsAndFamilyManagerProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (x) this.timeProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.tnPClientServicesNewRelicCrashHelperProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
