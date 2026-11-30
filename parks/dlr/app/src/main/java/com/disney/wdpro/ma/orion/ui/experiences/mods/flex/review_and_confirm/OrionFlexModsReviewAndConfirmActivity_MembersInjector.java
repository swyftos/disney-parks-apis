package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.di.OrionFlexModsReviewAndConfirmNavigationMachineProvider;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmActivity_MembersInjector implements sk0.b<OrionFlexModsReviewAndConfirmActivity> {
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
    private final j<OrionFlexModsReviewAndConfirmNavigationMachineProvider> navigationMachineProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;
    private final j<MAViewModelFactory<OrionFlexModsReviewAndConfirmViewModel>> viewModelFactoryProvider;

    private OrionFlexModsReviewAndConfirmActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MAViewModelFactory<OrionFlexModsReviewAndConfirmViewModel>> jVar13, j<UniversalCheckoutDataManager> jVar14, j<OrionFlexModsReviewAndConfirmNavigationMachineProvider> jVar15, j<MANavigationIconFactory> jVar16, j<OrionGlobalCtaAnalyticsHelper> jVar17) {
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

    public static sk0.b<OrionFlexModsReviewAndConfirmActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MAViewModelFactory<OrionFlexModsReviewAndConfirmViewModel>> jVar13, j<UniversalCheckoutDataManager> jVar14, j<OrionFlexModsReviewAndConfirmNavigationMachineProvider> jVar15, j<MANavigationIconFactory> jVar16, j<OrionGlobalCtaAnalyticsHelper> jVar17) {
        return new OrionFlexModsReviewAndConfirmActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectGlobalCtaAnalyticsHelper(OrionFlexModsReviewAndConfirmActivity orionFlexModsReviewAndConfirmActivity, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        orionFlexModsReviewAndConfirmActivity.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public static void injectNavigationIconFactory(OrionFlexModsReviewAndConfirmActivity orionFlexModsReviewAndConfirmActivity, MANavigationIconFactory mANavigationIconFactory) {
        orionFlexModsReviewAndConfirmActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public static void injectNavigationMachineProvider(OrionFlexModsReviewAndConfirmActivity orionFlexModsReviewAndConfirmActivity, OrionFlexModsReviewAndConfirmNavigationMachineProvider orionFlexModsReviewAndConfirmNavigationMachineProvider) {
        orionFlexModsReviewAndConfirmActivity.navigationMachineProvider = orionFlexModsReviewAndConfirmNavigationMachineProvider;
    }

    public static void injectUniversalCheckoutDataManager(OrionFlexModsReviewAndConfirmActivity orionFlexModsReviewAndConfirmActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        orionFlexModsReviewAndConfirmActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public static void injectViewModelFactory(OrionFlexModsReviewAndConfirmActivity orionFlexModsReviewAndConfirmActivity, MAViewModelFactory<OrionFlexModsReviewAndConfirmViewModel> mAViewModelFactory) {
        orionFlexModsReviewAndConfirmActivity.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionFlexModsReviewAndConfirmActivity orionFlexModsReviewAndConfirmActivity) {
        e.e(orionFlexModsReviewAndConfirmActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionFlexModsReviewAndConfirmActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(orionFlexModsReviewAndConfirmActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(orionFlexModsReviewAndConfirmActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionFlexModsReviewAndConfirmActivity, (o) this.crashHelperProvider.get());
        e.a(orionFlexModsReviewAndConfirmActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionFlexModsReviewAndConfirmActivity, (f) this.androidInjectorProvider.get());
        e.h(orionFlexModsReviewAndConfirmActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionFlexModsReviewAndConfirmActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionFlexModsReviewAndConfirmActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(orionFlexModsReviewAndConfirmActivity, (x) this.timeProvider.get());
        g.a(orionFlexModsReviewAndConfirmActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(orionFlexModsReviewAndConfirmActivity, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectUniversalCheckoutDataManager(orionFlexModsReviewAndConfirmActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectNavigationMachineProvider(orionFlexModsReviewAndConfirmActivity, (OrionFlexModsReviewAndConfirmNavigationMachineProvider) this.navigationMachineProvider.get());
        injectNavigationIconFactory(orionFlexModsReviewAndConfirmActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
        injectGlobalCtaAnalyticsHelper(orionFlexModsReviewAndConfirmActivity, (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
