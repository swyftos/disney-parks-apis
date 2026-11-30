package ry;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements jm0.e<sy.a> {
    private final jm0.j<sy.b> diffUtilItemFactoryProvider;
    private final e module;

    private k(e eVar, jm0.j<sy.b> jVar) {
        this.module = eVar;
        this.diffUtilItemFactoryProvider = jVar;
    }

    public static k a(e eVar, jm0.j<sy.b> jVar) {
        return new k(eVar, jVar);
    }

    public static sy.a c(e eVar, sy.b bVar) {
        return (sy.a) jm0.i.e(eVar.f(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public sy.a get() {
        return c(this.module, (sy.b) this.diffUtilItemFactoryProvider.get());
    }
}
