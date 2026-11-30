package w00;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class i3 implements dl0.e<rm.d> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final k1 module;

    private i3(k1 k1Var, dl0.j<Context> jVar, dl0.j<qm.n> jVar2) {
        this.module = k1Var;
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static i3 a(k1 k1Var, dl0.j<Context> jVar, dl0.j<qm.n> jVar2) {
        return new i3(k1Var, jVar, jVar2);
    }

    public static rm.d c(k1 k1Var, Context context, qm.n nVar) {
        return (rm.d) dl0.i.e(k1Var.w0(context, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public rm.d get() {
        return c(this.module, (Context) this.contextProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
