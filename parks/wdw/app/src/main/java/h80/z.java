package h80;

/* JADX INFO: loaded from: classes12.dex */
public final class z implements jm0.e<com.disney.wdpro.support.permissions.o> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final q module;

    private z(q qVar, jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.module = qVar;
        this.analyticsHelperProvider = jVar;
    }

    public static z a(q qVar, jm0.j<com.disney.wdpro.analytics.k> jVar) {
        return new z(qVar, jVar);
    }

    public static com.disney.wdpro.support.permissions.o c(q qVar, com.disney.wdpro.analytics.k kVar) {
        return (com.disney.wdpro.support.permissions.o) jm0.i.e(qVar.i(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.permissions.o get() {
        return c(this.module, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
