package com.disney.wdpro.ticketsandpasses.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class TicketsAndPassesViewBaseFragment_MembersInjector implements sk0.b<TicketsAndPassesViewBaseFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private TicketsAndPassesViewBaseFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<LinkResourceManager> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.linkResourceManagerProvider = jVar9;
    }

    public static sk0.b<TicketsAndPassesViewBaseFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<LinkResourceManager> jVar9) {
        return new TicketsAndPassesViewBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectLinkResourceManager(TicketsAndPassesViewBaseFragment ticketsAndPassesViewBaseFragment, LinkResourceManager linkResourceManager) {
        ticketsAndPassesViewBaseFragment.linkResourceManager = linkResourceManager;
    }

    public void injectMembers(TicketsAndPassesViewBaseFragment ticketsAndPassesViewBaseFragment) {
        g.d(ticketsAndPassesViewBaseFragment, (StickyEventBus) this.busProvider.get());
        g.a(ticketsAndPassesViewBaseFragment, (k) this.analyticsHelperProvider.get());
        g.c(ticketsAndPassesViewBaseFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(ticketsAndPassesViewBaseFragment, (o) this.crashHelperProvider.get());
        g.f(ticketsAndPassesViewBaseFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(ticketsAndPassesViewBaseFragment, (Optional) this.screenReporterProvider.get());
        g.h(ticketsAndPassesViewBaseFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(ticketsAndPassesViewBaseFragment, (f) this.androidInjectorProvider.get());
        injectLinkResourceManager(ticketsAndPassesViewBaseFragment, (LinkResourceManager) this.linkResourceManagerProvider.get());
    }
}
