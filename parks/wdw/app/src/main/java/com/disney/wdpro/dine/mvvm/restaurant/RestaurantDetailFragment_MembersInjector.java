package com.disney.wdpro.dine.mvvm.restaurant;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.common.cta.RestaurantDetailCTAProvider;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class RestaurantDetailFragment_MembersInjector implements im0.b<RestaurantDetailFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<RestaurantDetailCTAProvider> ctaProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> dineActivityViewModelFactoryProvider;
    private final jm0.j<DineConfiguration> dineConfigurationProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<DineRestaurantDetailViewModel>> dineRestaurantDetailViewModelFactoryProvider;
    private final jm0.j<HeaderActions> headerActionsProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<x> timeProvider;

    private RestaurantDetailFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar9, jm0.j<com.disney.wdpro.fnb.commons.k<DineRestaurantDetailViewModel>> jVar10, jm0.j<x> jVar11, jm0.j<HeaderActions> jVar12, jm0.j<RestaurantDetailCTAProvider> jVar13, jm0.j<DineConfiguration> jVar14, jm0.j<LiveConfigurations> jVar15) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.dineActivityViewModelFactoryProvider = jVar9;
        this.dineRestaurantDetailViewModelFactoryProvider = jVar10;
        this.timeProvider = jVar11;
        this.headerActionsProvider = jVar12;
        this.ctaProvider = jVar13;
        this.dineConfigurationProvider = jVar14;
        this.liveConfigurationsProvider = jVar15;
    }

    public static im0.b<RestaurantDetailFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar9, jm0.j<com.disney.wdpro.fnb.commons.k<DineRestaurantDetailViewModel>> jVar10, jm0.j<x> jVar11, jm0.j<HeaderActions> jVar12, jm0.j<RestaurantDetailCTAProvider> jVar13, jm0.j<DineConfiguration> jVar14, jm0.j<LiveConfigurations> jVar15) {
        return new RestaurantDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectCtaProvider(RestaurantDetailFragment restaurantDetailFragment, RestaurantDetailCTAProvider restaurantDetailCTAProvider) {
        restaurantDetailFragment.ctaProvider = restaurantDetailCTAProvider;
    }

    public static void injectDineActivityViewModelFactory(RestaurantDetailFragment restaurantDetailFragment, com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        restaurantDetailFragment.dineActivityViewModelFactory = kVar;
    }

    public static void injectDineConfiguration(RestaurantDetailFragment restaurantDetailFragment, DineConfiguration dineConfiguration) {
        restaurantDetailFragment.dineConfiguration = dineConfiguration;
    }

    public static void injectDineRestaurantDetailViewModelFactory(RestaurantDetailFragment restaurantDetailFragment, com.disney.wdpro.fnb.commons.k<DineRestaurantDetailViewModel> kVar) {
        restaurantDetailFragment.dineRestaurantDetailViewModelFactory = kVar;
    }

    public static void injectHeaderActions(RestaurantDetailFragment restaurantDetailFragment, HeaderActions headerActions) {
        restaurantDetailFragment.headerActions = headerActions;
    }

    public static void injectLiveConfigurations(RestaurantDetailFragment restaurantDetailFragment, LiveConfigurations liveConfigurations) {
        restaurantDetailFragment.liveConfigurations = liveConfigurations;
    }

    public static void injectTime(RestaurantDetailFragment restaurantDetailFragment, x xVar) {
        restaurantDetailFragment.time = xVar;
    }

    public void injectMembers(RestaurantDetailFragment restaurantDetailFragment) {
        com.disney.wdpro.commons.g.d(restaurantDetailFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(restaurantDetailFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(restaurantDetailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(restaurantDetailFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(restaurantDetailFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(restaurantDetailFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(restaurantDetailFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(restaurantDetailFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectDineActivityViewModelFactory(restaurantDetailFragment, (com.disney.wdpro.fnb.commons.k) this.dineActivityViewModelFactoryProvider.get());
        injectDineRestaurantDetailViewModelFactory(restaurantDetailFragment, (com.disney.wdpro.fnb.commons.k) this.dineRestaurantDetailViewModelFactoryProvider.get());
        injectTime(restaurantDetailFragment, (x) this.timeProvider.get());
        injectHeaderActions(restaurantDetailFragment, (HeaderActions) this.headerActionsProvider.get());
        injectCtaProvider(restaurantDetailFragment, (RestaurantDetailCTAProvider) this.ctaProvider.get());
        injectDineConfiguration(restaurantDetailFragment, (DineConfiguration) this.dineConfigurationProvider.get());
        injectLiveConfigurations(restaurantDetailFragment, (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
