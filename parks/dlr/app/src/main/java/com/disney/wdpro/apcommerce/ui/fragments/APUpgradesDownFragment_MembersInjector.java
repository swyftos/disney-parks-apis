package com.disney.wdpro.apcommerce.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APUpgradesDownFragment_MembersInjector implements sk0.b<APUpgradesDownFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private APUpgradesDownFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<APCommerceConfiguration> jVar9, j<com.disney.wdpro.commons.j> jVar10, j<GlobalResourceManager> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.apCommerceConfigurationProvider = jVar9;
        this.commonsEnvironmentProvider = jVar10;
        this.globalResourceManagerProvider = jVar11;
    }

    public static sk0.b<APUpgradesDownFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<APCommerceConfiguration> jVar9, j<com.disney.wdpro.commons.j> jVar10, j<GlobalResourceManager> jVar11) {
        return new APUpgradesDownFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectGlobalResourceManager(APUpgradesDownFragment aPUpgradesDownFragment, GlobalResourceManager globalResourceManager) {
        aPUpgradesDownFragment.globalResourceManager = globalResourceManager;
    }

    public void injectMembers(APUpgradesDownFragment aPUpgradesDownFragment) {
        com.disney.wdpro.commons.g.d(aPUpgradesDownFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(aPUpgradesDownFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(aPUpgradesDownFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(aPUpgradesDownFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(aPUpgradesDownFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(aPUpgradesDownFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(aPUpgradesDownFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(aPUpgradesDownFragment, (dagger.android.f) this.androidInjectorProvider.get());
        APCommerceBaseDownFragment_MembersInjector.injectApCommerceConfiguration(aPUpgradesDownFragment, (APCommerceConfiguration) this.apCommerceConfigurationProvider.get());
        APCommerceBaseDownFragment_MembersInjector.injectCommonsEnvironment(aPUpgradesDownFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectGlobalResourceManager(aPUpgradesDownFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
