package com.disney.wdpro.eservices_ui.dine_plans.history;

import androidx.lifecycle.u1;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.ScrollableLayoutManager;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.DinePlansHistoryAdapter;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DinePlansHistoryDetailFragment_MembersInjector implements b<DinePlansHistoryDetailFragment> {
    private final j<DinePlansHistoryAdapter> adapterProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<ScrollableLayoutManager> scrollableLayoutManagerProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private DinePlansHistoryDetailFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<ScrollableLayoutManager> jVar10, j<DinePlansHistoryAdapter> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.scrollableLayoutManagerProvider = jVar10;
        this.adapterProvider = jVar11;
    }

    public static b<DinePlansHistoryDetailFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<ScrollableLayoutManager> jVar10, j<DinePlansHistoryAdapter> jVar11) {
        return new DinePlansHistoryDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAdapter(DinePlansHistoryDetailFragment dinePlansHistoryDetailFragment, DinePlansHistoryAdapter dinePlansHistoryAdapter) {
        dinePlansHistoryDetailFragment.adapter = dinePlansHistoryAdapter;
    }

    public static void injectScrollableLayoutManager(DinePlansHistoryDetailFragment dinePlansHistoryDetailFragment, ScrollableLayoutManager scrollableLayoutManager) {
        dinePlansHistoryDetailFragment.scrollableLayoutManager = scrollableLayoutManager;
    }

    public void injectMembers(DinePlansHistoryDetailFragment dinePlansHistoryDetailFragment) {
        g.d(dinePlansHistoryDetailFragment, (StickyEventBus) this.busProvider.get());
        g.a(dinePlansHistoryDetailFragment, (k) this.analyticsHelperProvider.get());
        g.c(dinePlansHistoryDetailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(dinePlansHistoryDetailFragment, (o) this.crashHelperProvider.get());
        g.f(dinePlansHistoryDetailFragment, (c.b) this.navigationListenerProvider.get());
        g.g(dinePlansHistoryDetailFragment, (Optional) this.screenReporterProvider.get());
        g.h(dinePlansHistoryDetailFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(dinePlansHistoryDetailFragment, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.viewmodels.c.a(dinePlansHistoryDetailFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectScrollableLayoutManager(dinePlansHistoryDetailFragment, (ScrollableLayoutManager) this.scrollableLayoutManagerProvider.get());
        injectAdapter(dinePlansHistoryDetailFragment, (DinePlansHistoryAdapter) this.adapterProvider.get());
    }
}
