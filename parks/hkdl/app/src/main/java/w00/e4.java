package w00;

import com.disney.wdpro.commons.config.api.RemoteConfigProvider;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class e4 implements dl0.e<RemoteConfigProvider> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<ep.w> finderDbProvider;
    private final k1 module;
    private final dl0.j<y20.u> secretConfigProvider;

    private e4(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<y20.u> jVar2, dl0.j<bp.a> jVar3, dl0.j<js.j> jVar4) {
        this.module = k1Var;
        this.finderDbProvider = jVar;
        this.secretConfigProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.experienceRepositoryProvider = jVar4;
    }

    public static e4 a(k1 k1Var, dl0.j<ep.w> jVar, dl0.j<y20.u> jVar2, dl0.j<bp.a> jVar3, dl0.j<js.j> jVar4) {
        return new e4(k1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static RemoteConfigProvider c(k1 k1Var, ep.w wVar, y20.u uVar, bp.a aVar, js.j jVar) {
        return (RemoteConfigProvider) dl0.i.e(k1Var.S0(wVar, uVar, aVar, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigProvider get() {
        return c(this.module, (ep.w) this.finderDbProvider.get(), (y20.u) this.secretConfigProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (js.j) this.experienceRepositoryProvider.get());
    }
}
