package com.disney.wdpro.photopasslib.ar_plus.lens.presentation;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusRestrictionsFragment_MembersInjector implements sk0.b<ARPlusRestrictionsFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ARPlusRestrictionsFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9) {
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

    public static sk0.b<ARPlusRestrictionsFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9) {
        return new ARPlusRestrictionsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectViewModelFactory(ARPlusRestrictionsFragment aRPlusRestrictionsFragment, u1.c cVar) {
        aRPlusRestrictionsFragment.viewModelFactory = cVar;
    }

    public void injectMembers(ARPlusRestrictionsFragment aRPlusRestrictionsFragment) {
        g.d(aRPlusRestrictionsFragment, (StickyEventBus) this.busProvider.get());
        g.a(aRPlusRestrictionsFragment, (k) this.analyticsHelperProvider.get());
        g.c(aRPlusRestrictionsFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(aRPlusRestrictionsFragment, (o) this.crashHelperProvider.get());
        g.f(aRPlusRestrictionsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(aRPlusRestrictionsFragment, (Optional) this.screenReporterProvider.get());
        g.h(aRPlusRestrictionsFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(aRPlusRestrictionsFragment, (f) this.androidInjectorProvider.get());
        injectViewModelFactory(aRPlusRestrictionsFragment, (u1.c) this.viewModelFactoryProvider.get());
    }
}
