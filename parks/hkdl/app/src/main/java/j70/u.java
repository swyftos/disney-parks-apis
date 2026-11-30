package j70;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class u implements dl0.e<wo.b> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final q module;
    private final dl0.j<wo.a0> permissionsUtilProvider;

    private u(q qVar, dl0.j<Context> jVar, dl0.j<wo.a0> jVar2, dl0.j<qm.j> jVar3) {
        this.module = qVar;
        this.contextProvider = jVar;
        this.permissionsUtilProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static u a(q qVar, dl0.j<Context> jVar, dl0.j<wo.a0> jVar2, dl0.j<qm.j> jVar3) {
        return new u(qVar, jVar, jVar2, jVar3);
    }

    public static wo.b c(q qVar, Context context, wo.a0 a0Var, qm.j jVar) {
        return (wo.b) dl0.i.e(qVar.d(context, a0Var, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wo.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (wo.a0) this.permissionsUtilProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
