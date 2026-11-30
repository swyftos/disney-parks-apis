package com.disney.wdpro.photopasslib.ezprint.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class EzPrintActivity_MembersInjector implements sk0.b<EzPrintActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<PhotoPassBannerHelper> bannerHelperProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<PhotoPassServicesConfig> photoPassServicesConfigProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<PhotoPassURLProvider> urlProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private EzPrintActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<u1.c> jVar13, j<PhotoPassBannerHelper> jVar14, j<PhotoPassURLProvider> jVar15, j<PhotoPassServicesConfig> jVar16) {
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
        this.viewModelFactoryProvider = jVar13;
        this.bannerHelperProvider = jVar14;
        this.urlProvider = jVar15;
        this.photoPassServicesConfigProvider = jVar16;
    }

    public static sk0.b<EzPrintActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<u1.c> jVar13, j<PhotoPassBannerHelper> jVar14, j<PhotoPassURLProvider> jVar15, j<PhotoPassServicesConfig> jVar16) {
        return new EzPrintActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectBannerHelper(EzPrintActivity ezPrintActivity, PhotoPassBannerHelper photoPassBannerHelper) {
        ezPrintActivity.bannerHelper = photoPassBannerHelper;
    }

    public static void injectPhotoPassServicesConfig(EzPrintActivity ezPrintActivity, PhotoPassServicesConfig photoPassServicesConfig) {
        ezPrintActivity.photoPassServicesConfig = photoPassServicesConfig;
    }

    public static void injectUrlProvider(EzPrintActivity ezPrintActivity, PhotoPassURLProvider photoPassURLProvider) {
        ezPrintActivity.urlProvider = photoPassURLProvider;
    }

    public static void injectViewModelFactory(EzPrintActivity ezPrintActivity, u1.c cVar) {
        ezPrintActivity.viewModelFactory = cVar;
    }

    public void injectMembers(EzPrintActivity ezPrintActivity) {
        e.e(ezPrintActivity, (StickyEventBus) this.busProvider.get());
        e.d(ezPrintActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(ezPrintActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(ezPrintActivity, (k) this.analyticsHelperProvider.get());
        e.f(ezPrintActivity, (o) this.crashHelperProvider.get());
        e.a(ezPrintActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(ezPrintActivity, (f) this.androidInjectorProvider.get());
        e.h(ezPrintActivity, (Optional) this.screenReporterProvider.get());
        e.i(ezPrintActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(ezPrintActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(ezPrintActivity, (x) this.timeProvider.get());
        g.a(ezPrintActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(ezPrintActivity, (u1.c) this.viewModelFactoryProvider.get());
        injectBannerHelper(ezPrintActivity, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
        injectUrlProvider(ezPrintActivity, (PhotoPassURLProvider) this.urlProvider.get());
        injectPhotoPassServicesConfig(ezPrintActivity, (PhotoPassServicesConfig) this.photoPassServicesConfigProvider.get());
    }
}
