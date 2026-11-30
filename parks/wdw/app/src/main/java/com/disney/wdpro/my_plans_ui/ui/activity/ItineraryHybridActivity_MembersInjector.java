package com.disney.wdpro.my_plans_ui.ui.activity;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.my_plans_ui.di.GenericViewModelFactory;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes10.dex */
public final class ItineraryHybridActivity_MembersInjector implements im0.b<ItineraryHybridActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider2;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<x80.a> hybridLifecycleHandlerProvider;
    private final jm0.j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final jm0.j<i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<ResortHybridEnvironment> resortHybridEnvironmentProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<UserApiClient> userApiClientProvider;
    private final jm0.j<GenericViewModelFactory<ItineraryHybridViewModel>> viewModelFactoryProvider;

    private ItineraryHybridActivity_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<x> jVar11, jm0.j<i0> jVar12, jm0.j<ResortHybridEnvironment> jVar13, jm0.j<ItineraryCacheApiClient> jVar14, jm0.j<UserApiClient> jVar15, jm0.j<AuthenticationManager> jVar16, jm0.j<x80.a> jVar17, jm0.j<GenericViewModelFactory<ItineraryHybridViewModel>> jVar18) {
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

    public static im0.b<ItineraryHybridActivity> create(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<x> jVar11, jm0.j<i0> jVar12, jm0.j<ResortHybridEnvironment> jVar13, jm0.j<ItineraryCacheApiClient> jVar14, jm0.j<UserApiClient> jVar15, jm0.j<AuthenticationManager> jVar16, jm0.j<x80.a> jVar17, jm0.j<GenericViewModelFactory<ItineraryHybridViewModel>> jVar18) {
        return new ItineraryHybridActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectAuthenticationManager(ItineraryHybridActivity itineraryHybridActivity, AuthenticationManager authenticationManager) {
        itineraryHybridActivity.authenticationManager = authenticationManager;
    }

    public static void injectHybridLifecycleHandler(ItineraryHybridActivity itineraryHybridActivity, x80.a aVar) {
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
        com.disney.wdpro.commons.e.d(itineraryHybridActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(itineraryHybridActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(itineraryHybridActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(itineraryHybridActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(itineraryHybridActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(itineraryHybridActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(itineraryHybridActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(itineraryHybridActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(itineraryHybridActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(itineraryHybridActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(itineraryHybridActivity, (i0) this.navigationBarStrategyProvider.get());
        injectResortHybridEnvironment(itineraryHybridActivity, (ResortHybridEnvironment) this.resortHybridEnvironmentProvider.get());
        injectItineraryCacheApiClient(itineraryHybridActivity, (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get());
        injectUserApiClient(itineraryHybridActivity, (UserApiClient) this.userApiClientProvider.get());
        injectAuthenticationManager(itineraryHybridActivity, (AuthenticationManager) this.authenticationManagerProvider2.get());
        injectHybridLifecycleHandler(itineraryHybridActivity, (x80.a) this.hybridLifecycleHandlerProvider.get());
        injectViewModelFactory(itineraryHybridActivity, (GenericViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
