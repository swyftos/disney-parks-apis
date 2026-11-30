package cq;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements jm0.e<t> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> analyticsUtilsProvider;

    private u(jm0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.analyticsUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static u a(jm0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new u(jVar, jVar2);
    }

    public static t c(com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, com.disney.wdpro.analytics.k kVar) {
        return new t(bVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b) this.analyticsUtilsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
