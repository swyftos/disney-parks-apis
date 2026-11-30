package bp;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n implements dl0.e<l> {
    private final dl0.j<com.disney.wdpro.commons.n> appConfigProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<yo.b> glueTextProvider;

    private n(dl0.j<yo.b> jVar, dl0.j<qm.n> jVar2, dl0.j<com.disney.wdpro.commons.n> jVar3) {
        this.glueTextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.appConfigProvider = jVar3;
    }

    public static n a(dl0.j<yo.b> jVar, dl0.j<qm.n> jVar2, dl0.j<com.disney.wdpro.commons.n> jVar3) {
        return new n(jVar, jVar2, jVar3);
    }

    public static l c(yo.b bVar, qm.n nVar, com.disney.wdpro.commons.n nVar2) {
        return new l(bVar, nVar, nVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((yo.b) this.glueTextProvider.get(), (qm.n) this.crashHelperProvider.get(), (com.disney.wdpro.commons.n) this.appConfigProvider.get());
    }
}
