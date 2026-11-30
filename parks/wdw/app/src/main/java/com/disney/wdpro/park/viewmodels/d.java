package com.disney.wdpro.park.viewmodels;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.manager.p;
import com.squareup.otto.StickyEventBus;
import gp.y;
import jm0.j;
import kotlinx.coroutines.l0;
import oo.m;

/* JADX INFO: loaded from: classes22.dex */
public final class d implements jm0.e<c> {
    private final j<k> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<p> facilityManagerProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final j<y> finderItemSorterProvider;
    private final j<com.google.common.base.p<q40.a>> flexibleFacilityProvider;
    private final j<l> glueTextUtilProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<StickyEventBus> stickyEventBusProvider;

    private d(j<p> jVar, j<m> jVar2, j<StickyEventBus> jVar3, j<l0> jVar4, j<l0> jVar5, j<com.disney.wdpro.facilityui.manager.m> jVar6, j<Context> jVar7, j<l> jVar8, j<LiveConfigurations> jVar9, j<com.google.common.base.p<q40.a>> jVar10, j<y> jVar11, j<k> jVar12) {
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

    public static d a(j<p> jVar, j<m> jVar2, j<StickyEventBus> jVar3, j<l0> jVar4, j<l0> jVar5, j<com.disney.wdpro.facilityui.manager.m> jVar6, j<Context> jVar7, j<l> jVar8, j<LiveConfigurations> jVar9, j<com.google.common.base.p<q40.a>> jVar10, j<y> jVar11, j<k> jVar12) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static c c(p pVar, m mVar, StickyEventBus stickyEventBus, l0 l0Var, l0 l0Var2, com.disney.wdpro.facilityui.manager.m mVar2, Context context, l lVar, LiveConfigurations liveConfigurations, com.google.common.base.p<q40.a> pVar2, y yVar, k kVar) {
        return new c(pVar, mVar, stickyEventBus, l0Var, l0Var2, mVar2, context, lVar, liveConfigurations, pVar2, yVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((p) this.facilityManagerProvider.get(), (m) this.facilityRepositoryProvider.get(), (StickyEventBus) this.stickyEventBusProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get(), (Context) this.contextProvider.get(), (l) this.glueTextUtilProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.google.common.base.p) this.flexibleFacilityProvider.get(), (y) this.finderItemSorterProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
