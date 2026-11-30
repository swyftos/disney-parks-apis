package com.disney.wdpro.photopasslib.activation.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class MultipleEntitlementActivationFragment_MembersInjector implements sk0.b<MultipleEntitlementActivationFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.commons.x> appTimeZoneProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<PhotoPassConfig> servicesConfigProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private MultipleEntitlementActivationFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<PhotoPassConfig> jVar9, tk0.j<u1.c> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.servicesConfigProvider = jVar9;
        this.viewModelFactoryProvider = jVar10;
        this.appTimeZoneProvider = jVar11;
    }

    public static sk0.b<MultipleEntitlementActivationFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<PhotoPassConfig> jVar9, tk0.j<u1.c> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11) {
        return new MultipleEntitlementActivationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAppTimeZone(MultipleEntitlementActivationFragment multipleEntitlementActivationFragment, com.disney.wdpro.commons.x xVar) {
        multipleEntitlementActivationFragment.appTimeZone = xVar;
    }

    public static void injectServicesConfig(MultipleEntitlementActivationFragment multipleEntitlementActivationFragment, PhotoPassConfig photoPassConfig) {
        multipleEntitlementActivationFragment.servicesConfig = photoPassConfig;
    }

    public static void injectViewModelFactory(MultipleEntitlementActivationFragment multipleEntitlementActivationFragment, u1.c cVar) {
        multipleEntitlementActivationFragment.viewModelFactory = cVar;
    }

    public void injectMembers(MultipleEntitlementActivationFragment multipleEntitlementActivationFragment) {
        com.disney.wdpro.commons.g.d(multipleEntitlementActivationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(multipleEntitlementActivationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(multipleEntitlementActivationFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(multipleEntitlementActivationFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(multipleEntitlementActivationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(multipleEntitlementActivationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(multipleEntitlementActivationFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(multipleEntitlementActivationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectServicesConfig(multipleEntitlementActivationFragment, (PhotoPassConfig) this.servicesConfigProvider.get());
        injectViewModelFactory(multipleEntitlementActivationFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectAppTimeZone(multipleEntitlementActivationFragment, (com.disney.wdpro.commons.x) this.appTimeZoneProvider.get());
    }
}
