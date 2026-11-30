package mp;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class k implements tk0.e<j> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private k(tk0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static k a(tk0.j<com.disney.wdpro.analytics.k> jVar) {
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
