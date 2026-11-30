package mp;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private b(tk0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static b a(tk0.j<com.disney.wdpro.analytics.k> jVar) {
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
