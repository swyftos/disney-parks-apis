package com.disney.wdpro.eservices_ui.resort.facility;

import androidx.lifecycle.u1;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.facilityui.adapters.e;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class FacilitiesListFragment_MembersInjector implements im0.b<FacilitiesListFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<e> finderListAdapterProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private FacilitiesListFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<e> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.finderListAdapterProvider = jVar10;
    }

    public static im0.b<FacilitiesListFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<e> jVar10) {
        return new FacilitiesListFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectFinderListAdapter(FacilitiesListFragment facilitiesListFragment, e eVar) {
        facilitiesListFragment.finderListAdapter = eVar;
    }

    public void injectMembers(FacilitiesListFragment facilitiesListFragment) {
        g.d(facilitiesListFragment, (StickyEventBus) this.busProvider.get());
        g.a(facilitiesListFragment, (k) this.analyticsHelperProvider.get());
        g.c(facilitiesListFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(facilitiesListFragment, (o) this.crashHelperProvider.get());
        g.f(facilitiesListFragment, (c.b) this.navigationListenerProvider.get());
        g.g(facilitiesListFragment, (Optional) this.screenReporterProvider.get());
        g.h(facilitiesListFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(facilitiesListFragment, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.viewmodels.c.a(facilitiesListFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectFinderListAdapter(facilitiesListFragment, (e) this.finderListAdapterProvider.get());
    }
}
