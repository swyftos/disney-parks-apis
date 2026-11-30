package cq;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<bq.a> inventoryCheckAnalyticsProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> utilsProvider;

    private d(jm0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<bq.a> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4) {
        this.utilsProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.inventoryCheckAnalyticsProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static d a(jm0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<bq.a> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4) {
        return new d(jVar, jVar2, jVar3, jVar4);
    }

    public static c c(com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, com.disney.wdpro.analytics.o oVar, bq.a aVar, com.disney.wdpro.analytics.k kVar) {
        return new c(bVar, oVar, aVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b) this.utilsProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (bq.a) this.inventoryCheckAnalyticsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
