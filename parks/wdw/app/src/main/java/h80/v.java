package h80;

/* JADX INFO: loaded from: classes12.dex */
public final class v implements jm0.e<com.disney.wdpro.support.permissions.m> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final q module;
    private final jm0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;

    private v(q qVar, jm0.j<com.disney.wdpro.support.permissions.a0> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.module = qVar;
        this.permissionsUtilProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static v a(q qVar, jm0.j<com.disney.wdpro.support.permissions.a0> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new v(qVar, jVar, jVar2);
    }

    public static com.disney.wdpro.support.permissions.m c(q qVar, com.disney.wdpro.support.permissions.a0 a0Var, com.disney.wdpro.analytics.k kVar) {
        return (com.disney.wdpro.support.permissions.m) jm0.i.e(qVar.e(a0Var, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.permissions.m get() {
        return c(this.module, (com.disney.wdpro.support.permissions.a0) this.permissionsUtilProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
