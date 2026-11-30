package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e2 implements dl0.e<d2> {
    private final dl0.j<dt.b> ctaProvider;
    private final dl0.j<dt.b> ctaProviderSecondRowProvider;
    private final dl0.j<ct.a<?>> providerProvider;

    private e2(dl0.j<ct.a<?>> jVar, dl0.j<dt.b> jVar2, dl0.j<dt.b> jVar3) {
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static e2 a(dl0.j<ct.a<?>> jVar, dl0.j<dt.b> jVar2, dl0.j<dt.b> jVar3) {
        return new e2(jVar, jVar2, jVar3);
    }

    public static d2 c(ct.a<?> aVar, dt.b bVar, dt.b bVar2) {
        return new d2(aVar, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d2 get() {
        return c((ct.a) this.providerProvider.get(), (dt.b) this.ctaProvider.get(), (dt.b) this.ctaProviderSecondRowProvider.get());
    }
}
