package cq;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements jm0.e<a> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private b(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static b a(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        return new b(jVar);
    }

    public static a c(com.disney.wdpro.analytics.k kVar) {
        return new a(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
