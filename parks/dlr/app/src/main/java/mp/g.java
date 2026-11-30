package mp;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<lp.a> inventoryCheckAnalyticsProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> utilsProvider;

    private g(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<lp.a> jVar2, tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.inventoryCheckAnalyticsProvider = jVar2;
        this.utilsProvider = jVar3;
    }

    public static g a(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<lp.a> jVar2, tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar3) {
        return new g(jVar, jVar2, jVar3);
    }

    public static f c(com.disney.wdpro.analytics.k kVar, lp.a aVar, com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar) {
        return new f(kVar, aVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (lp.a) this.inventoryCheckAnalyticsProvider.get(), (com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b) this.utilsProvider.get());
    }
}
