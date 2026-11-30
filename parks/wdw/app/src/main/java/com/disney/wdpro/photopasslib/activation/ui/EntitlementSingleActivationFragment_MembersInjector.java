package com.disney.wdpro.photopasslib.activation.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes23.dex */
public final class EntitlementSingleActivationFragment_MembersInjector implements im0.b<EntitlementSingleActivationFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.x> appTimeZoneProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<PhotoPassConfig> servicesConfigProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private EntitlementSingleActivationFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PhotoPassConfig> jVar9, jm0.j<PhotoPassBannerHelper> jVar10, jm0.j<u1.c> jVar11, jm0.j<com.disney.wdpro.commons.x> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.servicesConfigProvider = jVar9;
        this.bannerHelperProvider = jVar10;
        this.viewModelFactoryProvider = jVar11;
        this.appTimeZoneProvider = jVar12;
    }

    public static im0.b<EntitlementSingleActivationFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PhotoPassConfig> jVar9, jm0.j<PhotoPassBannerHelper> jVar10, jm0.j<u1.c> jVar11, jm0.j<com.disney.wdpro.commons.x> jVar12) {
        return new EntitlementSingleActivationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectAppTimeZone(EntitlementSingleActivationFragment entitlementSingleActivationFragment, com.disney.wdpro.commons.x xVar) {
        entitlementSingleActivationFragment.appTimeZone = xVar;
    }

    public static void injectBannerHelper(EntitlementSingleActivationFragment entitlementSingleActivationFragment, PhotoPassBannerHelper photoPassBannerHelper) {
        entitlementSingleActivationFragment.bannerHelper = photoPassBannerHelper;
    }

    public static void injectServicesConfig(EntitlementSingleActivationFragment entitlementSingleActivationFragment, PhotoPassConfig photoPassConfig) {
        entitlementSingleActivationFragment.servicesConfig = photoPassConfig;
    }

    public static void injectViewModelFactory(EntitlementSingleActivationFragment entitlementSingleActivationFragment, u1.c cVar) {
        entitlementSingleActivationFragment.viewModelFactory = cVar;
    }

    public void injectMembers(EntitlementSingleActivationFragment entitlementSingleActivationFragment) {
        com.disney.wdpro.commons.g.d(entitlementSingleActivationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(entitlementSingleActivationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(entitlementSingleActivationFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(entitlementSingleActivationFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(entitlementSingleActivationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(entitlementSingleActivationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(entitlementSingleActivationFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(entitlementSingleActivationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectServicesConfig(entitlementSingleActivationFragment, (PhotoPassConfig) this.servicesConfigProvider.get());
        injectBannerHelper(entitlementSingleActivationFragment, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
        injectViewModelFactory(entitlementSingleActivationFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectAppTimeZone(entitlementSingleActivationFragment, (com.disney.wdpro.commons.x) this.appTimeZoneProvider.get());
    }
}
