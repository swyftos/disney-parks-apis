package com.disney.wdpro.commerce_hybrid_ui.dine.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class DineHybridDownScreenFragment_MembersInjector implements sk0.b<DineHybridDownScreenFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private DineHybridDownScreenFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<GlobalResourceManager> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.globalResourceManagerProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
    }

    public static sk0.b<DineHybridDownScreenFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<GlobalResourceManager> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11) {
        return new DineHybridDownScreenFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAppVersionUtils(DineHybridDownScreenFragment dineHybridDownScreenFragment, com.disney.wdpro.commons.utils.a aVar) {
        dineHybridDownScreenFragment.appVersionUtils = aVar;
    }

    public static void injectGlobalResourceManager(DineHybridDownScreenFragment dineHybridDownScreenFragment, GlobalResourceManager globalResourceManager) {
        dineHybridDownScreenFragment.globalResourceManager = globalResourceManager;
    }

    public static void injectRemoteConfiguration(DineHybridDownScreenFragment dineHybridDownScreenFragment, RemoteConfiguration remoteConfiguration) {
        dineHybridDownScreenFragment.remoteConfiguration = remoteConfiguration;
    }

    public void injectMembers(DineHybridDownScreenFragment dineHybridDownScreenFragment) {
        com.disney.wdpro.commons.g.d(dineHybridDownScreenFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(dineHybridDownScreenFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(dineHybridDownScreenFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(dineHybridDownScreenFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(dineHybridDownScreenFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(dineHybridDownScreenFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(dineHybridDownScreenFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(dineHybridDownScreenFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectGlobalResourceManager(dineHybridDownScreenFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        injectRemoteConfiguration(dineHybridDownScreenFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(dineHybridDownScreenFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
