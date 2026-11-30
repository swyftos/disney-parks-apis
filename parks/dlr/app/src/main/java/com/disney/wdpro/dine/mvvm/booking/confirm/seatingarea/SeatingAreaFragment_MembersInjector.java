package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaAdapter;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaFragment_MembersInjector implements sk0.b<SeatingAreaFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.fnb.commons.k<SeatingAreaViewModel>> mActivityViewModelFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<SeatingAreaAdapter> seatingAreaAdapterProvider;

    private SeatingAreaFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.fnb.commons.k<SeatingAreaViewModel>> jVar9, j<HeaderActions> jVar10, j<SeatingAreaAdapter> jVar11, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.mActivityViewModelFactoryProvider = jVar9;
        this.headerActionsProvider = jVar10;
        this.seatingAreaAdapterProvider = jVar11;
        this.commonActivityViewModelFactoryProvider = jVar12;
    }

    public static sk0.b<SeatingAreaFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.fnb.commons.k<SeatingAreaViewModel>> jVar9, j<HeaderActions> jVar10, j<SeatingAreaAdapter> jVar11, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar12) {
        return new SeatingAreaFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectCommonActivityViewModelFactory(SeatingAreaFragment seatingAreaFragment, com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        seatingAreaFragment.commonActivityViewModelFactory = kVar;
    }

    public static void injectHeaderActions(SeatingAreaFragment seatingAreaFragment, HeaderActions headerActions) {
        seatingAreaFragment.headerActions = headerActions;
    }

    public static void injectMActivityViewModelFactory(SeatingAreaFragment seatingAreaFragment, com.disney.wdpro.fnb.commons.k<SeatingAreaViewModel> kVar) {
        seatingAreaFragment.mActivityViewModelFactory = kVar;
    }

    public static void injectSeatingAreaAdapter(SeatingAreaFragment seatingAreaFragment, SeatingAreaAdapter seatingAreaAdapter) {
        seatingAreaFragment.seatingAreaAdapter = seatingAreaAdapter;
    }

    public void injectMembers(SeatingAreaFragment seatingAreaFragment) {
        g.d(seatingAreaFragment, (StickyEventBus) this.busProvider.get());
        g.a(seatingAreaFragment, (k) this.analyticsHelperProvider.get());
        g.c(seatingAreaFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(seatingAreaFragment, (o) this.crashHelperProvider.get());
        g.f(seatingAreaFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(seatingAreaFragment, (Optional) this.screenReporterProvider.get());
        g.h(seatingAreaFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(seatingAreaFragment, (f) this.androidInjectorProvider.get());
        injectMActivityViewModelFactory(seatingAreaFragment, (com.disney.wdpro.fnb.commons.k) this.mActivityViewModelFactoryProvider.get());
        injectHeaderActions(seatingAreaFragment, (HeaderActions) this.headerActionsProvider.get());
        injectSeatingAreaAdapter(seatingAreaFragment, (SeatingAreaAdapter) this.seatingAreaAdapterProvider.get());
        injectCommonActivityViewModelFactory(seatingAreaFragment, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
    }
}
