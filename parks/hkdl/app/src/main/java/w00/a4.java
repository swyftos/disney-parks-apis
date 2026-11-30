package w00;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class a4 implements dl0.e<so.a> {
    private final dl0.j<Context> contextProvider;
    private final k1 module;

    private a4(k1 k1Var, dl0.j<Context> jVar) {
        this.module = k1Var;
        this.contextProvider = jVar;
    }

    public static a4 a(k1 k1Var, dl0.j<Context> jVar) {
        return new a4(k1Var, jVar);
    }

    public static so.a c(k1 k1Var, Context context) {
        return (so.a) dl0.i.e(k1Var.O0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public so.a get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
