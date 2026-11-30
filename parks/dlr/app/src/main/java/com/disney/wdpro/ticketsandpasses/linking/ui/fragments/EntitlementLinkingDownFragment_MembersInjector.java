package com.disney.wdpro.ticketsandpasses.linking.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingDownFragment_MembersInjector implements sk0.b<EntitlementLinkingDownFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private EntitlementLinkingDownFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<LinkResourceManager> jVar9, j<com.disney.wdpro.commons.j> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.linkResourceManagerProvider = jVar9;
        this.commonsEnvironmentProvider = jVar10;
    }

    public static sk0.b<EntitlementLinkingDownFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<LinkResourceManager> jVar9, j<com.disney.wdpro.commons.j> jVar10) {
        return new EntitlementLinkingDownFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectCommonsEnvironment(EntitlementLinkingDownFragment entitlementLinkingDownFragment, com.disney.wdpro.commons.j jVar) {
        entitlementLinkingDownFragment.commonsEnvironment = jVar;
    }

    public static void injectLinkResourceManager(EntitlementLinkingDownFragment entitlementLinkingDownFragment, LinkResourceManager linkResourceManager) {
        entitlementLinkingDownFragment.linkResourceManager = linkResourceManager;
    }

    public void injectMembers(EntitlementLinkingDownFragment entitlementLinkingDownFragment) {
        g.d(entitlementLinkingDownFragment, (StickyEventBus) this.busProvider.get());
        g.a(entitlementLinkingDownFragment, (k) this.analyticsHelperProvider.get());
        g.c(entitlementLinkingDownFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(entitlementLinkingDownFragment, (o) this.crashHelperProvider.get());
        g.f(entitlementLinkingDownFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(entitlementLinkingDownFragment, (Optional) this.screenReporterProvider.get());
        g.h(entitlementLinkingDownFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(entitlementLinkingDownFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectLinkResourceManager(entitlementLinkingDownFragment, (LinkResourceManager) this.linkResourceManagerProvider.get());
        injectCommonsEnvironment(entitlementLinkingDownFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
