package cq;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements jm0.e<l> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private m(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static m a(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        return new m(jVar);
    }

    public static l c(com.disney.wdpro.analytics.k kVar) {
        return new l(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
