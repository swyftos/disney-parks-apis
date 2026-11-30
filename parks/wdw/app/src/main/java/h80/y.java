package h80;

/* JADX INFO: loaded from: classes12.dex */
public final class y implements jm0.e<com.disney.wdpro.support.permissions.m> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final q module;
    private final jm0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;

    public static com.disney.wdpro.support.permissions.m b(q qVar, com.disney.wdpro.support.permissions.a0 a0Var, com.disney.wdpro.analytics.k kVar) {
        return (com.disney.wdpro.support.permissions.m) jm0.i.e(qVar.h(a0Var, kVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.permissions.m get() {
        return b(this.module, (com.disney.wdpro.support.permissions.a0) this.permissionsUtilProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
