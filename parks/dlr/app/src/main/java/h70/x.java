package h70;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class x implements tk0.e<com.disney.wdpro.support.permissions.n> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final q module;
    private final tk0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;

    private x(q qVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.permissions.a0> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3) {
        this.module = qVar;
        this.contextProvider = jVar;
        this.permissionsUtilProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static x a(q qVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.permissions.a0> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3) {
        return new x(qVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.support.permissions.n c(q qVar, Context context, com.disney.wdpro.support.permissions.a0 a0Var, com.disney.wdpro.analytics.k kVar) {
        return (com.disney.wdpro.support.permissions.n) tk0.i.e(qVar.g(context, a0Var, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.permissions.n get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.permissions.a0) this.permissionsUtilProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
