package com.disney.wdpro.commerce_hybrid_ui.dine.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.dine.utils.ForbiddenCountriesHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;
import vm.a;

/* JADX INFO: loaded from: classes35.dex */
public final class DineHybridActivity_MembersInjector implements b<DineHybridActivity> {
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<ForbiddenCountriesHelper> forbiddenCountriesHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private DineHybridActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<ProfileConfiguration> jVar15, j<UniversalCheckoutDataManager> jVar16, j<CommerceHybridEnvironment> jVar17, j<com.disney.wdpro.commons.j> jVar18, j<CommerceHybridConfiguration> jVar19, j<ForbiddenCountriesHelper> jVar20) {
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
        this.remoteConfigurationProvider = jVar13;
        this.appVersionUtilsProvider = jVar14;
        this.profileConfigurationProvider = jVar15;
        this.universalCheckoutDataManagerProvider = jVar16;
        this.environmentProvider = jVar17;
        this.commonsEnvironmentProvider = jVar18;
        this.commerceHybridConfigurationProvider = jVar19;
        this.forbiddenCountriesHelperProvider = jVar20;
    }

    public static b<DineHybridActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<ProfileConfiguration> jVar15, j<UniversalCheckoutDataManager> jVar16, j<CommerceHybridEnvironment> jVar17, j<com.disney.wdpro.commons.j> jVar18, j<CommerceHybridConfiguration> jVar19, j<ForbiddenCountriesHelper> jVar20) {
        return new DineHybridActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static void injectAppVersionUtils(DineHybridActivity dineHybridActivity, com.disney.wdpro.commons.utils.a aVar) {
        dineHybridActivity.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridConfiguration(DineHybridActivity dineHybridActivity, CommerceHybridConfiguration commerceHybridConfiguration) {
        dineHybridActivity.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectCommonsEnvironment(DineHybridActivity dineHybridActivity, com.disney.wdpro.commons.j jVar) {
        dineHybridActivity.commonsEnvironment = jVar;
    }

    public static void injectEnvironment(DineHybridActivity dineHybridActivity, CommerceHybridEnvironment commerceHybridEnvironment) {
        dineHybridActivity.environment = commerceHybridEnvironment;
    }

    public static void injectForbiddenCountriesHelper(DineHybridActivity dineHybridActivity, ForbiddenCountriesHelper forbiddenCountriesHelper) {
        dineHybridActivity.forbiddenCountriesHelper = forbiddenCountriesHelper;
    }

    public static void injectProfileConfiguration(DineHybridActivity dineHybridActivity, ProfileConfiguration profileConfiguration) {
        dineHybridActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectRemoteConfiguration(DineHybridActivity dineHybridActivity, RemoteConfiguration remoteConfiguration) {
        dineHybridActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUniversalCheckoutDataManager(DineHybridActivity dineHybridActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        dineHybridActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(DineHybridActivity dineHybridActivity) {
        e.e(dineHybridActivity, (StickyEventBus) this.busProvider.get());
        e.d(dineHybridActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(dineHybridActivity, (c.b) this.navigationListenerProvider.get());
        e.b(dineHybridActivity, (k) this.analyticsHelperProvider.get());
        e.f(dineHybridActivity, (o) this.crashHelperProvider.get());
        e.a(dineHybridActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(dineHybridActivity, (f) this.androidInjectorProvider.get());
        e.h(dineHybridActivity, (Optional) this.screenReporterProvider.get());
        e.i(dineHybridActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(dineHybridActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(dineHybridActivity, (x) this.timeProvider.get());
        g.a(dineHybridActivity, (i0) this.navigationBarStrategyProvider.get());
        injectRemoteConfiguration(dineHybridActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(dineHybridActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectProfileConfiguration(dineHybridActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectUniversalCheckoutDataManager(dineHybridActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectEnvironment(dineHybridActivity, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectCommonsEnvironment(dineHybridActivity, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectCommerceHybridConfiguration(dineHybridActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectForbiddenCountriesHelper(dineHybridActivity, (ForbiddenCountriesHelper) this.forbiddenCountriesHelperProvider.get());
    }
}
