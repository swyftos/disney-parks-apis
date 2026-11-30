package w00;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class t3 implements dl0.e<List<s70.k>> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.q> finderConfigurationRepositoryProvider;
    private final k1 module;
    private final dl0.j<z20.f> splashAnimationHelperProvider;

    private t3(k1 k1Var, dl0.j<Context> jVar, dl0.j<z20.f> jVar2, dl0.j<js.q> jVar3, dl0.j<bp.a> jVar4) {
        this.module = k1Var;
        this.contextProvider = jVar;
        this.splashAnimationHelperProvider = jVar2;
        this.finderConfigurationRepositoryProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static t3 a(k1 k1Var, dl0.j<Context> jVar, dl0.j<z20.f> jVar2, dl0.j<js.q> jVar3, dl0.j<bp.a> jVar4) {
        return new t3(k1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static List<s70.k> c(k1 k1Var, Context context, z20.f fVar, js.q qVar, bp.a aVar) {
        return (List) dl0.i.e(k1Var.H0(context, fVar, qVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<s70.k> get() {
        return c(this.module, (Context) this.contextProvider.get(), (z20.f) this.splashAnimationHelperProvider.get(), (js.q) this.finderConfigurationRepositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
