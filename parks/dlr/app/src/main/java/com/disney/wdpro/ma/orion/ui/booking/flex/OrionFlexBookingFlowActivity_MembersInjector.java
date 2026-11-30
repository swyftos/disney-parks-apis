package com.disney.wdpro.ma.orion.ui.booking.flex;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.di.OrionFlexBookingNavigationMachineProvider;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingFlowActivity_MembersInjector implements sk0.b<OrionFlexBookingFlowActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<MANavigationIconFactory> navigationIconFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<OrionFlexBookingNavigationMachineProvider> navigationMachineProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;
    private final j<MAViewModelFactory<OrionFlexBookingFlowViewModel>> viewModelFactoryProvider;

    private OrionFlexBookingFlowActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MAViewModelFactory<OrionFlexBookingFlowViewModel>> jVar13, j<UniversalCheckoutDataManager> jVar14, j<OrionFlexBookingNavigationMachineProvider> jVar15, j<MANavigationIconFactory> jVar16, j<OrionGlobalCtaAnalyticsHelper> jVar17) {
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
        this.universalCheckoutDataManagerProvider = jVar14;
        this.navigationMachineProvider = jVar15;
        this.navigationIconFactoryProvider = jVar16;
        this.globalCtaAnalyticsHelperProvider = jVar17;
    }

    public static sk0.b<OrionFlexBookingFlowActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MAViewModelFactory<OrionFlexBookingFlowViewModel>> jVar13, j<UniversalCheckoutDataManager> jVar14, j<OrionFlexBookingNavigationMachineProvider> jVar15, j<MANavigationIconFactory> jVar16, j<OrionGlobalCtaAnalyticsHelper> jVar17) {
        return new OrionFlexBookingFlowActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectGlobalCtaAnalyticsHelper(OrionFlexBookingFlowActivity orionFlexBookingFlowActivity, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        orionFlexBookingFlowActivity.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public static void injectNavigationIconFactory(OrionFlexBookingFlowActivity orionFlexBookingFlowActivity, MANavigationIconFactory mANavigationIconFactory) {
        orionFlexBookingFlowActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public static void injectNavigationMachineProvider(OrionFlexBookingFlowActivity orionFlexBookingFlowActivity, OrionFlexBookingNavigationMachineProvider orionFlexBookingNavigationMachineProvider) {
        orionFlexBookingFlowActivity.navigationMachineProvider = orionFlexBookingNavigationMachineProvider;
    }

    public static void injectUniversalCheckoutDataManager(OrionFlexBookingFlowActivity orionFlexBookingFlowActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        orionFlexBookingFlowActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public static void injectViewModelFactory(OrionFlexBookingFlowActivity orionFlexBookingFlowActivity, MAViewModelFactory<OrionFlexBookingFlowViewModel> mAViewModelFactory) {
        orionFlexBookingFlowActivity.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionFlexBookingFlowActivity orionFlexBookingFlowActivity) {
        e.e(orionFlexBookingFlowActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionFlexBookingFlowActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(orionFlexBookingFlowActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(orionFlexBookingFlowActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionFlexBookingFlowActivity, (o) this.crashHelperProvider.get());
        e.a(orionFlexBookingFlowActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionFlexBookingFlowActivity, (f) this.androidInjectorProvider.get());
        e.h(orionFlexBookingFlowActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionFlexBookingFlowActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionFlexBookingFlowActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(orionFlexBookingFlowActivity, (x) this.timeProvider.get());
        g.a(orionFlexBookingFlowActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(orionFlexBookingFlowActivity, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectUniversalCheckoutDataManager(orionFlexBookingFlowActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectNavigationMachineProvider(orionFlexBookingFlowActivity, (OrionFlexBookingNavigationMachineProvider) this.navigationMachineProvider.get());
        injectNavigationIconFactory(orionFlexBookingFlowActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
        injectGlobalCtaAnalyticsHelper(orionFlexBookingFlowActivity, (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
