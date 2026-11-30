package com.disney.wdpro.virtualqueue.core;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueBaseFragment_MembersInjector implements b<VirtualQueueBaseFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> vqAuthenticationManagerProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueBaseFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<VirtualQueueRepository> jVar9, j<VirtualQueueThemer> jVar10, j<com.disney.wdpro.httpclient.authentication.f> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.virtualQueueRepositoryProvider = jVar9;
        this.vqThemerProvider = jVar10;
        this.vqAuthenticationManagerProvider = jVar11;
    }

    public static b<VirtualQueueBaseFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<VirtualQueueRepository> jVar9, j<VirtualQueueThemer> jVar10, j<com.disney.wdpro.httpclient.authentication.f> jVar11) {
        return new VirtualQueueBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectVirtualQueueRepository(VirtualQueueBaseFragment virtualQueueBaseFragment, VirtualQueueRepository virtualQueueRepository) {
        virtualQueueBaseFragment.virtualQueueRepository = virtualQueueRepository;
    }

    public static void injectVqAuthenticationManager(VirtualQueueBaseFragment virtualQueueBaseFragment, com.disney.wdpro.httpclient.authentication.f fVar) {
        virtualQueueBaseFragment.vqAuthenticationManager = fVar;
    }

    public static void injectVqThemer(VirtualQueueBaseFragment virtualQueueBaseFragment, VirtualQueueThemer virtualQueueThemer) {
        virtualQueueBaseFragment.vqThemer = virtualQueueThemer;
    }

    public void injectMembers(VirtualQueueBaseFragment virtualQueueBaseFragment) {
        g.d(virtualQueueBaseFragment, (StickyEventBus) this.busProvider.get());
        g.a(virtualQueueBaseFragment, (k) this.analyticsHelperProvider.get());
        g.c(virtualQueueBaseFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(virtualQueueBaseFragment, (o) this.crashHelperProvider.get());
        g.f(virtualQueueBaseFragment, (c.b) this.navigationListenerProvider.get());
        g.g(virtualQueueBaseFragment, (Optional) this.screenReporterProvider.get());
        g.h(virtualQueueBaseFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(virtualQueueBaseFragment, (f) this.androidInjectorProvider.get());
        injectVirtualQueueRepository(virtualQueueBaseFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        injectVqThemer(virtualQueueBaseFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        injectVqAuthenticationManager(virtualQueueBaseFragment, (com.disney.wdpro.httpclient.authentication.f) this.vqAuthenticationManagerProvider.get());
    }
}
