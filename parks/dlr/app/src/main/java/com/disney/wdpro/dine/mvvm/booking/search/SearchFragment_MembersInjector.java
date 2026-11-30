package com.disney.wdpro.dine.mvvm.booking.search;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.mvvm.booking.DineSearchActivityViewModel;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SearchFragment_MembersInjector implements sk0.b<SearchFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider2;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel>> dineActivityViewModelFactoryProvider;
    private final tk0.j<HeaderActions> headerActionsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<SearchViewModel>> searchViewModelFactoryProvider;

    private SearchFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<HeaderActions> jVar9, tk0.j<com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel>> jVar10, tk0.j<com.disney.wdpro.fnb.commons.k<SearchViewModel>> jVar11, tk0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar12, tk0.j<com.disney.wdpro.analytics.k> jVar13, tk0.j<RemoteConfiguration> jVar14) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.headerActionsProvider = jVar9;
        this.dineActivityViewModelFactoryProvider = jVar10;
        this.searchViewModelFactoryProvider = jVar11;
        this.commonActivityViewModelFactoryProvider = jVar12;
        this.analyticsHelperProvider2 = jVar13;
        this.remoteConfigurationProvider = jVar14;
    }

    public static sk0.b<SearchFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<HeaderActions> jVar9, tk0.j<com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel>> jVar10, tk0.j<com.disney.wdpro.fnb.commons.k<SearchViewModel>> jVar11, tk0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar12, tk0.j<com.disney.wdpro.analytics.k> jVar13, tk0.j<RemoteConfiguration> jVar14) {
        return new SearchFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectAnalyticsHelper(SearchFragment searchFragment, com.disney.wdpro.analytics.k kVar) {
        searchFragment.analyticsHelper = kVar;
    }

    public static void injectCommonActivityViewModelFactory(SearchFragment searchFragment, com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        searchFragment.commonActivityViewModelFactory = kVar;
    }

    public static void injectDineActivityViewModelFactory(SearchFragment searchFragment, com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel> kVar) {
        searchFragment.dineActivityViewModelFactory = kVar;
    }

    public static void injectHeaderActions(SearchFragment searchFragment, HeaderActions headerActions) {
        searchFragment.headerActions = headerActions;
    }

    public static void injectRemoteConfiguration(SearchFragment searchFragment, RemoteConfiguration remoteConfiguration) {
        searchFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectSearchViewModelFactory(SearchFragment searchFragment, com.disney.wdpro.fnb.commons.k<SearchViewModel> kVar) {
        searchFragment.searchViewModelFactory = kVar;
    }

    public void injectMembers(SearchFragment searchFragment) {
        com.disney.wdpro.commons.g.d(searchFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(searchFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(searchFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(searchFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(searchFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(searchFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(searchFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(searchFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectHeaderActions(searchFragment, (HeaderActions) this.headerActionsProvider.get());
        injectDineActivityViewModelFactory(searchFragment, (com.disney.wdpro.fnb.commons.k) this.dineActivityViewModelFactoryProvider.get());
        injectSearchViewModelFactory(searchFragment, (com.disney.wdpro.fnb.commons.k) this.searchViewModelFactoryProvider.get());
        injectCommonActivityViewModelFactory(searchFragment, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
        injectAnalyticsHelper(searchFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider2.get());
        injectRemoteConfiguration(searchFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
