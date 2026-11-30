package nv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<String> callingClassProvider;

    private b(tk0.j<String> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static b a(tk0.j<String> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(String str, com.disney.wdpro.analytics.k kVar) {
        return new a(str, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((String) this.callingClassProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
