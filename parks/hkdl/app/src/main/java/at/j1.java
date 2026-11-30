package at;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j1 implements dl0.e<i1> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private j1(dl0.j<bp.l> jVar, dl0.j<qm.n> jVar2, dl0.j<qm.j> jVar3, dl0.j<Context> jVar4) {
        this.glueTextUtilProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static j1 a(dl0.j<bp.l> jVar, dl0.j<qm.n> jVar2, dl0.j<qm.j> jVar3, dl0.j<Context> jVar4) {
        return new j1(jVar, jVar2, jVar3, jVar4);
    }

    public static i1 c(bp.l lVar) {
        return new i1(lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i1 get() {
        i1 i1VarC = c((bp.l) this.glueTextUtilProvider.get());
        k1.c(i1VarC, (qm.n) this.crashHelperProvider.get());
        k1.a(i1VarC, (qm.j) this.analyticsHelperProvider.get());
        k1.b(i1VarC, (Context) this.contextProvider.get());
        return i1VarC;
    }
}
