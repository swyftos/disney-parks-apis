package com.disney.wdpro.my_plans_ui.ui.activity;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.my_plans_ui.di.GenericViewModelFactory;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ItineraryHybridActivity_MembersInjector implements sk0.b<ItineraryHybridActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider2;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<x70.a> hybridLifecycleHandlerProvider;
    private final tk0.j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final tk0.j<i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<ResortHybridEnvironment> resortHybridEnvironmentProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<UserApiClient> userApiClientProvider;
    private final tk0.j<GenericViewModelFactory<ItineraryHybridViewModel>> viewModelFactoryProvider;

    private ItineraryHybridActivity_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<x> jVar11, tk0.j<i0> jVar12, tk0.j<ResortHybridEnvironment> jVar13, tk0.j<ItineraryCacheApiClient> jVar14, tk0.j<UserApiClient> jVar15, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar16, tk0.j<x70.a> jVar17, tk0.j<GenericViewModelFactory<ItineraryHybridViewModel>> jVar18) {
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
        this.resortHybridEnvironmentProvider = jVar13;
        this.itineraryCacheApiClientProvider = jVar14;
        this.userApiClientProvider = jVar15;
        this.authenticationManagerProvider2 = jVar16;
        this.hybridLifecycleHandlerProvider = jVar17;
        this.viewModelFactoryProvider = jVar18;
    }

    public static sk0.b<ItineraryHybridActivity> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<x> jVar11, tk0.j<i0> jVar12, tk0.j<ResortHybridEnvironment> jVar13, tk0.j<ItineraryCacheApiClient> jVar14, tk0.j<UserApiClient> jVar15, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar16, tk0.j<x70.a> jVar17, tk0.j<GenericViewModelFactory<ItineraryHybridViewModel>> jVar18) {
        return new ItineraryHybridActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectAuthenticationManager(ItineraryHybridActivity itineraryHybridActivity, com.disney.wdpro.httpclient.authentication.f fVar) {
        itineraryHybridActivity.authenticationManager = fVar;
    }

    public static void injectHybridLifecycleHandler(ItineraryHybridActivity itineraryHybridActivity, x70.a aVar) {
        itineraryHybridActivity.hybridLifecycleHandler = aVar;
    }

    public static void injectItineraryCacheApiClient(ItineraryHybridActivity itineraryHybridActivity, ItineraryCacheApiClient itineraryCacheApiClient) {
        itineraryHybridActivity.itineraryCacheApiClient = itineraryCacheApiClient;
    }

    public static void injectResortHybridEnvironment(ItineraryHybridActivity itineraryHybridActivity, ResortHybridEnvironment resortHybridEnvironment) {
        itineraryHybridActivity.resortHybridEnvironment = resortHybridEnvironment;
    }

    public static void injectUserApiClient(ItineraryHybridActivity itineraryHybridActivity, UserApiClient userApiClient) {
        itineraryHybridActivity.userApiClient = userApiClient;
    }

    public static void injectViewModelFactory(ItineraryHybridActivity itineraryHybridActivity, GenericViewModelFactory<ItineraryHybridViewModel> genericViewModelFactory) {
        itineraryHybridActivity.viewModelFactory = genericViewModelFactory;
    }

    public void injectMembers(ItineraryHybridActivity itineraryHybridActivity) {
        com.disney.wdpro.commons.e.e(itineraryHybridActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(itineraryHybridActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(itineraryHybridActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(itineraryHybridActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(itineraryHybridActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(itineraryHybridActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(itineraryHybridActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(itineraryHybridActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(itineraryHybridActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(itineraryHybridActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(itineraryHybridActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(itineraryHybridActivity, (i0) this.navigationBarStrategyProvider.get());
        injectResortHybridEnvironment(itineraryHybridActivity, (ResortHybridEnvironment) this.resortHybridEnvironmentProvider.get());
        injectItineraryCacheApiClient(itineraryHybridActivity, (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get());
        injectUserApiClient(itineraryHybridActivity, (UserApiClient) this.userApiClientProvider.get());
        injectAuthenticationManager(itineraryHybridActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider2.get());
        injectHybridLifecycleHandler(itineraryHybridActivity, (x70.a) this.hybridLifecycleHandlerProvider.get());
        injectViewModelFactory(itineraryHybridActivity, (GenericViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
