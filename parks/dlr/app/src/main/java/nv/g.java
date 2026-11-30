package nv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<String> callingClassProvider;

    private g(tk0.j<String> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static g a(tk0.j<String> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new g(jVar, jVar2);
    }

    public static f c(String str, com.disney.wdpro.analytics.k kVar) {
        return new f(str, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((String) this.callingClassProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
