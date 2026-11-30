package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusExploreLensFragment_MembersInjector implements sk0.b<ARPlusExploreLensFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ARPlusExploreLensFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<u1.c> jVar9) {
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

    public static sk0.b<ARPlusExploreLensFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<u1.c> jVar9) {
        return new ARPlusExploreLensFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectViewModelFactory(ARPlusExploreLensFragment aRPlusExploreLensFragment, u1.c cVar) {
        aRPlusExploreLensFragment.viewModelFactory = cVar;
    }

    public void injectMembers(ARPlusExploreLensFragment aRPlusExploreLensFragment) {
        com.disney.wdpro.commons.g.d(aRPlusExploreLensFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(aRPlusExploreLensFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(aRPlusExploreLensFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(aRPlusExploreLensFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(aRPlusExploreLensFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(aRPlusExploreLensFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(aRPlusExploreLensFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(aRPlusExploreLensFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectViewModelFactory(aRPlusExploreLensFragment, (u1.c) this.viewModelFactoryProvider.get());
    }
}
