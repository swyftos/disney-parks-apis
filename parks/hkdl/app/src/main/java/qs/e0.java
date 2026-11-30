package qs;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e0 implements dl0.e<d0> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private e0(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static e0 a(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        return new e0(jVar, jVar2);
    }

    public static d0 c(Context context) {
        return new d0(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d0 get() {
        d0 d0VarC = c((Context) this.contextProvider.get());
        f0.a(d0VarC, (bp.l) this.glueTextUtilProvider.get());
        return d0VarC;
    }
}
