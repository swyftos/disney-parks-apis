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
public final class DLREntitlementsManagerImpl_Factory implements tk0.e<DLREntitlementsManagerImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<CalendarDataManager> calendarDataManagerProvider;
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

    private DLREntitlementsManagerImpl_Factory(j<TicketsAndPassesConfiguration> jVar, j<UserApiClient> jVar2, j<ProfileManager> jVar3, j<TicketsAndPassesApiClient> jVar4, j<TicketsAndPassesTmsApiClient> jVar5, j<CalendarDataManager> jVar6, j<FriendsAndFamilyManager> jVar7, j<o> jVar8, j<x> jVar9, j<TnPClientServicesNewRelicCrashHelper> jVar10, j<AvatarApiClient> jVar11, j<com.disney.wdpro.httpclient.authentication.f> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14) {
        this.ticketsAndPassesConfigurationProvider = jVar;
        this.userApiClientProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.ticketsAndPassesApiClientProvider = jVar4;
        this.ticketsAndPassesTmsApiClientProvider = jVar5;
        this.calendarDataManagerProvider = jVar6;
        this.friendsAndFamilyManagerProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.timeProvider = jVar9;
        this.tnPClientServicesNewRelicCrashHelperProvider = jVar10;
        this.avatarApiClientProvider = jVar11;
        this.authenticationManagerProvider = jVar12;
        this.remoteConfigurationProvider = jVar13;
        this.appVersionUtilsProvider = jVar14;
    }

    public static DLREntitlementsManagerImpl_Factory create(j<TicketsAndPassesConfiguration> jVar, j<UserApiClient> jVar2, j<ProfileManager> jVar3, j<TicketsAndPassesApiClient> jVar4, j<TicketsAndPassesTmsApiClient> jVar5, j<CalendarDataManager> jVar6, j<FriendsAndFamilyManager> jVar7, j<o> jVar8, j<x> jVar9, j<TnPClientServicesNewRelicCrashHelper> jVar10, j<AvatarApiClient> jVar11, j<com.disney.wdpro.httpclient.authentication.f> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14) {
        return new DLREntitlementsManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static DLREntitlementsManagerImpl newInstance(TicketsAndPassesConfiguration ticketsAndPassesConfiguration, UserApiClient userApiClient, ProfileManager profileManager, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, CalendarDataManager calendarDataManager, FriendsAndFamilyManager friendsAndFamilyManager, o oVar, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, AvatarApiClient avatarApiClient, com.disney.wdpro.httpclient.authentication.f fVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new DLREntitlementsManagerImpl(ticketsAndPassesConfiguration, userApiClient, profileManager, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, calendarDataManager, friendsAndFamilyManager, oVar, xVar, tnPClientServicesNewRelicCrashHelper, avatarApiClient, fVar, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DLREntitlementsManagerImpl m53get() {
        return newInstance((TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (TicketsAndPassesApiClient) this.ticketsAndPassesApiClientProvider.get(), (TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (CalendarDataManager) this.calendarDataManagerProvider.get(), (FriendsAndFamilyManager) this.friendsAndFamilyManagerProvider.get(), (o) this.crashHelperProvider.get(), (x) this.timeProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.tnPClientServicesNewRelicCrashHelperProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
