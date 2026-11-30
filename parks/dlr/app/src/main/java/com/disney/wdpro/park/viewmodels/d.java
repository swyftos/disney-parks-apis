package com.disney.wdpro.park.viewmodels;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.manager.n;
import com.google.common.base.p;
import com.squareup.otto.StickyEventBus;
import kotlinx.coroutines.l0;
import ro.y;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class d implements tk0.e<c> {
    private final j<k> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<n> facilityManagerProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<com.disney.wdpro.facilityui.manager.k> facilityTypeContainerProvider;
    private final j<y> finderItemSorterProvider;
    private final j<p<c40.a>> flexibleFacilityProvider;
    private final j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<StickyEventBus> stickyEventBusProvider;

    private d(j<n> jVar, j<l> jVar2, j<StickyEventBus> jVar3, j<l0> jVar4, j<l0> jVar5, j<com.disney.wdpro.facilityui.manager.k> jVar6, j<Context> jVar7, j<com.disney.wdpro.commons.utils.l> jVar8, j<LiveConfigurations> jVar9, j<p<c40.a>> jVar10, j<y> jVar11, j<k> jVar12) {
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

    public static d a(j<n> jVar, j<l> jVar2, j<StickyEventBus> jVar3, j<l0> jVar4, j<l0> jVar5, j<com.disney.wdpro.facilityui.manager.k> jVar6, j<Context> jVar7, j<com.disney.wdpro.commons.utils.l> jVar8, j<LiveConfigurations> jVar9, j<p<c40.a>> jVar10, j<y> jVar11, j<k> jVar12) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static c c(n nVar, l lVar, StickyEventBus stickyEventBus, l0 l0Var, l0 l0Var2, com.disney.wdpro.facilityui.manager.k kVar, Context context, com.disney.wdpro.commons.utils.l lVar2, LiveConfigurations liveConfigurations, p<c40.a> pVar, y yVar, k kVar2) {
        return new c(nVar, lVar, stickyEventBus, l0Var, l0Var2, kVar, context, lVar2, liveConfigurations, pVar, yVar, kVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((n) this.facilityManagerProvider.get(), (l) this.facilityRepositoryProvider.get(), (StickyEventBus) this.stickyEventBusProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get(), (com.disney.wdpro.facilityui.manager.k) this.facilityTypeContainerProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (p) this.flexibleFacilityProvider.get(), (y) this.finderItemSorterProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
