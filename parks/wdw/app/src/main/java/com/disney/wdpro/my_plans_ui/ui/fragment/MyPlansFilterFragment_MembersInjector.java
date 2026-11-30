package com.disney.wdpro.my_plans_ui.ui.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class MyPlansFilterFragment_MembersInjector implements im0.b<MyPlansFilterFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<MyPlansRepository> myPlansRepositoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;

    private MyPlansFilterFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<MyPlansRepository> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.myPlansRepositoryProvider = jVar9;
    }

    public static im0.b<MyPlansFilterFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<MyPlansRepository> jVar9) {
        return new MyPlansFilterFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectMyPlansRepository(MyPlansFilterFragment myPlansFilterFragment, MyPlansRepository myPlansRepository) {
        myPlansFilterFragment.myPlansRepository = myPlansRepository;
    }

    public void injectMembers(MyPlansFilterFragment myPlansFilterFragment) {
        g.d(myPlansFilterFragment, (StickyEventBus) this.busProvider.get());
        g.a(myPlansFilterFragment, (k) this.analyticsHelperProvider.get());
        g.c(myPlansFilterFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(myPlansFilterFragment, (o) this.crashHelperProvider.get());
        g.f(myPlansFilterFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(myPlansFilterFragment, (Optional) this.screenReporterProvider.get());
        g.h(myPlansFilterFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(myPlansFilterFragment, (f) this.androidInjectorProvider.get());
        injectMyPlansRepository(myPlansFilterFragment, (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
