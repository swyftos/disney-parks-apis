package pv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p implements dl0.e<o> {
    private final dl0.j<w00.p> fdsFacilityProvider;

    private p(dl0.j<w00.p> jVar) {
        this.fdsFacilityProvider = jVar;
    }

    public static p a(dl0.j<w00.p> jVar) {
        return new p(jVar);
    }

    public static o c(w00.p pVar) {
        return new o(pVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((w00.p) this.fdsFacilityProvider.get());
    }
}
