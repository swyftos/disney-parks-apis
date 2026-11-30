package h80;

import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public final class u implements jm0.e<com.disney.wdpro.support.permissions.b> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final q module;
    private final jm0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;

    private u(q qVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.permissions.a0> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3) {
        this.module = qVar;
        this.contextProvider = jVar;
        this.permissionsUtilProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static u a(q qVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.permissions.a0> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3) {
        return new u(qVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.support.permissions.b c(q qVar, Context context, com.disney.wdpro.support.permissions.a0 a0Var, com.disney.wdpro.analytics.k kVar) {
        return (com.disney.wdpro.support.permissions.b) jm0.i.e(qVar.d(context, a0Var, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.permissions.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.permissions.a0) this.permissionsUtilProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
