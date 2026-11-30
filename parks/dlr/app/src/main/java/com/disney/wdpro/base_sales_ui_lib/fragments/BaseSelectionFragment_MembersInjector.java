package com.disney.wdpro.base_sales_ui_lib.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.x;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class BaseSelectionFragment_MembersInjector implements sk0.b<BaseSelectionFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<x> timeProvider;

    private BaseSelectionFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<x> jVar10) {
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
    }

    public static sk0.b<BaseSelectionFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<x> jVar10) {
        return new BaseSelectionFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectResidentOfferManager(BaseSelectionFragment baseSelectionFragment, ResidentOfferManager residentOfferManager) {
        baseSelectionFragment.residentOfferManager = residentOfferManager;
    }

    public static void injectTime(BaseSelectionFragment baseSelectionFragment, x xVar) {
        baseSelectionFragment.time = xVar;
    }

    public void injectMembers(BaseSelectionFragment baseSelectionFragment) {
        g.d(baseSelectionFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseSelectionFragment, (k) this.analyticsHelperProvider.get());
        g.c(baseSelectionFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(baseSelectionFragment, (o) this.crashHelperProvider.get());
        g.f(baseSelectionFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(baseSelectionFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseSelectionFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseSelectionFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectResidentOfferManager(baseSelectionFragment, (ResidentOfferManager) this.residentOfferManagerProvider.get());
        injectTime(baseSelectionFragment, (x) this.timeProvider.get());
    }
}
