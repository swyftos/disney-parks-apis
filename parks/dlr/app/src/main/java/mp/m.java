package mp;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class m implements tk0.e<l> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private m(tk0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static m a(tk0.j<com.disney.wdpro.analytics.k> jVar) {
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
