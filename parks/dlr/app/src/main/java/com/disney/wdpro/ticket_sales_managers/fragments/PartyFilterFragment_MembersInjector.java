package com.disney.wdpro.ticket_sales_managers.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.ticket_sales_managers.MaxPassManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class PartyFilterFragment_MembersInjector implements sk0.b<PartyFilterFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<MaxPassManager> maxPassManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private PartyFilterFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<MaxPassManager> jVar9, j<RemoteConfiguration> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.maxPassManagerProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
    }

    public static sk0.b<PartyFilterFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<MaxPassManager> jVar9, j<RemoteConfiguration> jVar10) {
        return new PartyFilterFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectMaxPassManager(PartyFilterFragment partyFilterFragment, MaxPassManager maxPassManager) {
        partyFilterFragment.maxPassManager = maxPassManager;
    }

    public static void injectRemoteConfiguration(PartyFilterFragment partyFilterFragment, RemoteConfiguration remoteConfiguration) {
        partyFilterFragment.remoteConfiguration = remoteConfiguration;
    }

    public void injectMembers(PartyFilterFragment partyFilterFragment) {
        g.d(partyFilterFragment, (StickyEventBus) this.busProvider.get());
        g.a(partyFilterFragment, (k) this.analyticsHelperProvider.get());
        g.c(partyFilterFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(partyFilterFragment, (o) this.crashHelperProvider.get());
        g.f(partyFilterFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(partyFilterFragment, (Optional) this.screenReporterProvider.get());
        g.h(partyFilterFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(partyFilterFragment, (f) this.androidInjectorProvider.get());
        injectMaxPassManager(partyFilterFragment, (MaxPassManager) this.maxPassManagerProvider.get());
        injectRemoteConfiguration(partyFilterFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
