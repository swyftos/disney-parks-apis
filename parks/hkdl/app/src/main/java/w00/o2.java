package w00;

import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class o2 implements dl0.e<y20.n> {
    private final k1 module;
    private final dl0.j<Optional<y20.x>> optionalFlutterFragmentProvider;
    private final dl0.j<y20.z> tripExploreConfigProvider;

    private o2(k1 k1Var, dl0.j<y20.z> jVar, dl0.j<Optional<y20.x>> jVar2) {
        this.module = k1Var;
        this.tripExploreConfigProvider = jVar;
        this.optionalFlutterFragmentProvider = jVar2;
    }

    public static o2 a(k1 k1Var, dl0.j<y20.z> jVar, dl0.j<Optional<y20.x>> jVar2) {
        return new o2(k1Var, jVar, jVar2);
    }

    public static y20.n c(k1 k1Var, y20.z zVar, Optional<y20.x> optional) {
        return (y20.n) dl0.i.e(k1Var.c0(zVar, optional));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y20.n get() {
        return c(this.module, (y20.z) this.tripExploreConfigProvider.get(), (Optional) this.optionalFlutterFragmentProvider.get());
    }
}
