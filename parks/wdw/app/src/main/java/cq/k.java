package cq;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements jm0.e<j> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private k(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static k a(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        return new k(jVar);
    }

    public static j c(com.disney.wdpro.analytics.k kVar) {
        return new j(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
