package com.disney.wdpro.hawkeye.ui.link.assignAdmission;

import com.disney.wdpro.analytics.o;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<e> {
    private final j<rx.a> analyticsHelperProvider;
    private final j<com.disney.wdpro.hawkeye.domain.guest_products.usecase.c> associateProductProvider;
    private final j<tq.b<dr.a>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<hy.a> deepLinkNavigatorProvider;
    private final j<com.disney.wdpro.hawkeye.domain.guest.usecase.e> getAllAssignableAdmissionsProvider;
    private final j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> hawkeyeGetDeviceProvider;
    private final j<com.disney.wdpro.hawkeye.headless.api.c> hawkeyeHeadlessProvider;
    private final j<ay.b> navigationHelperProvider;
    private final j<com.disney.wdpro.hawkeye.domain.guest_products.usecase.a> unassociateProductProvider;
    private final j<com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g> viewItemFactoryProvider;

    private i(j<com.disney.wdpro.hawkeye.domain.guest.usecase.e> jVar, j<com.disney.wdpro.hawkeye.domain.guest_products.usecase.c> jVar2, j<com.disney.wdpro.hawkeye.domain.guest_products.usecase.a> jVar3, j<tq.b<dr.a>> jVar4, j<com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g> jVar5, j<ay.b> jVar6, j<rx.a> jVar7, j<hy.a> jVar8, j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar9, j<com.disney.wdpro.hawkeye.headless.api.c> jVar10, j<o> jVar11) {
        this.getAllAssignableAdmissionsProvider = jVar;
        this.associateProductProvider = jVar2;
        this.unassociateProductProvider = jVar3;
        this.contentRepositoryProvider = jVar4;
        this.viewItemFactoryProvider = jVar5;
        this.navigationHelperProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.deepLinkNavigatorProvider = jVar8;
        this.hawkeyeGetDeviceProvider = jVar9;
        this.hawkeyeHeadlessProvider = jVar10;
        this.crashHelperProvider = jVar11;
    }

    public static i a(j<com.disney.wdpro.hawkeye.domain.guest.usecase.e> jVar, j<com.disney.wdpro.hawkeye.domain.guest_products.usecase.c> jVar2, j<com.disney.wdpro.hawkeye.domain.guest_products.usecase.a> jVar3, j<tq.b<dr.a>> jVar4, j<com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g> jVar5, j<ay.b> jVar6, j<rx.a> jVar7, j<hy.a> jVar8, j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar9, j<com.disney.wdpro.hawkeye.headless.api.c> jVar10, j<o> jVar11) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static e c(com.disney.wdpro.hawkeye.domain.guest.usecase.e eVar, com.disney.wdpro.hawkeye.domain.guest_products.usecase.c cVar, com.disney.wdpro.hawkeye.domain.guest_products.usecase.a aVar, tq.b<dr.a> bVar, com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g gVar, ay.b bVar2, rx.a aVar2, hy.a aVar3, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar4, com.disney.wdpro.hawkeye.headless.api.c cVar2, o oVar) {
        return new e(eVar, cVar, aVar, bVar, gVar, bVar2, aVar2, aVar3, aVar4, cVar2, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((com.disney.wdpro.hawkeye.domain.guest.usecase.e) this.getAllAssignableAdmissionsProvider.get(), (com.disney.wdpro.hawkeye.domain.guest_products.usecase.c) this.associateProductProvider.get(), (com.disney.wdpro.hawkeye.domain.guest_products.usecase.a) this.unassociateProductProvider.get(), (tq.b) this.contentRepositoryProvider.get(), (com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g) this.viewItemFactoryProvider.get(), (ay.b) this.navigationHelperProvider.get(), (rx.a) this.analyticsHelperProvider.get(), (hy.a) this.deepLinkNavigatorProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.hawkeyeGetDeviceProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.hawkeyeHeadlessProvider.get(), (o) this.crashHelperProvider.get());
    }
}
