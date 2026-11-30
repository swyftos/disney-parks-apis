package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e3 implements dl0.e<hp.e0> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<ln0.m> dbManagerProvider;
    private final c2 module;

    private e3(c2 c2Var, dl0.j<Context> jVar, dl0.j<ln0.m> jVar2) {
        this.module = c2Var;
        this.contextProvider = jVar;
        this.dbManagerProvider = jVar2;
    }

    public static e3 a(c2 c2Var, dl0.j<Context> jVar, dl0.j<ln0.m> jVar2) {
        return new e3(c2Var, jVar, jVar2);
    }

    public static hp.e0 c(c2 c2Var, Context context, ln0.m mVar) {
        return (hp.e0) dl0.i.e(c2Var.B(context, mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hp.e0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (ln0.m) this.dbManagerProvider.get());
    }
}
