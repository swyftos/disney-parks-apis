package w00;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class n2 implements dl0.e<js.p> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final dl0.j<ep.w> finderDBProvider;
    private final k1 module;

    private n2(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<js.m> jVar2, dl0.j<bp.a> jVar3, dl0.j<Context> jVar4) {
        this.module = k1Var;
        this.finderDBProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static n2 a(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<js.m> jVar2, dl0.j<bp.a> jVar3, dl0.j<Context> jVar4) {
        return new n2(k1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static js.p c(k1 k1Var, ep.w wVar, js.m mVar, bp.a aVar, Context context) {
        return (js.p) dl0.i.e(k1Var.b0(wVar, mVar, aVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.p get() {
        return c(this.module, (ep.w) this.finderDBProvider.get(), (js.m) this.facilityRepositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (Context) this.contextProvider.get());
    }
}
