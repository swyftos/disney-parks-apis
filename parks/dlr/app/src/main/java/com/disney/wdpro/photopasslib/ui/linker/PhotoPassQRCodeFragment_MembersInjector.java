package com.disney.wdpro.photopasslib.ui.linker;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassQRCodeFragment_MembersInjector implements sk0.b<PhotoPassQRCodeFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private PhotoPassQRCodeFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
    }

    public static sk0.b<PhotoPassQRCodeFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9) {
        return new PhotoPassQRCodeFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectViewModelFactory(PhotoPassQRCodeFragment photoPassQRCodeFragment, u1.c cVar) {
        photoPassQRCodeFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PhotoPassQRCodeFragment photoPassQRCodeFragment) {
        g.d(photoPassQRCodeFragment, (StickyEventBus) this.busProvider.get());
        g.a(photoPassQRCodeFragment, (k) this.analyticsHelperProvider.get());
        g.c(photoPassQRCodeFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(photoPassQRCodeFragment, (o) this.crashHelperProvider.get());
        g.f(photoPassQRCodeFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(photoPassQRCodeFragment, (Optional) this.screenReporterProvider.get());
        g.h(photoPassQRCodeFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(photoPassQRCodeFragment, (f) this.androidInjectorProvider.get());
        injectViewModelFactory(photoPassQRCodeFragment, (u1.c) this.viewModelFactoryProvider.get());
    }
}
