package nv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<d> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<String> callingClassProvider;

    private e(tk0.j<String> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static e a(tk0.j<String> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(String str, com.disney.wdpro.analytics.k kVar) {
        return new d(str, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((String) this.callingClassProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
