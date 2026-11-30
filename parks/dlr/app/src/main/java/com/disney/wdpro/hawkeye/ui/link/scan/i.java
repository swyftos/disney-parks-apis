package com.disney.wdpro.hawkeye.ui.link.scan;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<h> {
    private final j<ay.a> alternateAssignFlowNavigationEntryProvider;
    private final j<qx.a> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<ay.b> navigationHelperProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<com.disney.wdpro.hawkeye.domain.link.usecase.a> productLookupUseCaseProvider;
    private final j<tq.b<zr.a>> screenContentRepositoryProvider;
    private final j<fy.a> viewItemsFactoryProvider;

    private i(j<tq.b<zr.a>> jVar, j<fy.a> jVar2, j<ay.b> jVar3, j<com.disney.wdpro.hawkeye.domain.link.usecase.a> jVar4, j<ay.a> jVar5, j<o> jVar6, j<qx.a> jVar7, j<n> jVar8) {
        this.screenContentRepositoryProvider = jVar;
        this.viewItemsFactoryProvider = jVar2;
        this.navigationHelperProvider = jVar3;
        this.productLookupUseCaseProvider = jVar4;
        this.alternateAssignFlowNavigationEntryProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
    }

    public static i a(j<tq.b<zr.a>> jVar, j<fy.a> jVar2, j<ay.b> jVar3, j<com.disney.wdpro.hawkeye.domain.link.usecase.a> jVar4, j<ay.a> jVar5, j<o> jVar6, j<qx.a> jVar7, j<n> jVar8) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static h c(tq.b<zr.a> bVar, fy.a aVar, ay.b bVar2, com.disney.wdpro.hawkeye.domain.link.usecase.a aVar2, ay.a aVar3, o oVar, qx.a aVar4, n nVar) {
        return new h(bVar, aVar, bVar2, aVar2, aVar3, oVar, aVar4, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((tq.b) this.screenContentRepositoryProvider.get(), (fy.a) this.viewItemsFactoryProvider.get(), (ay.b) this.navigationHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.link.usecase.a) this.productLookupUseCaseProvider.get(), (ay.a) this.alternateAssignFlowNavigationEntryProvider.get(), (o) this.crashHelperProvider.get(), (qx.a) this.analyticsHelperProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
