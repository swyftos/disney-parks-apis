package com.disney.wdpro.photopasslib.ui.linker.auto;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassIdScanFragment_MembersInjector implements sk0.b<PhotoPassIdScanFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<PhotoPassBannerHelper> bannerHelperProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<PhotoPassConfig> servicesConfigProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private PhotoPassIdScanFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<PhotoPassConfig> jVar10, j<PhotoPassBannerHelper> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.servicesConfigProvider = jVar10;
        this.bannerHelperProvider = jVar11;
    }

    public static sk0.b<PhotoPassIdScanFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<PhotoPassConfig> jVar10, j<PhotoPassBannerHelper> jVar11) {
        return new PhotoPassIdScanFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectBannerHelper(PhotoPassIdScanFragment photoPassIdScanFragment, PhotoPassBannerHelper photoPassBannerHelper) {
        photoPassIdScanFragment.bannerHelper = photoPassBannerHelper;
    }

    public static void injectServicesConfig(PhotoPassIdScanFragment photoPassIdScanFragment, PhotoPassConfig photoPassConfig) {
        photoPassIdScanFragment.servicesConfig = photoPassConfig;
    }

    public static void injectViewModelFactory(PhotoPassIdScanFragment photoPassIdScanFragment, u1.c cVar) {
        photoPassIdScanFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PhotoPassIdScanFragment photoPassIdScanFragment) {
        g.d(photoPassIdScanFragment, (StickyEventBus) this.busProvider.get());
        g.a(photoPassIdScanFragment, (k) this.analyticsHelperProvider.get());
        g.c(photoPassIdScanFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(photoPassIdScanFragment, (o) this.crashHelperProvider.get());
        g.f(photoPassIdScanFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(photoPassIdScanFragment, (Optional) this.screenReporterProvider.get());
        g.h(photoPassIdScanFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(photoPassIdScanFragment, (f) this.androidInjectorProvider.get());
        injectViewModelFactory(photoPassIdScanFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectServicesConfig(photoPassIdScanFragment, (PhotoPassConfig) this.servicesConfigProvider.get());
        injectBannerHelper(photoPassIdScanFragment, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
    }
}
