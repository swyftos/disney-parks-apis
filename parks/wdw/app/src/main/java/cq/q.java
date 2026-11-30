package cq;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements jm0.e<p> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private q(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static q a(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        return new q(jVar);
    }

    public static p c(com.disney.wdpro.analytics.k kVar) {
        return new p(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
