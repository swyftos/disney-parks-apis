package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class KPricingModalPresenter_Factory implements jm0.e<KPricingModalPresenter> {
    private final jm0.j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final jm0.j<ModificationsResourceProvider> modificationsResourceProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;

    private KPricingModalPresenter_Factory(jm0.j<Bus> jVar, jm0.j<x> jVar2, jm0.j<ModificationsResourceProvider> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar5, jm0.j<RemoteConfiguration> jVar6, jm0.j<UnifiedCheckoutSecretConfig> jVar7, jm0.j<com.disney.wdpro.analytics.a> jVar8, jm0.j<CouchbaseResourceManager> jVar9) {
        this.busProvider = jVar;
        this.timeProvider = jVar2;
        this.modificationsResourceProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.remoteConfigurationProvider = jVar6;
        this.unifiedCheckoutSecretConfigProvider = jVar7;
        this.abTestingHelperProvider = jVar8;
        this.couchbaseResourceManagerProvider = jVar9;
    }

    public static KPricingModalPresenter_Factory create(jm0.j<Bus> jVar, jm0.j<x> jVar2, jm0.j<ModificationsResourceProvider> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar5, jm0.j<RemoteConfiguration> jVar6, jm0.j<UnifiedCheckoutSecretConfig> jVar7, jm0.j<com.disney.wdpro.analytics.a> jVar8, jm0.j<CouchbaseResourceManager> jVar9) {
        return new KPricingModalPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static KPricingModalPresenter newInstance(Bus bus, x xVar, ModificationsResourceProvider modificationsResourceProvider, com.disney.wdpro.analytics.k kVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar, CouchbaseResourceManager couchbaseResourceManager) {
        return new KPricingModalPresenter(bus, xVar, modificationsResourceProvider, kVar, tnPClientServicesNewRelicCrashHelper, remoteConfiguration, unifiedCheckoutSecretConfig, aVar, couchbaseResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KPricingModalPresenter m71get() {
        return newInstance((Bus) this.busProvider.get(), (x) this.timeProvider.get(), (ModificationsResourceProvider) this.modificationsResourceProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get(), (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
    }
}
