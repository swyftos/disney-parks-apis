package at;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s implements dl0.e<r> {
    private final dl0.j<dt.b> ctaProvider;

    private s(dl0.j<dt.b> jVar) {
        this.ctaProvider = jVar;
    }

    public static s a(dl0.j<dt.b> jVar) {
        return new s(jVar);
    }

    public static r c(dt.b bVar) {
        return new r(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((dt.b) this.ctaProvider.get());
    }
}
