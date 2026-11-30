package com.disney.wdpro.ticketsandpasses.linking.ui.activities;

import cm.a;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class KEntitlementLinkingActivity_MembersInjector implements b<KEntitlementLinkingActivity> {
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider2;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<EntitlementLinkingConfiguration> entitlementLinkingConfigurationProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private KEntitlementLinkingActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<EntitlementLinkingConfiguration> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<com.disney.wdpro.httpclient.authentication.f> jVar16, j<LinkResourceManager> jVar17) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.entitlementLinkingConfigurationProvider = jVar13;
        this.remoteConfigurationProvider = jVar14;
        this.appVersionUtilsProvider = jVar15;
        this.authenticationManagerProvider2 = jVar16;
        this.linkResourceManagerProvider = jVar17;
    }

    public static b<KEntitlementLinkingActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<EntitlementLinkingConfiguration> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<com.disney.wdpro.httpclient.authentication.f> jVar16, j<LinkResourceManager> jVar17) {
        return new KEntitlementLinkingActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectAppVersionUtils(KEntitlementLinkingActivity kEntitlementLinkingActivity, com.disney.wdpro.commons.utils.a aVar) {
        kEntitlementLinkingActivity.appVersionUtils = aVar;
    }

    public static void injectAuthenticationManager(KEntitlementLinkingActivity kEntitlementLinkingActivity, com.disney.wdpro.httpclient.authentication.f fVar) {
        kEntitlementLinkingActivity.authenticationManager = fVar;
    }

    public static void injectEntitlementLinkingConfiguration(KEntitlementLinkingActivity kEntitlementLinkingActivity, EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        kEntitlementLinkingActivity.entitlementLinkingConfiguration = entitlementLinkingConfiguration;
    }

    public static void injectLinkResourceManager(KEntitlementLinkingActivity kEntitlementLinkingActivity, LinkResourceManager linkResourceManager) {
        kEntitlementLinkingActivity.linkResourceManager = linkResourceManager;
    }

    public static void injectRemoteConfiguration(KEntitlementLinkingActivity kEntitlementLinkingActivity, RemoteConfiguration remoteConfiguration) {
        kEntitlementLinkingActivity.remoteConfiguration = remoteConfiguration;
    }

    public void injectMembers(KEntitlementLinkingActivity kEntitlementLinkingActivity) {
        e.e(kEntitlementLinkingActivity, (StickyEventBus) this.busProvider.get());
        e.d(kEntitlementLinkingActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(kEntitlementLinkingActivity, (c.b) this.navigationListenerProvider.get());
        e.b(kEntitlementLinkingActivity, (k) this.analyticsHelperProvider.get());
        e.f(kEntitlementLinkingActivity, (o) this.crashHelperProvider.get());
        e.a(kEntitlementLinkingActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(kEntitlementLinkingActivity, (f) this.androidInjectorProvider.get());
        e.h(kEntitlementLinkingActivity, (Optional) this.screenReporterProvider.get());
        e.i(kEntitlementLinkingActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(kEntitlementLinkingActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(kEntitlementLinkingActivity, (x) this.timeProvider.get());
        g.a(kEntitlementLinkingActivity, (i0) this.navigationBarStrategyProvider.get());
        injectEntitlementLinkingConfiguration(kEntitlementLinkingActivity, (EntitlementLinkingConfiguration) this.entitlementLinkingConfigurationProvider.get());
        injectRemoteConfiguration(kEntitlementLinkingActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(kEntitlementLinkingActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectAuthenticationManager(kEntitlementLinkingActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider2.get());
        injectLinkResourceManager(kEntitlementLinkingActivity, (LinkResourceManager) this.linkResourceManagerProvider.get());
    }
}
