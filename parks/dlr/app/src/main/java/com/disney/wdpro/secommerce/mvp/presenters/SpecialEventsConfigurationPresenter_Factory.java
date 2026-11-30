package com.disney.wdpro.secommerce.mvp.presenters;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventsConfigurationPresenter_Factory implements e<SpecialEventsConfigurationPresenter> {
    private final j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<Bus> busProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<SpecialEventsConfigurationInteractor> configurationInteractorProvider;
    private final j<SpecialEventCommerceConfiguration> configurationProvider;
    private final j<o> crashHelperProvider;
    private final j<SpecialEventCommerceDataManager> dataManagerProvider;
    private final j<DscribeInteractor> dscribeInteractorProvider;
    private final j<OfflineContentInteractor> offlineContentInteractorProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<SpecialEventCommerceResourceProvider> resourceProvider;
    private final j<x> timeProvider;
    private final j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;

    private SpecialEventsConfigurationPresenter_Factory(j<Bus> jVar, j<SpecialEventCommerceDataManager> jVar2, j<SpecialEventCommerceConfiguration> jVar3, j<SpecialEventsConfigurationInteractor> jVar4, j<OfflineContentInteractor> jVar5, j<DscribeInteractor> jVar6, j<SpecialEventCommerceResourceProvider> jVar7, j<CBCommerceSpecialEventsManager> jVar8, j<k> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<o> jVar12, j<UnifiedCheckoutSecretConfig> jVar13, j<com.disney.wdpro.analytics.a> jVar14, j<n> jVar15, j<x> jVar16) {
        this.busProvider = jVar;
        this.dataManagerProvider = jVar2;
        this.configurationProvider = jVar3;
        this.configurationInteractorProvider = jVar4;
        this.offlineContentInteractorProvider = jVar5;
        this.dscribeInteractorProvider = jVar6;
        this.resourceProvider = jVar7;
        this.cbCommerceSpecialEventsManagerProvider = jVar8;
        this.analyticsHelperProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.crashHelperProvider = jVar12;
        this.unifiedCheckoutSecretConfigProvider = jVar13;
        this.abTestingHelperProvider = jVar14;
        this.parkAppConfigurationProvider = jVar15;
        this.timeProvider = jVar16;
    }

    public static SpecialEventsConfigurationPresenter_Factory create(j<Bus> jVar, j<SpecialEventCommerceDataManager> jVar2, j<SpecialEventCommerceConfiguration> jVar3, j<SpecialEventsConfigurationInteractor> jVar4, j<OfflineContentInteractor> jVar5, j<DscribeInteractor> jVar6, j<SpecialEventCommerceResourceProvider> jVar7, j<CBCommerceSpecialEventsManager> jVar8, j<k> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<o> jVar12, j<UnifiedCheckoutSecretConfig> jVar13, j<com.disney.wdpro.analytics.a> jVar14, j<n> jVar15, j<x> jVar16) {
        return new SpecialEventsConfigurationPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static SpecialEventsConfigurationPresenter newInstance(Bus bus, SpecialEventCommerceDataManager specialEventCommerceDataManager, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventsConfigurationInteractor specialEventsConfigurationInteractor, OfflineContentInteractor offlineContentInteractor, DscribeInteractor dscribeInteractor, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager, k kVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, o oVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, n nVar, x xVar) {
        return new SpecialEventsConfigurationPresenter(bus, specialEventCommerceDataManager, specialEventCommerceConfiguration, specialEventsConfigurationInteractor, offlineContentInteractor, dscribeInteractor, specialEventCommerceResourceProvider, cBCommerceSpecialEventsManager, kVar, remoteConfiguration, aVar, oVar, unifiedCheckoutSecretConfig, aVar2, nVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsConfigurationPresenter m26get() {
        return newInstance((Bus) this.busProvider.get(), (SpecialEventCommerceDataManager) this.dataManagerProvider.get(), (SpecialEventCommerceConfiguration) this.configurationProvider.get(), (SpecialEventsConfigurationInteractor) this.configurationInteractorProvider.get(), (OfflineContentInteractor) this.offlineContentInteractorProvider.get(), (DscribeInteractor) this.dscribeInteractorProvider.get(), (SpecialEventCommerceResourceProvider) this.resourceProvider.get(), (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (o) this.crashHelperProvider.get(), (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get(), (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get(), (n) this.parkAppConfigurationProvider.get(), (x) this.timeProvider.get());
    }
}
