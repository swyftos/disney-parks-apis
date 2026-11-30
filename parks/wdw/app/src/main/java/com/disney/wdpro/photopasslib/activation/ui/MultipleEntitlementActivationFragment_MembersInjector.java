package com.disney.wdpro.photopasslib.activation.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes23.dex */
public final class MultipleEntitlementActivationFragment_MembersInjector implements im0.b<MultipleEntitlementActivationFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.x> appTimeZoneProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<PhotoPassConfig> servicesConfigProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private MultipleEntitlementActivationFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PhotoPassConfig> jVar9, jm0.j<u1.c> jVar10, jm0.j<com.disney.wdpro.commons.x> jVar11) {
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

    public static im0.b<MultipleEntitlementActivationFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PhotoPassConfig> jVar9, jm0.j<u1.c> jVar10, jm0.j<com.disney.wdpro.commons.x> jVar11) {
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
        com.disney.wdpro.commons.g.c(multipleEntitlementActivationFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(multipleEntitlementActivationFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(multipleEntitlementActivationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(multipleEntitlementActivationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(multipleEntitlementActivationFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(multipleEntitlementActivationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectServicesConfig(multipleEntitlementActivationFragment, (PhotoPassConfig) this.servicesConfigProvider.get());
        injectViewModelFactory(multipleEntitlementActivationFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectAppTimeZone(multipleEntitlementActivationFragment, (com.disney.wdpro.commons.x) this.appTimeZoneProvider.get());
    }
}
