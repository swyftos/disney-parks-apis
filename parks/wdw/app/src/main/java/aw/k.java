package aw;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements jm0.e<j> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<String> callingClassProvider;

    private k(jm0.j<String> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static k a(jm0.j<String> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new k(jVar, jVar2);
    }

    public static j c(String str, com.disney.wdpro.analytics.k kVar) {
        return new j(str, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((String) this.callingClassProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
