package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseNavigationMachineProvider;
import com.disney.wdpro.ma.orion.ui.pricing_segments.mapper.OrionListOfSegmentsToMAPricingSegmentsNavDataMapper;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseFlowActivity_MembersInjector implements sk0.b<OrionGeniePlusV2PurchaseFlowActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<OrionDomainGuestModelToUiGuestModelMapper> guestModelMapperProvider;
    private final j<OrionListOfSegmentsToMAPricingSegmentsNavDataMapper> listOfSegmentsMapperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<MANavigationIconFactory> navigationIconFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<OrionGeniePlusV2PurchaseNavigationMachineProvider> navigationMachineProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;
    private final j<MAViewModelFactory<OrionGeniePlusV2PurchaseFlowViewModel>> viewModelFactoryProvider;

    private OrionGeniePlusV2PurchaseFlowActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MAViewModelFactory<OrionGeniePlusV2PurchaseFlowViewModel>> jVar13, j<MANavigationIconFactory> jVar14, j<UniversalCheckoutDataManager> jVar15, j<OrionGlobalCtaAnalyticsHelper> jVar16, j<OrionGeniePlusV2PurchaseNavigationMachineProvider> jVar17, j<OrionDomainGuestModelToUiGuestModelMapper> jVar18, j<OrionListOfSegmentsToMAPricingSegmentsNavDataMapper> jVar19) {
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
        this.viewModelFactoryProvider = jVar13;
        this.navigationIconFactoryProvider = jVar14;
        this.universalCheckoutDataManagerProvider = jVar15;
        this.globalCtaAnalyticsHelperProvider = jVar16;
        this.navigationMachineProvider = jVar17;
        this.guestModelMapperProvider = jVar18;
        this.listOfSegmentsMapperProvider = jVar19;
    }

    public static sk0.b<OrionGeniePlusV2PurchaseFlowActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MAViewModelFactory<OrionGeniePlusV2PurchaseFlowViewModel>> jVar13, j<MANavigationIconFactory> jVar14, j<UniversalCheckoutDataManager> jVar15, j<OrionGlobalCtaAnalyticsHelper> jVar16, j<OrionGeniePlusV2PurchaseNavigationMachineProvider> jVar17, j<OrionDomainGuestModelToUiGuestModelMapper> jVar18, j<OrionListOfSegmentsToMAPricingSegmentsNavDataMapper> jVar19) {
        return new OrionGeniePlusV2PurchaseFlowActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static void injectGlobalCtaAnalyticsHelper(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        orionGeniePlusV2PurchaseFlowActivity.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public static void injectGuestModelMapper(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity, OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper) {
        orionGeniePlusV2PurchaseFlowActivity.guestModelMapper = orionDomainGuestModelToUiGuestModelMapper;
    }

    public static void injectListOfSegmentsMapper(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity, OrionListOfSegmentsToMAPricingSegmentsNavDataMapper orionListOfSegmentsToMAPricingSegmentsNavDataMapper) {
        orionGeniePlusV2PurchaseFlowActivity.listOfSegmentsMapper = orionListOfSegmentsToMAPricingSegmentsNavDataMapper;
    }

    public static void injectNavigationIconFactory(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity, MANavigationIconFactory mANavigationIconFactory) {
        orionGeniePlusV2PurchaseFlowActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public static void injectNavigationMachineProvider(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity, OrionGeniePlusV2PurchaseNavigationMachineProvider orionGeniePlusV2PurchaseNavigationMachineProvider) {
        orionGeniePlusV2PurchaseFlowActivity.navigationMachineProvider = orionGeniePlusV2PurchaseNavigationMachineProvider;
    }

    public static void injectUniversalCheckoutDataManager(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        orionGeniePlusV2PurchaseFlowActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public static void injectViewModelFactory(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity, MAViewModelFactory<OrionGeniePlusV2PurchaseFlowViewModel> mAViewModelFactory) {
        orionGeniePlusV2PurchaseFlowActivity.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity) {
        com.disney.wdpro.commons.e.e(orionGeniePlusV2PurchaseFlowActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(orionGeniePlusV2PurchaseFlowActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(orionGeniePlusV2PurchaseFlowActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(orionGeniePlusV2PurchaseFlowActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(orionGeniePlusV2PurchaseFlowActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(orionGeniePlusV2PurchaseFlowActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(orionGeniePlusV2PurchaseFlowActivity, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(orionGeniePlusV2PurchaseFlowActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(orionGeniePlusV2PurchaseFlowActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(orionGeniePlusV2PurchaseFlowActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(orionGeniePlusV2PurchaseFlowActivity, (x) this.timeProvider.get());
        g.a(orionGeniePlusV2PurchaseFlowActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(orionGeniePlusV2PurchaseFlowActivity, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectNavigationIconFactory(orionGeniePlusV2PurchaseFlowActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
        injectUniversalCheckoutDataManager(orionGeniePlusV2PurchaseFlowActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectGlobalCtaAnalyticsHelper(orionGeniePlusV2PurchaseFlowActivity, (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
        injectNavigationMachineProvider(orionGeniePlusV2PurchaseFlowActivity, (OrionGeniePlusV2PurchaseNavigationMachineProvider) this.navigationMachineProvider.get());
        injectGuestModelMapper(orionGeniePlusV2PurchaseFlowActivity, (OrionDomainGuestModelToUiGuestModelMapper) this.guestModelMapperProvider.get());
        injectListOfSegmentsMapper(orionGeniePlusV2PurchaseFlowActivity, (OrionListOfSegmentsToMAPricingSegmentsNavDataMapper) this.listOfSegmentsMapperProvider.get());
    }
}
