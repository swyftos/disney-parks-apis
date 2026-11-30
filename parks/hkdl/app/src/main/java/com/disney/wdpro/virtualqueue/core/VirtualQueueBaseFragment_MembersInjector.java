package com.disney.wdpro.virtualqueue.core;

import bl0.b;
import cl0.f;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import java.util.Optional;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueBaseFragment_MembersInjector implements b<VirtualQueueBaseFragment> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<n> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<zo.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<zo.b>> screenReporterProvider;
    private final j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueBaseFragment_MembersInjector(j<StickyEventBus> jVar, j<qm.j> jVar2, j<AuthenticationManager> jVar3, j<n> jVar4, j<c.b> jVar5, j<Optional<zo.b>> jVar6, j<zo.c> jVar7, j<f<Object>> jVar8, j<VirtualQueueRepository> jVar9, j<VirtualQueueThemer> jVar10, j<AuthenticationManager> jVar11) {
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

    public static b<VirtualQueueBaseFragment> create(j<StickyEventBus> jVar, j<qm.j> jVar2, j<AuthenticationManager> jVar3, j<n> jVar4, j<c.b> jVar5, j<Optional<zo.b>> jVar6, j<zo.c> jVar7, j<f<Object>> jVar8, j<VirtualQueueRepository> jVar9, j<VirtualQueueThemer> jVar10, j<AuthenticationManager> jVar11) {
        return new VirtualQueueBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectVirtualQueueRepository(VirtualQueueBaseFragment virtualQueueBaseFragment, VirtualQueueRepository virtualQueueRepository) {
        virtualQueueBaseFragment.virtualQueueRepository = virtualQueueRepository;
    }

    public static void injectVqAuthenticationManager(VirtualQueueBaseFragment virtualQueueBaseFragment, AuthenticationManager authenticationManager) {
        virtualQueueBaseFragment.vqAuthenticationManager = authenticationManager;
    }

    public static void injectVqThemer(VirtualQueueBaseFragment virtualQueueBaseFragment, VirtualQueueThemer virtualQueueThemer) {
        virtualQueueBaseFragment.vqThemer = virtualQueueThemer;
    }

    public void injectMembers(VirtualQueueBaseFragment virtualQueueBaseFragment) {
        g.d(virtualQueueBaseFragment, (StickyEventBus) this.busProvider.get());
        g.a(virtualQueueBaseFragment, (qm.j) this.analyticsHelperProvider.get());
        g.c(virtualQueueBaseFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(virtualQueueBaseFragment, (n) this.crashHelperProvider.get());
        g.f(virtualQueueBaseFragment, (c.b) this.navigationListenerProvider.get());
        g.g(virtualQueueBaseFragment, (Optional) this.screenReporterProvider.get());
        g.h(virtualQueueBaseFragment, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(virtualQueueBaseFragment, (f) this.androidInjectorProvider.get());
        injectVirtualQueueRepository(virtualQueueBaseFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        injectVqThemer(virtualQueueBaseFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        injectVqAuthenticationManager(virtualQueueBaseFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
    }
}
