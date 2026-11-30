package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m2 implements dl0.e<l2> {
    private final dl0.j<dt.b> ctaProvider;
    private final dl0.j<dt.b> ctaProviderSecondRowProvider;
    private final dl0.j<ct.a<?>> providerProvider;

    private m2(dl0.j<ct.a<?>> jVar, dl0.j<dt.b> jVar2, dl0.j<dt.b> jVar3) {
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static m2 a(dl0.j<ct.a<?>> jVar, dl0.j<dt.b> jVar2, dl0.j<dt.b> jVar3) {
        return new m2(jVar, jVar2, jVar3);
    }

    public static l2 c(ct.a<?> aVar, dt.b bVar, dt.b bVar2) {
        return new l2(aVar, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l2 get() {
        return c((ct.a) this.providerProvider.get(), (dt.b) this.ctaProvider.get(), (dt.b) this.ctaProviderSecondRowProvider.get());
    }
}
