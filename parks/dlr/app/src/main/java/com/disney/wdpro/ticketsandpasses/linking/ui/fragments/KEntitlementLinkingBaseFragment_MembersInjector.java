package com.disney.wdpro.ticketsandpasses.linking.ui.fragments;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class KEntitlementLinkingBaseFragment_MembersInjector implements sk0.b<KEntitlementLinkingBaseFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<EntitlementLinkingConfiguration> entitlementLinkingConfigurationProvider;
    private final j<KLinkManager> linkManagerProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private KEntitlementLinkingBaseFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<u1.c> jVar9, j<KLinkManager> jVar10, j<EntitlementLinkingConfiguration> jVar11, j<LinkResourceManager> jVar12, j<RemoteConfiguration> jVar13, j<n> jVar14) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.linkManagerProvider = jVar10;
        this.entitlementLinkingConfigurationProvider = jVar11;
        this.linkResourceManagerProvider = jVar12;
        this.remoteConfigurationProvider = jVar13;
        this.parkAppConfigurationProvider = jVar14;
    }

    public static sk0.b<KEntitlementLinkingBaseFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<u1.c> jVar9, j<KLinkManager> jVar10, j<EntitlementLinkingConfiguration> jVar11, j<LinkResourceManager> jVar12, j<RemoteConfiguration> jVar13, j<n> jVar14) {
        return new KEntitlementLinkingBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectEntitlementLinkingConfiguration(KEntitlementLinkingBaseFragment kEntitlementLinkingBaseFragment, EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        kEntitlementLinkingBaseFragment.entitlementLinkingConfiguration = entitlementLinkingConfiguration;
    }

    public static void injectLinkManager(KEntitlementLinkingBaseFragment kEntitlementLinkingBaseFragment, KLinkManager kLinkManager) {
        kEntitlementLinkingBaseFragment.linkManager = kLinkManager;
    }

    public static void injectLinkResourceManager(KEntitlementLinkingBaseFragment kEntitlementLinkingBaseFragment, LinkResourceManager linkResourceManager) {
        kEntitlementLinkingBaseFragment.linkResourceManager = linkResourceManager;
    }

    public static void injectParkAppConfiguration(KEntitlementLinkingBaseFragment kEntitlementLinkingBaseFragment, n nVar) {
        kEntitlementLinkingBaseFragment.parkAppConfiguration = nVar;
    }

    public static void injectRemoteConfiguration(KEntitlementLinkingBaseFragment kEntitlementLinkingBaseFragment, RemoteConfiguration remoteConfiguration) {
        kEntitlementLinkingBaseFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectViewModelFactory(KEntitlementLinkingBaseFragment kEntitlementLinkingBaseFragment, u1.c cVar) {
        kEntitlementLinkingBaseFragment.viewModelFactory = cVar;
    }

    public void injectMembers(KEntitlementLinkingBaseFragment kEntitlementLinkingBaseFragment) {
        g.d(kEntitlementLinkingBaseFragment, (StickyEventBus) this.busProvider.get());
        g.a(kEntitlementLinkingBaseFragment, (k) this.analyticsHelperProvider.get());
        g.c(kEntitlementLinkingBaseFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(kEntitlementLinkingBaseFragment, (o) this.crashHelperProvider.get());
        g.f(kEntitlementLinkingBaseFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(kEntitlementLinkingBaseFragment, (Optional) this.screenReporterProvider.get());
        g.h(kEntitlementLinkingBaseFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(kEntitlementLinkingBaseFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectViewModelFactory(kEntitlementLinkingBaseFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectLinkManager(kEntitlementLinkingBaseFragment, (KLinkManager) this.linkManagerProvider.get());
        injectEntitlementLinkingConfiguration(kEntitlementLinkingBaseFragment, (EntitlementLinkingConfiguration) this.entitlementLinkingConfigurationProvider.get());
        injectLinkResourceManager(kEntitlementLinkingBaseFragment, (LinkResourceManager) this.linkResourceManagerProvider.get());
        injectRemoteConfiguration(kEntitlementLinkingBaseFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectParkAppConfiguration(kEntitlementLinkingBaseFragment, (n) this.parkAppConfigurationProvider.get());
    }
}
