package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i implements dl0.e<h> {
    private final dl0.j<dt.b> ctaProvider;
    private final dl0.j<dt.b> ctaProviderSecondRowProvider;
    private final dl0.j<c2> mobileOrderFinderConfigProvider;
    private final dl0.j<ct.a<?>> providerProvider;

    private i(dl0.j<ct.a<?>> jVar, dl0.j<c2> jVar2, dl0.j<dt.b> jVar3, dl0.j<dt.b> jVar4) {
        this.providerProvider = jVar;
        this.mobileOrderFinderConfigProvider = jVar2;
        this.ctaProvider = jVar3;
        this.ctaProviderSecondRowProvider = jVar4;
    }

    public static i a(dl0.j<ct.a<?>> jVar, dl0.j<c2> jVar2, dl0.j<dt.b> jVar3, dl0.j<dt.b> jVar4) {
        return new i(jVar, jVar2, jVar3, jVar4);
    }

    public static h c(ct.a<?> aVar, c2 c2Var, dt.b bVar, dt.b bVar2) {
        return new h(aVar, c2Var, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((ct.a) this.providerProvider.get(), (c2) this.mobileOrderFinderConfigProvider.get(), (dt.b) this.ctaProvider.get(), (dt.b) this.ctaProviderSecondRowProvider.get());
    }
}
