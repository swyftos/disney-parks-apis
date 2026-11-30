package com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.g;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class APHybridDownFragment_MembersInjector implements b<APHybridDownFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private APHybridDownFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.commons.j> jVar9, j<GlobalResourceManager> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.commonsEnvironmentProvider = jVar9;
        this.globalResourceManagerProvider = jVar10;
    }

    public static b<APHybridDownFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.commons.j> jVar9, j<GlobalResourceManager> jVar10) {
        return new APHybridDownFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectCommonsEnvironment(APHybridDownFragment aPHybridDownFragment, com.disney.wdpro.commons.j jVar) {
        aPHybridDownFragment.commonsEnvironment = jVar;
    }

    public static void injectGlobalResourceManager(APHybridDownFragment aPHybridDownFragment, GlobalResourceManager globalResourceManager) {
        aPHybridDownFragment.globalResourceManager = globalResourceManager;
    }

    public void injectMembers(APHybridDownFragment aPHybridDownFragment) {
        g.d(aPHybridDownFragment, (StickyEventBus) this.busProvider.get());
        g.a(aPHybridDownFragment, (k) this.analyticsHelperProvider.get());
        g.c(aPHybridDownFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(aPHybridDownFragment, (o) this.crashHelperProvider.get());
        g.f(aPHybridDownFragment, (c.b) this.navigationListenerProvider.get());
        g.g(aPHybridDownFragment, (Optional) this.screenReporterProvider.get());
        g.h(aPHybridDownFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(aPHybridDownFragment, (f) this.androidInjectorProvider.get());
        injectCommonsEnvironment(aPHybridDownFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectGlobalResourceManager(aPHybridDownFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
