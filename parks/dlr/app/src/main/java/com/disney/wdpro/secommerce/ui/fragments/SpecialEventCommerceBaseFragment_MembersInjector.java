package com.disney.wdpro.secommerce.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceBaseFragment_MembersInjector implements sk0.b<SpecialEventCommerceBaseFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<SpecialEventCommerceConfiguration> configurationProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private SpecialEventCommerceBaseFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.configurationProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.commonsEnvironmentProvider = jVar12;
        this.cbCommerceSpecialEventsManagerProvider = jVar13;
    }

    public static sk0.b<SpecialEventCommerceBaseFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13) {
        return new SpecialEventCommerceBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectAppVersionUtils(SpecialEventCommerceBaseFragment specialEventCommerceBaseFragment, com.disney.wdpro.commons.utils.a aVar) {
        specialEventCommerceBaseFragment.appVersionUtils = aVar;
    }

    public static void injectCbCommerceSpecialEventsManager(SpecialEventCommerceBaseFragment specialEventCommerceBaseFragment, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        specialEventCommerceBaseFragment.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
    }

    public static void injectCommonsEnvironment(SpecialEventCommerceBaseFragment specialEventCommerceBaseFragment, com.disney.wdpro.commons.j jVar) {
        specialEventCommerceBaseFragment.commonsEnvironment = jVar;
    }

    public static void injectConfiguration(SpecialEventCommerceBaseFragment specialEventCommerceBaseFragment, SpecialEventCommerceConfiguration specialEventCommerceConfiguration) {
        specialEventCommerceBaseFragment.configuration = specialEventCommerceConfiguration;
    }

    public static void injectRemoteConfiguration(SpecialEventCommerceBaseFragment specialEventCommerceBaseFragment, RemoteConfiguration remoteConfiguration) {
        specialEventCommerceBaseFragment.remoteConfiguration = remoteConfiguration;
    }

    public void injectMembers(SpecialEventCommerceBaseFragment specialEventCommerceBaseFragment) {
        g.d(specialEventCommerceBaseFragment, (StickyEventBus) this.busProvider.get());
        g.a(specialEventCommerceBaseFragment, (k) this.analyticsHelperProvider.get());
        g.c(specialEventCommerceBaseFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(specialEventCommerceBaseFragment, (o) this.crashHelperProvider.get());
        g.f(specialEventCommerceBaseFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(specialEventCommerceBaseFragment, (Optional) this.screenReporterProvider.get());
        g.h(specialEventCommerceBaseFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(specialEventCommerceBaseFragment, (f) this.androidInjectorProvider.get());
        injectConfiguration(specialEventCommerceBaseFragment, (SpecialEventCommerceConfiguration) this.configurationProvider.get());
        injectRemoteConfiguration(specialEventCommerceBaseFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(specialEventCommerceBaseFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectCommonsEnvironment(specialEventCommerceBaseFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectCbCommerceSpecialEventsManager(specialEventCommerceBaseFragment, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
    }
}
