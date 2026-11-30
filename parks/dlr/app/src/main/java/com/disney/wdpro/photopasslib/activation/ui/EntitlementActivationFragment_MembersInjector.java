package com.disney.wdpro.photopasslib.activation.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class EntitlementActivationFragment_MembersInjector implements sk0.b<EntitlementActivationFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.commons.x> appTimeZoneProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<PhotoPassConfig> servicesConfigProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private EntitlementActivationFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<PhotoPassConfig> jVar9, tk0.j<PhotoPassBannerHelper> jVar10, tk0.j<u1.c> jVar11, tk0.j<com.disney.wdpro.commons.x> jVar12) {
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

    public static sk0.b<EntitlementActivationFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<PhotoPassConfig> jVar9, tk0.j<PhotoPassBannerHelper> jVar10, tk0.j<u1.c> jVar11, tk0.j<com.disney.wdpro.commons.x> jVar12) {
        return new EntitlementActivationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectAppTimeZone(EntitlementActivationFragment entitlementActivationFragment, com.disney.wdpro.commons.x xVar) {
        entitlementActivationFragment.appTimeZone = xVar;
    }

    public static void injectBannerHelper(EntitlementActivationFragment entitlementActivationFragment, PhotoPassBannerHelper photoPassBannerHelper) {
        entitlementActivationFragment.bannerHelper = photoPassBannerHelper;
    }

    public static void injectServicesConfig(EntitlementActivationFragment entitlementActivationFragment, PhotoPassConfig photoPassConfig) {
        entitlementActivationFragment.servicesConfig = photoPassConfig;
    }

    public static void injectViewModelFactory(EntitlementActivationFragment entitlementActivationFragment, u1.c cVar) {
        entitlementActivationFragment.viewModelFactory = cVar;
    }

    public void injectMembers(EntitlementActivationFragment entitlementActivationFragment) {
        com.disney.wdpro.commons.g.d(entitlementActivationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(entitlementActivationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(entitlementActivationFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(entitlementActivationFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(entitlementActivationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(entitlementActivationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(entitlementActivationFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(entitlementActivationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectServicesConfig(entitlementActivationFragment, (PhotoPassConfig) this.servicesConfigProvider.get());
        injectBannerHelper(entitlementActivationFragment, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
        injectViewModelFactory(entitlementActivationFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectAppTimeZone(entitlementActivationFragment, (com.disney.wdpro.commons.x) this.appTimeZoneProvider.get());
    }
}
