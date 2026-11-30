package c30;

import android.content.Context;
import au.y;
import bp.l;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import kotlinx.coroutines.l0;
import qt.m;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d implements dl0.e<c> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<m> facilityManagerProvider;
    private final j<js.m> facilityRepositoryProvider;
    private final j<qt.j> facilityTypeContainerProvider;
    private final j<y> finderItemSorterProvider;
    private final j<com.google.common.base.m<k20.a>> flexibleFacilityProvider;
    private final j<l> glueTextUtilProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<StickyEventBus> stickyEventBusProvider;

    private d(j<m> jVar, j<js.m> jVar2, j<StickyEventBus> jVar3, j<l0> jVar4, j<l0> jVar5, j<qt.j> jVar6, j<Context> jVar7, j<l> jVar8, j<LiveConfigurations> jVar9, j<com.google.common.base.m<k20.a>> jVar10, j<y> jVar11, j<qm.j> jVar12) {
        this.facilityManagerProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.stickyEventBusProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
        this.mainDispatcherProvider = jVar5;
        this.facilityTypeContainerProvider = jVar6;
        this.contextProvider = jVar7;
        this.glueTextUtilProvider = jVar8;
        this.liveConfigurationsProvider = jVar9;
        this.flexibleFacilityProvider = jVar10;
        this.finderItemSorterProvider = jVar11;
        this.analyticsHelperProvider = jVar12;
    }

    public static d a(j<m> jVar, j<js.m> jVar2, j<StickyEventBus> jVar3, j<l0> jVar4, j<l0> jVar5, j<qt.j> jVar6, j<Context> jVar7, j<l> jVar8, j<LiveConfigurations> jVar9, j<com.google.common.base.m<k20.a>> jVar10, j<y> jVar11, j<qm.j> jVar12) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static c c(m mVar, js.m mVar2, StickyEventBus stickyEventBus, l0 l0Var, l0 l0Var2, qt.j jVar, Context context, l lVar, LiveConfigurations liveConfigurations, com.google.common.base.m<k20.a> mVar3, y yVar, qm.j jVar2) {
        return new c(mVar, mVar2, stickyEventBus, l0Var, l0Var2, jVar, context, lVar, liveConfigurations, mVar3, yVar, jVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((m) this.facilityManagerProvider.get(), (js.m) this.facilityRepositoryProvider.get(), (StickyEventBus) this.stickyEventBusProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get(), (qt.j) this.facilityTypeContainerProvider.get(), (Context) this.contextProvider.get(), (l) this.glueTextUtilProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.google.common.base.m) this.flexibleFacilityProvider.get(), (y) this.finderItemSorterProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
