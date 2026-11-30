package cq;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements jm0.e<f> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<bq.a> inventoryCheckAnalyticsProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> utilsProvider;

    private g(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<bq.a> jVar2, jm0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.inventoryCheckAnalyticsProvider = jVar2;
        this.utilsProvider = jVar3;
    }

    public static g a(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<bq.a> jVar2, jm0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar3) {
        return new g(jVar, jVar2, jVar3);
    }

    public static f c(com.disney.wdpro.analytics.k kVar, bq.a aVar, com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar) {
        return new f(kVar, aVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (bq.a) this.inventoryCheckAnalyticsProvider.get(), (com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b) this.utilsProvider.get());
    }
}
