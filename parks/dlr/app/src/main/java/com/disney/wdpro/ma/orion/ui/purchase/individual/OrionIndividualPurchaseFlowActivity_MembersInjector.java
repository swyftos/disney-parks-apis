package com.disney.wdpro.ma.orion.ui.purchase.individual;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.di.OrionIndividualPurchaseNavigationMachineProvider;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualPurchaseFlowActivity_MembersInjector implements sk0.b<OrionIndividualPurchaseFlowActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<MAFacilityRepositoryImpl> maFacilityRepositoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<MANavigationIconFactory> navigationIconFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<OrionIndividualPurchaseNavigationMachineProvider> navigationMachineProvider;
    private final j<MAViewModelFactory<OrionSelectTimePaymentFailureScreenRefreshViewModel>> paymentFailureviewModelFactoryProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;
    private final j<MAViewModelFactory<OrionPurchaseFlowViewModel>> viewModelFactoryProvider;

    private OrionIndividualPurchaseFlowActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MAViewModelFactory<OrionPurchaseFlowViewModel>> jVar13, j<MAViewModelFactory<OrionSelectTimePaymentFailureScreenRefreshViewModel>> jVar14, j<MANavigationIconFactory> jVar15, j<UniversalCheckoutDataManager> jVar16, j<OrionGlobalCtaAnalyticsHelper> jVar17, j<OrionIndividualPurchaseNavigationMachineProvider> jVar18, j<MAFacilityRepositoryImpl> jVar19) {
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
        this.paymentFailureviewModelFactoryProvider = jVar14;
        this.navigationIconFactoryProvider = jVar15;
        this.universalCheckoutDataManagerProvider = jVar16;
        this.globalCtaAnalyticsHelperProvider = jVar17;
        this.navigationMachineProvider = jVar18;
        this.maFacilityRepositoryProvider = jVar19;
    }

    public static sk0.b<OrionIndividualPurchaseFlowActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MAViewModelFactory<OrionPurchaseFlowViewModel>> jVar13, j<MAViewModelFactory<OrionSelectTimePaymentFailureScreenRefreshViewModel>> jVar14, j<MANavigationIconFactory> jVar15, j<UniversalCheckoutDataManager> jVar16, j<OrionGlobalCtaAnalyticsHelper> jVar17, j<OrionIndividualPurchaseNavigationMachineProvider> jVar18, j<MAFacilityRepositoryImpl> jVar19) {
        return new OrionIndividualPurchaseFlowActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static void injectGlobalCtaAnalyticsHelper(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        orionIndividualPurchaseFlowActivity.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public static void injectMaFacilityRepository(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity, MAFacilityRepositoryImpl mAFacilityRepositoryImpl) {
        orionIndividualPurchaseFlowActivity.maFacilityRepository = mAFacilityRepositoryImpl;
    }

    public static void injectNavigationIconFactory(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity, MANavigationIconFactory mANavigationIconFactory) {
        orionIndividualPurchaseFlowActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public static void injectNavigationMachineProvider(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity, OrionIndividualPurchaseNavigationMachineProvider orionIndividualPurchaseNavigationMachineProvider) {
        orionIndividualPurchaseFlowActivity.navigationMachineProvider = orionIndividualPurchaseNavigationMachineProvider;
    }

    public static void injectPaymentFailureviewModelFactory(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity, MAViewModelFactory<OrionSelectTimePaymentFailureScreenRefreshViewModel> mAViewModelFactory) {
        orionIndividualPurchaseFlowActivity.paymentFailureviewModelFactory = mAViewModelFactory;
    }

    public static void injectUniversalCheckoutDataManager(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        orionIndividualPurchaseFlowActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public static void injectViewModelFactory(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity, MAViewModelFactory<OrionPurchaseFlowViewModel> mAViewModelFactory) {
        orionIndividualPurchaseFlowActivity.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity) {
        com.disney.wdpro.commons.e.e(orionIndividualPurchaseFlowActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(orionIndividualPurchaseFlowActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(orionIndividualPurchaseFlowActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(orionIndividualPurchaseFlowActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(orionIndividualPurchaseFlowActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(orionIndividualPurchaseFlowActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(orionIndividualPurchaseFlowActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(orionIndividualPurchaseFlowActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(orionIndividualPurchaseFlowActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(orionIndividualPurchaseFlowActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(orionIndividualPurchaseFlowActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(orionIndividualPurchaseFlowActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(orionIndividualPurchaseFlowActivity, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectPaymentFailureviewModelFactory(orionIndividualPurchaseFlowActivity, (MAViewModelFactory) this.paymentFailureviewModelFactoryProvider.get());
        injectNavigationIconFactory(orionIndividualPurchaseFlowActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
        injectUniversalCheckoutDataManager(orionIndividualPurchaseFlowActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectGlobalCtaAnalyticsHelper(orionIndividualPurchaseFlowActivity, (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
        injectNavigationMachineProvider(orionIndividualPurchaseFlowActivity, (OrionIndividualPurchaseNavigationMachineProvider) this.navigationMachineProvider.get());
        injectMaFacilityRepository(orionIndividualPurchaseFlowActivity, (MAFacilityRepositoryImpl) this.maFacilityRepositoryProvider.get());
    }
}
