package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g1 implements dl0.e<nx.b> {
    private final dl0.j<Context> contextProvider;
    private final x0 module;

    private g1(x0 x0Var, dl0.j<Context> jVar) {
        this.module = x0Var;
        this.contextProvider = jVar;
    }

    public static g1 a(x0 x0Var, dl0.j<Context> jVar) {
        return new g1(x0Var, jVar);
    }

    public static nx.b c(x0 x0Var, Context context) {
        return (nx.b) dl0.i.e(x0Var.i(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public nx.b get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
