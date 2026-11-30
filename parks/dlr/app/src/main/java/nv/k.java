package nv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements tk0.e<j> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<String> callingClassProvider;

    private k(tk0.j<String> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static k a(tk0.j<String> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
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
