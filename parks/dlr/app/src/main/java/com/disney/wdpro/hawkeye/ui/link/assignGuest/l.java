package com.disney.wdpro.hawkeye.ui.link.assignGuest;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<i> {
    private final tk0.j<ux.a> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.a> assignProductProvider;
    private final tk0.j<tq.b<er.a>> contentRepositoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<hy.a> deepLinkNavigatorProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.common.e> disclaimerClickHandlerProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.d> getAccountUserProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.e> getAssignableGuestsProvider;
    private final tk0.j<ay.b> navigationHelperProvider;
    private final tk0.j<n> parkAppConfigurationProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a> viewItemFactoryProvider;

    private l(tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.e> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.a> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.d> jVar3, tk0.j<tq.b<er.a>> jVar4, tk0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a> jVar5, tk0.j<ay.b> jVar6, tk0.j<ux.a> jVar7, tk0.j<hy.a> jVar8, tk0.j<com.disney.wdpro.hawkeye.ui.common.e> jVar9, tk0.j<n> jVar10, tk0.j<o> jVar11) {
        this.getAssignableGuestsProvider = jVar;
        this.assignProductProvider = jVar2;
        this.getAccountUserProvider = jVar3;
        this.contentRepositoryProvider = jVar4;
        this.viewItemFactoryProvider = jVar5;
        this.navigationHelperProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.deepLinkNavigatorProvider = jVar8;
        this.disclaimerClickHandlerProvider = jVar9;
        this.parkAppConfigurationProvider = jVar10;
        this.crashHelperProvider = jVar11;
    }

    public static l a(tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.e> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.a> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.d> jVar3, tk0.j<tq.b<er.a>> jVar4, tk0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a> jVar5, tk0.j<ay.b> jVar6, tk0.j<ux.a> jVar7, tk0.j<hy.a> jVar8, tk0.j<com.disney.wdpro.hawkeye.ui.common.e> jVar9, tk0.j<n> jVar10, tk0.j<o> jVar11) {
        return new l(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static i c(com.disney.wdpro.hawkeye.domain.guest.usecase.e eVar, com.disney.wdpro.hawkeye.domain.guest.usecase.a aVar, com.disney.wdpro.hawkeye.domain.guest.usecase.d dVar, tq.b<er.a> bVar, com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a aVar2, ay.b bVar2, ux.a aVar3, hy.a aVar4, com.disney.wdpro.hawkeye.ui.common.e eVar2, n nVar, o oVar) {
        return new i(eVar, aVar, dVar, bVar, aVar2, bVar2, aVar3, aVar4, eVar2, nVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((com.disney.wdpro.hawkeye.domain.guest.usecase.e) this.getAssignableGuestsProvider.get(), (com.disney.wdpro.hawkeye.domain.guest.usecase.a) this.assignProductProvider.get(), (com.disney.wdpro.hawkeye.domain.guest.usecase.d) this.getAccountUserProvider.get(), (tq.b) this.contentRepositoryProvider.get(), (com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a) this.viewItemFactoryProvider.get(), (ay.b) this.navigationHelperProvider.get(), (ux.a) this.analyticsHelperProvider.get(), (hy.a) this.deepLinkNavigatorProvider.get(), (com.disney.wdpro.hawkeye.ui.common.e) this.disclaimerClickHandlerProvider.get(), (n) this.parkAppConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
