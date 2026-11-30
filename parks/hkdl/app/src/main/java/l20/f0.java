package l20;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f0 implements dl0.e<e0> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<g0> searchEntitlementApiProvider;

    private f0(dl0.j<Context> jVar, dl0.j<bp.l> jVar2, dl0.j<g0> jVar3) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
        this.searchEntitlementApiProvider = jVar3;
    }

    public static f0 a(dl0.j<Context> jVar, dl0.j<bp.l> jVar2, dl0.j<g0> jVar3) {
        return new f0(jVar, jVar2, jVar3);
    }

    public static e0 c(Context context, bp.l lVar, g0 g0Var) {
        return new e0(context, lVar, g0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c((Context) this.contextProvider.get(), (bp.l) this.glueTextUtilProvider.get(), (g0) this.searchEntitlementApiProvider.get());
    }
}
