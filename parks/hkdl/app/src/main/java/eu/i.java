package eu;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i implements dl0.e<h> {
    private final dl0.j<qm.j> helperProvider;

    private i(dl0.j<qm.j> jVar) {
        this.helperProvider = jVar;
    }

    public static i a(dl0.j<qm.j> jVar) {
        return new i(jVar);
    }

    public static h c(qm.j jVar) {
        return new h(jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((qm.j) this.helperProvider.get());
    }
}
