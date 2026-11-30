package com.disney.wdpro.dine.mvvm.specialrequests;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestsAdapter;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SpecialRequestsFragment_MembersInjector implements sk0.b<SpecialRequestsFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<SpecialRequestsAdapter> specialRequestsAdapterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<SpecialRequestsViewModel>> viewModelFactoryProvider;

    private SpecialRequestsFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialRequestsAdapter> jVar9, j<HeaderActions> jVar10, j<com.disney.wdpro.fnb.commons.k<SpecialRequestsViewModel>> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.specialRequestsAdapterProvider = jVar9;
        this.headerActionsProvider = jVar10;
        this.viewModelFactoryProvider = jVar11;
    }

    public static sk0.b<SpecialRequestsFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialRequestsAdapter> jVar9, j<HeaderActions> jVar10, j<com.disney.wdpro.fnb.commons.k<SpecialRequestsViewModel>> jVar11) {
        return new SpecialRequestsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectHeaderActions(SpecialRequestsFragment specialRequestsFragment, HeaderActions headerActions) {
        specialRequestsFragment.headerActions = headerActions;
    }

    public static void injectSpecialRequestsAdapter(SpecialRequestsFragment specialRequestsFragment, SpecialRequestsAdapter specialRequestsAdapter) {
        specialRequestsFragment.specialRequestsAdapter = specialRequestsAdapter;
    }

    public static void injectViewModelFactory(SpecialRequestsFragment specialRequestsFragment, com.disney.wdpro.fnb.commons.k<SpecialRequestsViewModel> kVar) {
        specialRequestsFragment.viewModelFactory = kVar;
    }

    public void injectMembers(SpecialRequestsFragment specialRequestsFragment) {
        g.d(specialRequestsFragment, (StickyEventBus) this.busProvider.get());
        g.a(specialRequestsFragment, (k) this.analyticsHelperProvider.get());
        g.c(specialRequestsFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(specialRequestsFragment, (o) this.crashHelperProvider.get());
        g.f(specialRequestsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(specialRequestsFragment, (Optional) this.screenReporterProvider.get());
        g.h(specialRequestsFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(specialRequestsFragment, (f) this.androidInjectorProvider.get());
        injectSpecialRequestsAdapter(specialRequestsFragment, (SpecialRequestsAdapter) this.specialRequestsAdapterProvider.get());
        injectHeaderActions(specialRequestsFragment, (HeaderActions) this.headerActionsProvider.get());
        injectViewModelFactory(specialRequestsFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
