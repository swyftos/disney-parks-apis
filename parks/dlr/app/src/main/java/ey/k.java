package ey;

/* JADX INFO: loaded from: classes32.dex */
public final class k implements tk0.e<fy.a> {
    private final tk0.j<fy.b> diffUtilItemFactoryProvider;
    private final e module;

    private k(e eVar, tk0.j<fy.b> jVar) {
        this.module = eVar;
        this.diffUtilItemFactoryProvider = jVar;
    }

    public static k a(e eVar, tk0.j<fy.b> jVar) {
        return new k(eVar, jVar);
    }

    public static fy.a c(e eVar, fy.b bVar) {
        return (fy.a) tk0.i.e(eVar.f(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public fy.a get() {
        return c(this.module, (fy.b) this.diffUtilItemFactoryProvider.get());
    }
}
