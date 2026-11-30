package com.disney.wdpro.dinecheckin.walkup.search.detail;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment_MembersInjector;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpRestaurantDetailFragment_MembersInjector implements sk0.b<WalkUpRestaurantDetailFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<c.b> navigationListenerProvider2;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<WalkUpRestaurantDetailViewModel>> viewModelFactoryProvider;

    private WalkUpRestaurantDetailFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<c.b> jVar11, j<DestinationCode> jVar12, j<com.disney.wdpro.fnb.commons.k<WalkUpRestaurantDetailViewModel>> jVar13) {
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
    }

    public static sk0.b<WalkUpRestaurantDetailFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<c.b> jVar11, j<DestinationCode> jVar12, j<com.disney.wdpro.fnb.commons.k<WalkUpRestaurantDetailViewModel>> jVar13) {
        return new WalkUpRestaurantDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectViewModelFactory(WalkUpRestaurantDetailFragment walkUpRestaurantDetailFragment, com.disney.wdpro.fnb.commons.k<WalkUpRestaurantDetailViewModel> kVar) {
        walkUpRestaurantDetailFragment.viewModelFactory = kVar;
    }

    public void injectMembers(WalkUpRestaurantDetailFragment walkUpRestaurantDetailFragment) {
        g.d(walkUpRestaurantDetailFragment, (StickyEventBus) this.busProvider.get());
        g.a(walkUpRestaurantDetailFragment, (k) this.analyticsHelperProvider.get());
        g.c(walkUpRestaurantDetailFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(walkUpRestaurantDetailFragment, (o) this.crashHelperProvider.get());
        g.f(walkUpRestaurantDetailFragment, (c.b) this.navigationListenerProvider.get());
        g.g(walkUpRestaurantDetailFragment, (Optional) this.screenReporterProvider.get());
        g.h(walkUpRestaurantDetailFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(walkUpRestaurantDetailFragment, (f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(walkUpRestaurantDetailFragment, (k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(walkUpRestaurantDetailFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        BaseWalkUpFragment_MembersInjector.injectNavigationListener(walkUpRestaurantDetailFragment, (c.b) this.navigationListenerProvider2.get());
        BaseWalkUpFragment_MembersInjector.injectDestinationCode(walkUpRestaurantDetailFragment, (DestinationCode) this.destinationCodeProvider.get());
        injectViewModelFactory(walkUpRestaurantDetailFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
