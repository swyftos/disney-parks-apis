package h70;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class z implements tk0.e<com.disney.wdpro.support.permissions.o> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final q module;

    private z(q qVar, tk0.j<com.disney.wdpro.analytics.k> jVar) {
        this.module = qVar;
        this.analyticsHelperProvider = jVar;
    }

    public static z a(q qVar, tk0.j<com.disney.wdpro.analytics.k> jVar) {
        return new z(qVar, jVar);
    }

    public static com.disney.wdpro.support.permissions.o c(q qVar, com.disney.wdpro.analytics.k kVar) {
        return (com.disney.wdpro.support.permissions.o) tk0.i.e(qVar.i(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.permissions.o get() {
        return c(this.module, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
