package eu;

import android.content.Context;
import com.disney.wdpro.facilityui.fragments.y0;
import com.squareup.otto.StickyEventBus;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m0 implements dl0.e<l0> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<y0> configProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<kotlinx.coroutines.l0> dispatcherProvider;
    private final dl0.j<qt.m> facilityManagerProvider;
    private final dl0.j<List<au.w>> facilityTypesProvider;
    private final dl0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final dl0.j<h> searchScreenAnalyticsProvider;
    private final dl0.j<js.e0> searchSuggestionsRepositoryProvider;

    private m0(dl0.j<Context> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<y0> jVar3, dl0.j<qt.m> jVar4, dl0.j<js.e0> jVar5, dl0.j<h> jVar6, dl0.j<com.disney.wdpro.commons.monitor.v> jVar7, dl0.j<List<au.w>> jVar8, dl0.j<bp.a> jVar9, dl0.j<kotlinx.coroutines.l0> jVar10, dl0.j<kotlinx.coroutines.l0> jVar11) {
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

    public static m0 a(dl0.j<Context> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<y0> jVar3, dl0.j<qt.m> jVar4, dl0.j<js.e0> jVar5, dl0.j<h> jVar6, dl0.j<com.disney.wdpro.commons.monitor.v> jVar7, dl0.j<List<au.w>> jVar8, dl0.j<bp.a> jVar9, dl0.j<kotlinx.coroutines.l0> jVar10, dl0.j<kotlinx.coroutines.l0> jVar11) {
        return new m0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static l0 c(Context context, StickyEventBus stickyEventBus, y0 y0Var, qt.m mVar, js.e0 e0Var, h hVar, com.disney.wdpro.commons.monitor.v vVar, List<au.w> list, bp.a aVar, kotlinx.coroutines.l0 l0Var, kotlinx.coroutines.l0 l0Var2) {
        return new l0(context, stickyEventBus, y0Var, mVar, e0Var, hVar, vVar, list, aVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l0 get() {
        return c((Context) this.contextProvider.get(), (StickyEventBus) this.busProvider.get(), (y0) this.configProvider.get(), (qt.m) this.facilityManagerProvider.get(), (js.e0) this.searchSuggestionsRepositoryProvider.get(), (h) this.searchScreenAnalyticsProvider.get(), (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get(), (List) this.facilityTypesProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (kotlinx.coroutines.l0) this.dispatcherProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get());
    }
}
