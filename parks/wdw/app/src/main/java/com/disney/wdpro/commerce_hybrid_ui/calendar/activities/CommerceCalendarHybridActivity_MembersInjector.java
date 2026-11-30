package com.disney.wdpro.commerce_hybrid_ui.calendar.activities;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.calendar.managers.CommerceCalendarHybridDataManager;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class CommerceCalendarHybridActivity_MembersInjector implements im0.b<CommerceCalendarHybridActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceCalendarHybridDataManager> commerceCalendarHybridDataManagerProvider;
    private final j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private CommerceCalendarHybridActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k> jVar13, j<CommerceHybridEnvironment> jVar14, j<ProfileConfiguration> jVar15, j<CommerceCalendarHybridDataManager> jVar16, j<ProfileManager> jVar17, j<CommerceHybridSecretConfig> jVar18, j<GlobalResourceManager> jVar19) {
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
        this.commerceCalendarHybridDataManagerProvider = jVar16;
        this.profileManagerProvider = jVar17;
        this.commerceHybridSecretConfigProvider = jVar18;
        this.globalResourceManagerProvider = jVar19;
    }

    public static im0.b<CommerceCalendarHybridActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k> jVar13, j<CommerceHybridEnvironment> jVar14, j<ProfileConfiguration> jVar15, j<CommerceCalendarHybridDataManager> jVar16, j<ProfileManager> jVar17, j<CommerceHybridSecretConfig> jVar18, j<GlobalResourceManager> jVar19) {
        return new CommerceCalendarHybridActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static void injectAnalyticsHelper(CommerceCalendarHybridActivity commerceCalendarHybridActivity, k kVar) {
        commerceCalendarHybridActivity.analyticsHelper = kVar;
    }

    public static void injectCommerceCalendarHybridDataManager(CommerceCalendarHybridActivity commerceCalendarHybridActivity, CommerceCalendarHybridDataManager commerceCalendarHybridDataManager) {
        commerceCalendarHybridActivity.commerceCalendarHybridDataManager = commerceCalendarHybridDataManager;
    }

    public static void injectCommerceHybridSecretConfig(CommerceCalendarHybridActivity commerceCalendarHybridActivity, CommerceHybridSecretConfig commerceHybridSecretConfig) {
        commerceCalendarHybridActivity.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public static void injectEnvironment(CommerceCalendarHybridActivity commerceCalendarHybridActivity, CommerceHybridEnvironment commerceHybridEnvironment) {
        commerceCalendarHybridActivity.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(CommerceCalendarHybridActivity commerceCalendarHybridActivity, GlobalResourceManager globalResourceManager) {
        commerceCalendarHybridActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectProfileConfiguration(CommerceCalendarHybridActivity commerceCalendarHybridActivity, ProfileConfiguration profileConfiguration) {
        commerceCalendarHybridActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectProfileManager(CommerceCalendarHybridActivity commerceCalendarHybridActivity, ProfileManager profileManager) {
        commerceCalendarHybridActivity.profileManager = profileManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(CommerceCalendarHybridActivity commerceCalendarHybridActivity) {
        com.disney.wdpro.commons.e.e(commerceCalendarHybridActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(commerceCalendarHybridActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(commerceCalendarHybridActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(commerceCalendarHybridActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(commerceCalendarHybridActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(commerceCalendarHybridActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(commerceCalendarHybridActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(commerceCalendarHybridActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(commerceCalendarHybridActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(commerceCalendarHybridActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(commerceCalendarHybridActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(commerceCalendarHybridActivity, (i0) this.navigationBarStrategyProvider.get());
        injectAnalyticsHelper(commerceCalendarHybridActivity, (k) this.analyticsHelperProvider2.get());
        injectEnvironment(commerceCalendarHybridActivity, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectProfileConfiguration(commerceCalendarHybridActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectCommerceCalendarHybridDataManager(commerceCalendarHybridActivity, (CommerceCalendarHybridDataManager) this.commerceCalendarHybridDataManagerProvider.get());
        injectProfileManager(commerceCalendarHybridActivity, (ProfileManager) this.profileManagerProvider.get());
        injectCommerceHybridSecretConfig(commerceCalendarHybridActivity, (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get());
        injectGlobalResourceManager(commerceCalendarHybridActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
