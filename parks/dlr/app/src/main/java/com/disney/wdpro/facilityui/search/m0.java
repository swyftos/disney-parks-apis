package com.disney.wdpro.facilityui.search;

import android.content.Context;
import com.disney.wdpro.facilityui.fragments.y0;
import com.squareup.otto.StickyEventBus;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class m0 implements tk0.e<l0> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<y0> configProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<kotlinx.coroutines.l0> dispatcherProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;
    private final tk0.j<List<ro.w>> facilityTypesProvider;
    private final tk0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final tk0.j<h> searchScreenAnalyticsProvider;
    private final tk0.j<yn.d0> searchSuggestionsRepositoryProvider;

    private m0(tk0.j<Context> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<y0> jVar3, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar4, tk0.j<yn.d0> jVar5, tk0.j<h> jVar6, tk0.j<com.disney.wdpro.commons.monitor.v> jVar7, tk0.j<List<ro.w>> jVar8, tk0.j<com.disney.wdpro.commons.utils.a> jVar9, tk0.j<kotlinx.coroutines.l0> jVar10, tk0.j<kotlinx.coroutines.l0> jVar11) {
        this.contextProvider = jVar;
        this.busProvider = jVar2;
        this.configProvider = jVar3;
        this.facilityManagerProvider = jVar4;
        this.searchSuggestionsRepositoryProvider = jVar5;
        this.searchScreenAnalyticsProvider = jVar6;
        this.reachabilityMonitorProvider = jVar7;
        this.facilityTypesProvider = jVar8;
        this.appVersionUtilsProvider = jVar9;
        this.dispatcherProvider = jVar10;
        this.ioDispatcherProvider = jVar11;
    }

    public static m0 a(tk0.j<Context> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<y0> jVar3, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar4, tk0.j<yn.d0> jVar5, tk0.j<h> jVar6, tk0.j<com.disney.wdpro.commons.monitor.v> jVar7, tk0.j<List<ro.w>> jVar8, tk0.j<com.disney.wdpro.commons.utils.a> jVar9, tk0.j<kotlinx.coroutines.l0> jVar10, tk0.j<kotlinx.coroutines.l0> jVar11) {
        return new m0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static l0 c(Context context, StickyEventBus stickyEventBus, y0 y0Var, com.disney.wdpro.facilityui.manager.n nVar, yn.d0 d0Var, h hVar, com.disney.wdpro.commons.monitor.v vVar, List<ro.w> list, com.disney.wdpro.commons.utils.a aVar, kotlinx.coroutines.l0 l0Var, kotlinx.coroutines.l0 l0Var2) {
        return new l0(context, stickyEventBus, y0Var, nVar, d0Var, hVar, vVar, list, aVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l0 get() {
        return c((Context) this.contextProvider.get(), (StickyEventBus) this.busProvider.get(), (y0) this.configProvider.get(), (com.disney.wdpro.facilityui.manager.n) this.facilityManagerProvider.get(), (yn.d0) this.searchSuggestionsRepositoryProvider.get(), (h) this.searchScreenAnalyticsProvider.get(), (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get(), (List) this.facilityTypesProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (kotlinx.coroutines.l0) this.dispatcherProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get());
    }
}
