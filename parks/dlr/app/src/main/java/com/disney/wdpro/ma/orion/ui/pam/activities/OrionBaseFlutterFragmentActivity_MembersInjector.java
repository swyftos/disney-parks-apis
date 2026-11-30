package com.disney.wdpro.ma.orion.ui.pam.activities;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.activities.BaseFlutterFragmentActivity_MembersInjector;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionRecommenderMapProvider;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.pam.PamViewModel;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBaseFlutterFragmentActivity_MembersInjector implements sk0.b<OrionBaseFlutterFragmentActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<o> crashHelperProvider2;
    private final j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final j<OrionRecommenderMapProvider> genieMapDetailsProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<FlutterParkEngineManager> orionFlutterEngineManagerProvider;
    private final j<OrionInternalDeepLinks> orionInternalDeepLinksProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<MAViewModelFactory<PamViewModel>> viewModelFactoryProvider;

    private OrionBaseFlutterFragmentActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<FlutterParkEngineManager> jVar13, j<MAViewModelFactory<PamViewModel>> jVar14, j<o> jVar15, j<FlutterParkEngineManager> jVar16, j<OrionInternalDeepLinks> jVar17, j<OrionRecommenderMapProvider> jVar18) {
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
        this.flutterEngineManagerProvider = jVar13;
        this.viewModelFactoryProvider = jVar14;
        this.crashHelperProvider2 = jVar15;
        this.orionFlutterEngineManagerProvider = jVar16;
        this.orionInternalDeepLinksProvider = jVar17;
        this.genieMapDetailsProvider = jVar18;
    }

    public static sk0.b<OrionBaseFlutterFragmentActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<FlutterParkEngineManager> jVar13, j<MAViewModelFactory<PamViewModel>> jVar14, j<o> jVar15, j<FlutterParkEngineManager> jVar16, j<OrionInternalDeepLinks> jVar17, j<OrionRecommenderMapProvider> jVar18) {
        return new OrionBaseFlutterFragmentActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectCrashHelper(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, o oVar) {
        orionBaseFlutterFragmentActivity.crashHelper = oVar;
    }

    public static void injectGenieMapDetailsProvider(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, OrionRecommenderMapProvider orionRecommenderMapProvider) {
        orionBaseFlutterFragmentActivity.genieMapDetailsProvider = orionRecommenderMapProvider;
    }

    public static void injectOrionFlutterEngineManager(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, FlutterParkEngineManager flutterParkEngineManager) {
        orionBaseFlutterFragmentActivity.orionFlutterEngineManager = flutterParkEngineManager;
    }

    public static void injectOrionInternalDeepLinks(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, OrionInternalDeepLinks orionInternalDeepLinks) {
        orionBaseFlutterFragmentActivity.orionInternalDeepLinks = orionInternalDeepLinks;
    }

    public static void injectViewModelFactory(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, MAViewModelFactory<PamViewModel> mAViewModelFactory) {
        orionBaseFlutterFragmentActivity.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity) {
        com.disney.wdpro.commons.e.e(orionBaseFlutterFragmentActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(orionBaseFlutterFragmentActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(orionBaseFlutterFragmentActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(orionBaseFlutterFragmentActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(orionBaseFlutterFragmentActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(orionBaseFlutterFragmentActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(orionBaseFlutterFragmentActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(orionBaseFlutterFragmentActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(orionBaseFlutterFragmentActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(orionBaseFlutterFragmentActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(orionBaseFlutterFragmentActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(orionBaseFlutterFragmentActivity, (i0) this.navigationBarStrategyProvider.get());
        BaseFlutterFragmentActivity_MembersInjector.injectFlutterEngineManager(orionBaseFlutterFragmentActivity, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
        injectViewModelFactory(orionBaseFlutterFragmentActivity, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectCrashHelper(orionBaseFlutterFragmentActivity, (o) this.crashHelperProvider2.get());
        injectOrionFlutterEngineManager(orionBaseFlutterFragmentActivity, (FlutterParkEngineManager) this.orionFlutterEngineManagerProvider.get());
        injectOrionInternalDeepLinks(orionBaseFlutterFragmentActivity, (OrionInternalDeepLinks) this.orionInternalDeepLinksProvider.get());
        injectGenieMapDetailsProvider(orionBaseFlutterFragmentActivity, (OrionRecommenderMapProvider) this.genieMapDetailsProvider.get());
    }
}
