package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import androidx.lifecycle.u1;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusLensPreviewFragment_MembersInjector implements sk0.b<ARPlusLensPreviewFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private ARPlusLensPreviewFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<u1.c> jVar9) {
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

    public static sk0.b<ARPlusLensPreviewFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<u1.c> jVar9) {
        return new ARPlusLensPreviewFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectViewModelFactory(ARPlusLensPreviewFragment aRPlusLensPreviewFragment, u1.c cVar) {
        aRPlusLensPreviewFragment.viewModelFactory = cVar;
    }

    public void injectMembers(ARPlusLensPreviewFragment aRPlusLensPreviewFragment) {
        com.disney.wdpro.commons.g.d(aRPlusLensPreviewFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(aRPlusLensPreviewFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(aRPlusLensPreviewFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(aRPlusLensPreviewFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(aRPlusLensPreviewFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(aRPlusLensPreviewFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(aRPlusLensPreviewFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(aRPlusLensPreviewFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectViewModelFactory(aRPlusLensPreviewFragment, (u1.c) this.viewModelFactoryProvider.get());
    }
}
