package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l implements dl0.e<ct.a<?>> {
    private final dl0.j<ct.a.C0057a> defaultProvider;
    private final d module;

    private l(d dVar, dl0.j<ct.a.C0057a> jVar) {
        this.module = dVar;
        this.defaultProvider = jVar;
    }

    public static l a(d dVar, dl0.j<ct.a.C0057a> jVar) {
        return new l(dVar, jVar);
    }

    public static ct.a<?> c(d dVar, ct.a.C0057a c0057a) {
        return (ct.a) dl0.i.e(dVar.i(c0057a));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ct.a<?> get() {
        return c(this.module, (ct.a.C0057a) this.defaultProvider.get());
    }
}
