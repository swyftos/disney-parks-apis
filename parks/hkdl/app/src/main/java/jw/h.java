package jw;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h implements dl0.e<g> {
    private final dl0.j<so.a> disneyLocaleProvider;

    private h(dl0.j<so.a> jVar) {
        this.disneyLocaleProvider = jVar;
    }

    public static h a(dl0.j<so.a> jVar) {
        return new h(jVar);
    }

    public static g c(so.a aVar) {
        return new g(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((so.a) this.disneyLocaleProvider.get());
    }
}
