package w00;

import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class v2 implements dl0.e<y20.o> {
    private final k1 module;
    private final dl0.j<Optional<y20.y>> optionalFlutterFragmentProvider;
    private final dl0.j<y20.z> tripExploreConfigProvider;

    private v2(k1 k1Var, dl0.j<y20.z> jVar, dl0.j<Optional<y20.y>> jVar2) {
        this.module = k1Var;
        this.tripExploreConfigProvider = jVar;
        this.optionalFlutterFragmentProvider = jVar2;
    }

    public static v2 a(k1 k1Var, dl0.j<y20.z> jVar, dl0.j<Optional<y20.y>> jVar2) {
        return new v2(k1Var, jVar, jVar2);
    }

    public static y20.o c(k1 k1Var, y20.z zVar, Optional<y20.y> optional) {
        return (y20.o) dl0.i.e(k1Var.j0(zVar, optional));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y20.o get() {
        return c(this.module, (y20.z) this.tripExploreConfigProvider.get(), (Optional) this.optionalFlutterFragmentProvider.get());
    }
}
