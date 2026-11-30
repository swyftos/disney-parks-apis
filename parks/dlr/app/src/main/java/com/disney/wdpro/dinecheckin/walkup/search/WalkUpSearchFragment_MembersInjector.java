package com.disney.wdpro.dinecheckin.walkup.search;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultsAdapter;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchFragment_MembersInjector implements sk0.b<WalkUpSearchFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider2;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<WalkUpSearchViewModel>> viewModelFactoryProvider;
    private final j<WalkUpSearchResultsAdapter> walkUpSearchResultsAdapterProvider;

    private WalkUpSearchFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<com.disney.wdpro.aligator.c.b> jVar11, j<DestinationCode> jVar12, j<com.disney.wdpro.fnb.commons.k<WalkUpSearchViewModel>> jVar13, j<WalkUpSearchResultsAdapter> jVar14, j<ProfileConfiguration> jVar15) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.analyticsHelperProvider2 = jVar9;
        this.copyProvider = jVar10;
        this.navigationListenerProvider2 = jVar11;
        this.destinationCodeProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
        this.walkUpSearchResultsAdapterProvider = jVar14;
        this.profileConfigurationProvider = jVar15;
    }

    public static sk0.b<WalkUpSearchFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<com.disney.wdpro.aligator.c.b> jVar11, j<DestinationCode> jVar12, j<com.disney.wdpro.fnb.commons.k<WalkUpSearchViewModel>> jVar13, j<WalkUpSearchResultsAdapter> jVar14, j<ProfileConfiguration> jVar15) {
        return new WalkUpSearchFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectProfileConfiguration(WalkUpSearchFragment walkUpSearchFragment, ProfileConfiguration profileConfiguration) {
        walkUpSearchFragment.profileConfiguration = profileConfiguration;
    }

    public static void injectViewModelFactory(WalkUpSearchFragment walkUpSearchFragment, com.disney.wdpro.fnb.commons.k<WalkUpSearchViewModel> kVar) {
        walkUpSearchFragment.viewModelFactory = kVar;
    }

    public static void injectWalkUpSearchResultsAdapter(WalkUpSearchFragment walkUpSearchFragment, WalkUpSearchResultsAdapter walkUpSearchResultsAdapter) {
        walkUpSearchFragment.walkUpSearchResultsAdapter = walkUpSearchResultsAdapter;
    }

    public void injectMembers(WalkUpSearchFragment walkUpSearchFragment) {
        g.d(walkUpSearchFragment, (StickyEventBus) this.busProvider.get());
        g.a(walkUpSearchFragment, (k) this.analyticsHelperProvider.get());
        g.c(walkUpSearchFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(walkUpSearchFragment, (o) this.crashHelperProvider.get());
        g.f(walkUpSearchFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(walkUpSearchFragment, (Optional) this.screenReporterProvider.get());
        g.h(walkUpSearchFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(walkUpSearchFragment, (f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(walkUpSearchFragment, (k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(walkUpSearchFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        BaseWalkUpFragment_MembersInjector.injectNavigationListener(walkUpSearchFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider2.get());
        BaseWalkUpFragment_MembersInjector.injectDestinationCode(walkUpSearchFragment, (DestinationCode) this.destinationCodeProvider.get());
        injectViewModelFactory(walkUpSearchFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
        injectWalkUpSearchResultsAdapter(walkUpSearchFragment, (WalkUpSearchResultsAdapter) this.walkUpSearchResultsAdapterProvider.get());
        injectProfileConfiguration(walkUpSearchFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
