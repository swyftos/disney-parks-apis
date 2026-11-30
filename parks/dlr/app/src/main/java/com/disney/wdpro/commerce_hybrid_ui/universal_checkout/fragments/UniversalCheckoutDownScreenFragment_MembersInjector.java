package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.g;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class UniversalCheckoutDownScreenFragment_MembersInjector implements sk0.b<UniversalCheckoutDownScreenFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private UniversalCheckoutDownScreenFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<GlobalResourceManager> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.globalResourceManagerProvider = jVar9;
    }

    public static sk0.b<UniversalCheckoutDownScreenFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<GlobalResourceManager> jVar9) {
        return new UniversalCheckoutDownScreenFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectGlobalResourceManager(UniversalCheckoutDownScreenFragment universalCheckoutDownScreenFragment, GlobalResourceManager globalResourceManager) {
        universalCheckoutDownScreenFragment.globalResourceManager = globalResourceManager;
    }

    public void injectMembers(UniversalCheckoutDownScreenFragment universalCheckoutDownScreenFragment) {
        g.d(universalCheckoutDownScreenFragment, (StickyEventBus) this.busProvider.get());
        g.a(universalCheckoutDownScreenFragment, (k) this.analyticsHelperProvider.get());
        g.c(universalCheckoutDownScreenFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(universalCheckoutDownScreenFragment, (o) this.crashHelperProvider.get());
        g.f(universalCheckoutDownScreenFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(universalCheckoutDownScreenFragment, (Optional) this.screenReporterProvider.get());
        g.h(universalCheckoutDownScreenFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(universalCheckoutDownScreenFragment, (f) this.androidInjectorProvider.get());
        injectGlobalResourceManager(universalCheckoutDownScreenFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
