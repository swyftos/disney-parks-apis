package com.disney.wdpro.eservices_ui.resort.detail;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortReservationDetailFragment_MembersInjector implements im0.b<ResortReservationDetailFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<x> timeProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ResortReservationDetailFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<u1.c> jVar9, j<x> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.timeProvider = jVar10;
    }

    public static im0.b<ResortReservationDetailFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<u1.c> jVar9, j<x> jVar10) {
        return new ResortReservationDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectTime(ResortReservationDetailFragment resortReservationDetailFragment, x xVar) {
        resortReservationDetailFragment.time = xVar;
    }

    public void injectMembers(ResortReservationDetailFragment resortReservationDetailFragment) {
        com.disney.wdpro.commons.g.d(resortReservationDetailFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(resortReservationDetailFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(resortReservationDetailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(resortReservationDetailFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(resortReservationDetailFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(resortReservationDetailFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(resortReservationDetailFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(resortReservationDetailFragment, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.viewmodels.c.a(resortReservationDetailFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectTime(resortReservationDetailFragment, (x) this.timeProvider.get());
    }
}
