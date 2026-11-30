package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g4 implements dl0.e<qt.h> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final c2 module;

    private g4(c2 c2Var, dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        this.module = c2Var;
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static g4 a(c2 c2Var, dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        return new g4(c2Var, jVar, jVar2);
    }

    public static qt.h c(c2 c2Var, Context context, bp.l lVar) {
        return (qt.h) dl0.i.e(c2Var.d0(context, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qt.h get() {
        return c(this.module, (Context) this.contextProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
