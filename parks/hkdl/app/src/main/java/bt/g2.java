package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g2 implements dl0.e<f2> {
    private final dl0.j<dt.b> ctaProvider;
    private final dl0.j<dt.b> ctaProviderSecondRowProvider;
    private final dl0.j<ct.a<?>> providerProvider;

    private g2(dl0.j<ct.a<?>> jVar, dl0.j<dt.b> jVar2, dl0.j<dt.b> jVar3) {
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static g2 a(dl0.j<ct.a<?>> jVar, dl0.j<dt.b> jVar2, dl0.j<dt.b> jVar3) {
        return new g2(jVar, jVar2, jVar3);
    }

    public static f2 c(ct.a<?> aVar, dt.b bVar, dt.b bVar2) {
        return new f2(aVar, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f2 get() {
        return c((ct.a) this.providerProvider.get(), (dt.b) this.ctaProvider.get(), (dt.b) this.ctaProviderSecondRowProvider.get());
    }
}
