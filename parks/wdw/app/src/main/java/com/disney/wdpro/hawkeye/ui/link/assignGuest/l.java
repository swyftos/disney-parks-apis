package com.disney.wdpro.hawkeye.ui.link.assignGuest;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<i> {
    private final jm0.j<iy.a> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.a> assignProductProvider;
    private final jm0.j<hr.b<sr.a>> contentRepositoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<uy.a> deepLinkNavigatorProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.common.e> disclaimerClickHandlerProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.d> getAccountUserProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.e> getAssignableGuestsProvider;
    private final jm0.j<oy.b> navigationHelperProvider;
    private final jm0.j<n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a> viewItemFactoryProvider;

    private l(jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.e> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.a> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.d> jVar3, jm0.j<hr.b<sr.a>> jVar4, jm0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a> jVar5, jm0.j<oy.b> jVar6, jm0.j<iy.a> jVar7, jm0.j<uy.a> jVar8, jm0.j<com.disney.wdpro.hawkeye.ui.common.e> jVar9, jm0.j<n> jVar10, jm0.j<o> jVar11) {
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

    public static l a(jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.e> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.a> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.d> jVar3, jm0.j<hr.b<sr.a>> jVar4, jm0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a> jVar5, jm0.j<oy.b> jVar6, jm0.j<iy.a> jVar7, jm0.j<uy.a> jVar8, jm0.j<com.disney.wdpro.hawkeye.ui.common.e> jVar9, jm0.j<n> jVar10, jm0.j<o> jVar11) {
        return new l(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static i c(com.disney.wdpro.hawkeye.domain.guest.usecase.e eVar, com.disney.wdpro.hawkeye.domain.guest.usecase.a aVar, com.disney.wdpro.hawkeye.domain.guest.usecase.d dVar, hr.b<sr.a> bVar, com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a aVar2, oy.b bVar2, iy.a aVar3, uy.a aVar4, com.disney.wdpro.hawkeye.ui.common.e eVar2, n nVar, o oVar) {
        return new i(eVar, aVar, dVar, bVar, aVar2, bVar2, aVar3, aVar4, eVar2, nVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((com.disney.wdpro.hawkeye.domain.guest.usecase.e) this.getAssignableGuestsProvider.get(), (com.disney.wdpro.hawkeye.domain.guest.usecase.a) this.assignProductProvider.get(), (com.disney.wdpro.hawkeye.domain.guest.usecase.d) this.getAccountUserProvider.get(), (hr.b) this.contentRepositoryProvider.get(), (com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a) this.viewItemFactoryProvider.get(), (oy.b) this.navigationHelperProvider.get(), (iy.a) this.analyticsHelperProvider.get(), (uy.a) this.deepLinkNavigatorProvider.get(), (com.disney.wdpro.hawkeye.ui.common.e) this.disclaimerClickHandlerProvider.get(), (n) this.parkAppConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
