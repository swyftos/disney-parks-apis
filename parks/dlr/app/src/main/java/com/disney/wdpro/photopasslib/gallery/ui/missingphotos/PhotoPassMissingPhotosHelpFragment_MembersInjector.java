package com.disney.wdpro.photopasslib.gallery.ui.missingphotos;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassMissingPhotosHelpFragment_MembersInjector implements sk0.b<PhotoPassMissingPhotosHelpFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<PhotoPassBannerHelper> bannerHelperProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private PhotoPassMissingPhotosHelpFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<PhotoPassBannerHelper> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.bannerHelperProvider = jVar10;
    }

    public static sk0.b<PhotoPassMissingPhotosHelpFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<PhotoPassBannerHelper> jVar10) {
        return new PhotoPassMissingPhotosHelpFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectBannerHelper(PhotoPassMissingPhotosHelpFragment photoPassMissingPhotosHelpFragment, PhotoPassBannerHelper photoPassBannerHelper) {
        photoPassMissingPhotosHelpFragment.bannerHelper = photoPassBannerHelper;
    }

    public static void injectViewModelFactory(PhotoPassMissingPhotosHelpFragment photoPassMissingPhotosHelpFragment, u1.c cVar) {
        photoPassMissingPhotosHelpFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PhotoPassMissingPhotosHelpFragment photoPassMissingPhotosHelpFragment) {
        g.d(photoPassMissingPhotosHelpFragment, (StickyEventBus) this.busProvider.get());
        g.a(photoPassMissingPhotosHelpFragment, (k) this.analyticsHelperProvider.get());
        g.c(photoPassMissingPhotosHelpFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(photoPassMissingPhotosHelpFragment, (o) this.crashHelperProvider.get());
        g.f(photoPassMissingPhotosHelpFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(photoPassMissingPhotosHelpFragment, (Optional) this.screenReporterProvider.get());
        g.h(photoPassMissingPhotosHelpFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(photoPassMissingPhotosHelpFragment, (f) this.androidInjectorProvider.get());
        injectViewModelFactory(photoPassMissingPhotosHelpFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectBannerHelper(photoPassMissingPhotosHelpFragment, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
    }
}
