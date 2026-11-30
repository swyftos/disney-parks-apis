package com.disney.wdpro.ticket_sales_managers.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment_MembersInjector;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.x;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class BaseSelectionVASFragment_MembersInjector implements sk0.b<BaseSelectionVASFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<x> timeProvider;
    private final j<x> timeProvider2;

    private BaseSelectionVASFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<x> jVar10, j<x> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.residentOfferManagerProvider = jVar9;
        this.timeProvider = jVar10;
        this.timeProvider2 = jVar11;
    }

    public static sk0.b<BaseSelectionVASFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<x> jVar10, j<x> jVar11) {
        return new BaseSelectionVASFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectTime(BaseSelectionVASFragment baseSelectionVASFragment, x xVar) {
        baseSelectionVASFragment.time = xVar;
    }

    public void injectMembers(BaseSelectionVASFragment baseSelectionVASFragment) {
        g.d(baseSelectionVASFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseSelectionVASFragment, (k) this.analyticsHelperProvider.get());
        g.c(baseSelectionVASFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(baseSelectionVASFragment, (o) this.crashHelperProvider.get());
        g.f(baseSelectionVASFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(baseSelectionVASFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseSelectionVASFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseSelectionVASFragment, (f) this.androidInjectorProvider.get());
        BaseSelectionFragment_MembersInjector.injectResidentOfferManager(baseSelectionVASFragment, (ResidentOfferManager) this.residentOfferManagerProvider.get());
        BaseSelectionFragment_MembersInjector.injectTime(baseSelectionVASFragment, (x) this.timeProvider.get());
        injectTime(baseSelectionVASFragment, (x) this.timeProvider2.get());
    }
}
