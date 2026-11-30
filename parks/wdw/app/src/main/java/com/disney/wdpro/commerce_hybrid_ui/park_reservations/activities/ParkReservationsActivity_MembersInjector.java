package com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.managers.ParkReservationsDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class ParkReservationsActivity_MembersInjector implements im0.b<ParkReservationsActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ParkReservationsDataManager> parkReservationsDataManagerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private ParkReservationsActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k> jVar13, j<CommerceHybridEnvironment> jVar14, j<ProfileConfiguration> jVar15, j<ParkReservationsDataManager> jVar16, j<ProfileManager> jVar17, j<CommerceHybridConfiguration> jVar18, j<CommerceHybridSecretConfig> jVar19, j<RemoteConfiguration> jVar20, j<com.disney.wdpro.commons.utils.a> jVar21, j<GlobalResourceManager> jVar22) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.analyticsHelperProvider2 = jVar13;
        this.environmentProvider = jVar14;
        this.profileConfigurationProvider = jVar15;
        this.parkReservationsDataManagerProvider = jVar16;
        this.profileManagerProvider = jVar17;
        this.commerceHybridConfigurationProvider = jVar18;
        this.commerceHybridSecretConfigProvider = jVar19;
        this.remoteConfigurationProvider = jVar20;
        this.appVersionUtilsProvider = jVar21;
        this.globalResourceManagerProvider = jVar22;
    }

    public static im0.b<ParkReservationsActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k> jVar13, j<CommerceHybridEnvironment> jVar14, j<ProfileConfiguration> jVar15, j<ParkReservationsDataManager> jVar16, j<ProfileManager> jVar17, j<CommerceHybridConfiguration> jVar18, j<CommerceHybridSecretConfig> jVar19, j<RemoteConfiguration> jVar20, j<com.disney.wdpro.commons.utils.a> jVar21, j<GlobalResourceManager> jVar22) {
        return new ParkReservationsActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22);
    }

    public static void injectAnalyticsHelper(ParkReservationsActivity parkReservationsActivity, k kVar) {
        parkReservationsActivity.analyticsHelper = kVar;
    }

    public static void injectAppVersionUtils(ParkReservationsActivity parkReservationsActivity, com.disney.wdpro.commons.utils.a aVar) {
        parkReservationsActivity.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridConfiguration(ParkReservationsActivity parkReservationsActivity, CommerceHybridConfiguration commerceHybridConfiguration) {
        parkReservationsActivity.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectCommerceHybridSecretConfig(ParkReservationsActivity parkReservationsActivity, CommerceHybridSecretConfig commerceHybridSecretConfig) {
        parkReservationsActivity.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public static void injectEnvironment(ParkReservationsActivity parkReservationsActivity, CommerceHybridEnvironment commerceHybridEnvironment) {
        parkReservationsActivity.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(ParkReservationsActivity parkReservationsActivity, GlobalResourceManager globalResourceManager) {
        parkReservationsActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectParkReservationsDataManager(ParkReservationsActivity parkReservationsActivity, ParkReservationsDataManager parkReservationsDataManager) {
        parkReservationsActivity.parkReservationsDataManager = parkReservationsDataManager;
    }

    public static void injectProfileConfiguration(ParkReservationsActivity parkReservationsActivity, ProfileConfiguration profileConfiguration) {
        parkReservationsActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectProfileManager(ParkReservationsActivity parkReservationsActivity, ProfileManager profileManager) {
        parkReservationsActivity.profileManager = profileManager;
    }

    public static void injectRemoteConfiguration(ParkReservationsActivity parkReservationsActivity, RemoteConfiguration remoteConfiguration) {
        parkReservationsActivity.remoteConfiguration = remoteConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(ParkReservationsActivity parkReservationsActivity) {
        com.disney.wdpro.commons.e.e(parkReservationsActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(parkReservationsActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(parkReservationsActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(parkReservationsActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(parkReservationsActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(parkReservationsActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(parkReservationsActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(parkReservationsActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(parkReservationsActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(parkReservationsActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(parkReservationsActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(parkReservationsActivity, (i0) this.navigationBarStrategyProvider.get());
        injectAnalyticsHelper(parkReservationsActivity, (k) this.analyticsHelperProvider2.get());
        injectEnvironment(parkReservationsActivity, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectProfileConfiguration(parkReservationsActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectParkReservationsDataManager(parkReservationsActivity, (ParkReservationsDataManager) this.parkReservationsDataManagerProvider.get());
        injectProfileManager(parkReservationsActivity, (ProfileManager) this.profileManagerProvider.get());
        injectCommerceHybridConfiguration(parkReservationsActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectCommerceHybridSecretConfig(parkReservationsActivity, (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get());
        injectRemoteConfiguration(parkReservationsActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(parkReservationsActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectGlobalResourceManager(parkReservationsActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
