package w00;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f3 implements dl0.e<o10.k> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<o10.h> guestStageManagerProvider;
    private final k1 module;
    private final dl0.j<hp.k0> onboardingRepositoryProvider;

    private f3(k1 k1Var, dl0.j<Context> jVar, dl0.j<hp.k0> jVar2, dl0.j<o10.h> jVar3, dl0.j<bp.a> jVar4) {
        this.module = k1Var;
        this.contextProvider = jVar;
        this.onboardingRepositoryProvider = jVar2;
        this.guestStageManagerProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static f3 a(k1 k1Var, dl0.j<Context> jVar, dl0.j<hp.k0> jVar2, dl0.j<o10.h> jVar3, dl0.j<bp.a> jVar4) {
        return new f3(k1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static o10.k c(k1 k1Var, Context context, hp.k0 k0Var, o10.h hVar, bp.a aVar) {
        return (o10.k) dl0.i.e(k1Var.t0(context, k0Var, hVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o10.k get() {
        return c(this.module, (Context) this.contextProvider.get(), (hp.k0) this.onboardingRepositoryProvider.get(), (o10.h) this.guestStageManagerProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
