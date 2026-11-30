package n20;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<m40.d> recommenderMapDetailsProvider;

    private j(dl0.j<m40.d> jVar) {
        this.recommenderMapDetailsProvider = jVar;
    }

    public static j a(dl0.j<m40.d> jVar) {
        return new j(jVar);
    }

    public static i c(m40.d dVar) {
        return new i(dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((m40.d) this.recommenderMapDetailsProvider.get());
    }
}
