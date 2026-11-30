package com.disney.wdpro.secommerce.ui.activities;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.mvp.presenters.SpecialEventsTicketPresenter;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventTicketsActivity_MembersInjector implements sk0.b<SpecialEventTicketsActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<CommerceCheckoutEnvironment> commerceCheckoutEnvironmentProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<o> crashHelperProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager> hybridGlobalResourceManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;
    private final j<SpecialEventCommerceDataManager> specialEventCommerceDataManagerProvider;
    private final j<SpecialEventCommerceResourceProvider> specialEventCommerceResourceProvider;
    private final j<SpecialEventsTicketPresenter> specialEventsTicketPresenterProvider;
    private final j<x> timeProvider;
    private final j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private SpecialEventTicketsActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<SpecialEventCommerceResourceProvider> jVar13, j<SpecialEventsTicketPresenter> jVar14, j<SpecialEventCommerceConfiguration> jVar15, j<RemoteConfiguration> jVar16, j<com.disney.wdpro.commons.utils.a> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<CommerceCheckoutEnvironment> jVar19, j<UniversalCheckoutDataManager> jVar20, j<CommerceHybridConfiguration> jVar21, j<SpecialEventCommerceDataManager> jVar22, j<CBCommerceSpecialEventsManager> jVar23, j<GlobalResourceManager> jVar24, j<com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager> jVar25) {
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
        this.specialEventCommerceResourceProvider = jVar13;
        this.specialEventsTicketPresenterProvider = jVar14;
        this.specialEventCommerceConfigurationProvider = jVar15;
        this.remoteConfigurationProvider = jVar16;
        this.appVersionUtilsProvider = jVar17;
        this.unifiedCheckoutSecretConfigProvider = jVar18;
        this.commerceCheckoutEnvironmentProvider = jVar19;
        this.universalCheckoutDataManagerProvider = jVar20;
        this.commerceHybridConfigurationProvider = jVar21;
        this.specialEventCommerceDataManagerProvider = jVar22;
        this.cbCommerceSpecialEventsManagerProvider = jVar23;
        this.globalResourceManagerProvider = jVar24;
        this.hybridGlobalResourceManagerProvider = jVar25;
    }

    public static sk0.b<SpecialEventTicketsActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<SpecialEventCommerceResourceProvider> jVar13, j<SpecialEventsTicketPresenter> jVar14, j<SpecialEventCommerceConfiguration> jVar15, j<RemoteConfiguration> jVar16, j<com.disney.wdpro.commons.utils.a> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<CommerceCheckoutEnvironment> jVar19, j<UniversalCheckoutDataManager> jVar20, j<CommerceHybridConfiguration> jVar21, j<SpecialEventCommerceDataManager> jVar22, j<CBCommerceSpecialEventsManager> jVar23, j<GlobalResourceManager> jVar24, j<com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager> jVar25) {
        return new SpecialEventTicketsActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25);
    }

    public static void injectAppVersionUtils(SpecialEventTicketsActivity specialEventTicketsActivity, com.disney.wdpro.commons.utils.a aVar) {
        specialEventTicketsActivity.appVersionUtils = aVar;
    }

    public static void injectCbCommerceSpecialEventsManager(SpecialEventTicketsActivity specialEventTicketsActivity, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        specialEventTicketsActivity.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
    }

    public static void injectCommerceCheckoutEnvironment(SpecialEventTicketsActivity specialEventTicketsActivity, CommerceCheckoutEnvironment commerceCheckoutEnvironment) {
        specialEventTicketsActivity.commerceCheckoutEnvironment = commerceCheckoutEnvironment;
    }

    public static void injectCommerceHybridConfiguration(SpecialEventTicketsActivity specialEventTicketsActivity, CommerceHybridConfiguration commerceHybridConfiguration) {
        specialEventTicketsActivity.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectGlobalResourceManager(SpecialEventTicketsActivity specialEventTicketsActivity, GlobalResourceManager globalResourceManager) {
        specialEventTicketsActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectHybridGlobalResourceManager(SpecialEventTicketsActivity specialEventTicketsActivity, com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager globalResourceManager) {
        specialEventTicketsActivity.hybridGlobalResourceManager = globalResourceManager;
    }

    public static void injectRemoteConfiguration(SpecialEventTicketsActivity specialEventTicketsActivity, RemoteConfiguration remoteConfiguration) {
        specialEventTicketsActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectSpecialEventCommerceConfiguration(SpecialEventTicketsActivity specialEventTicketsActivity, SpecialEventCommerceConfiguration specialEventCommerceConfiguration) {
        specialEventTicketsActivity.specialEventCommerceConfiguration = specialEventCommerceConfiguration;
    }

    public static void injectSpecialEventCommerceDataManager(SpecialEventTicketsActivity specialEventTicketsActivity, SpecialEventCommerceDataManager specialEventCommerceDataManager) {
        specialEventTicketsActivity.specialEventCommerceDataManager = specialEventCommerceDataManager;
    }

    public static void injectSpecialEventCommerceResourceProvider(SpecialEventTicketsActivity specialEventTicketsActivity, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider) {
        specialEventTicketsActivity.specialEventCommerceResourceProvider = specialEventCommerceResourceProvider;
    }

    public static void injectSpecialEventsTicketPresenter(SpecialEventTicketsActivity specialEventTicketsActivity, SpecialEventsTicketPresenter specialEventsTicketPresenter) {
        specialEventTicketsActivity.specialEventsTicketPresenter = specialEventsTicketPresenter;
    }

    public static void injectUnifiedCheckoutSecretConfig(SpecialEventTicketsActivity specialEventTicketsActivity, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig) {
        specialEventTicketsActivity.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
    }

    public static void injectUniversalCheckoutDataManager(SpecialEventTicketsActivity specialEventTicketsActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        specialEventTicketsActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(SpecialEventTicketsActivity specialEventTicketsActivity) {
        e.e(specialEventTicketsActivity, (StickyEventBus) this.busProvider.get());
        e.d(specialEventTicketsActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(specialEventTicketsActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(specialEventTicketsActivity, (k) this.analyticsHelperProvider.get());
        e.f(specialEventTicketsActivity, (o) this.crashHelperProvider.get());
        e.a(specialEventTicketsActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(specialEventTicketsActivity, (f) this.androidInjectorProvider.get());
        e.h(specialEventTicketsActivity, (Optional) this.screenReporterProvider.get());
        e.i(specialEventTicketsActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(specialEventTicketsActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(specialEventTicketsActivity, (x) this.timeProvider.get());
        g.a(specialEventTicketsActivity, (i0) this.navigationBarStrategyProvider.get());
        injectSpecialEventCommerceResourceProvider(specialEventTicketsActivity, (SpecialEventCommerceResourceProvider) this.specialEventCommerceResourceProvider.get());
        injectSpecialEventsTicketPresenter(specialEventTicketsActivity, (SpecialEventsTicketPresenter) this.specialEventsTicketPresenterProvider.get());
        injectSpecialEventCommerceConfiguration(specialEventTicketsActivity, (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get());
        injectRemoteConfiguration(specialEventTicketsActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(specialEventTicketsActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectUnifiedCheckoutSecretConfig(specialEventTicketsActivity, (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get());
        injectCommerceCheckoutEnvironment(specialEventTicketsActivity, (CommerceCheckoutEnvironment) this.commerceCheckoutEnvironmentProvider.get());
        injectUniversalCheckoutDataManager(specialEventTicketsActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectCommerceHybridConfiguration(specialEventTicketsActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectSpecialEventCommerceDataManager(specialEventTicketsActivity, (SpecialEventCommerceDataManager) this.specialEventCommerceDataManagerProvider.get());
        injectCbCommerceSpecialEventsManager(specialEventTicketsActivity, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
        injectGlobalResourceManager(specialEventTicketsActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        injectHybridGlobalResourceManager(specialEventTicketsActivity, (com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager) this.hybridGlobalResourceManagerProvider.get());
    }
}
