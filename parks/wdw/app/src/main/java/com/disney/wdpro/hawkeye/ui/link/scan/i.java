package com.disney.wdpro.hawkeye.ui.link.scan;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<h> {
    private final j<oy.a> alternateAssignFlowNavigationEntryProvider;
    private final j<ey.a> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<oy.b> navigationHelperProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<com.disney.wdpro.hawkeye.domain.link.usecase.a> productLookupUseCaseProvider;
    private final j<hr.b<ns.a>> screenContentRepositoryProvider;
    private final j<sy.a> viewItemsFactoryProvider;

    private i(j<hr.b<ns.a>> jVar, j<sy.a> jVar2, j<oy.b> jVar3, j<com.disney.wdpro.hawkeye.domain.link.usecase.a> jVar4, j<oy.a> jVar5, j<o> jVar6, j<ey.a> jVar7, j<n> jVar8) {
        this.screenContentRepositoryProvider = jVar;
        this.viewItemsFactoryProvider = jVar2;
        this.navigationHelperProvider = jVar3;
        this.productLookupUseCaseProvider = jVar4;
        this.alternateAssignFlowNavigationEntryProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
    }

    public static i a(j<hr.b<ns.a>> jVar, j<sy.a> jVar2, j<oy.b> jVar3, j<com.disney.wdpro.hawkeye.domain.link.usecase.a> jVar4, j<oy.a> jVar5, j<o> jVar6, j<ey.a> jVar7, j<n> jVar8) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static h c(hr.b<ns.a> bVar, sy.a aVar, oy.b bVar2, com.disney.wdpro.hawkeye.domain.link.usecase.a aVar2, oy.a aVar3, o oVar, ey.a aVar4, n nVar) {
        return new h(bVar, aVar, bVar2, aVar2, aVar3, oVar, aVar4, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((hr.b) this.screenContentRepositoryProvider.get(), (sy.a) this.viewItemsFactoryProvider.get(), (oy.b) this.navigationHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.link.usecase.a) this.productLookupUseCaseProvider.get(), (oy.a) this.alternateAssignFlowNavigationEntryProvider.get(), (o) this.crashHelperProvider.get(), (ey.a) this.analyticsHelperProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
