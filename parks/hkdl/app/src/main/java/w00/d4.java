package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d4 implements dl0.e<ss.z> {
    private final k1 module;
    private final dl0.j<n20.i> recommenderMapDataSourceProvider;

    private d4(k1 k1Var, dl0.j<n20.i> jVar) {
        this.module = k1Var;
        this.recommenderMapDataSourceProvider = jVar;
    }

    public static d4 a(k1 k1Var, dl0.j<n20.i> jVar) {
        return new d4(k1Var, jVar);
    }

    public static ss.z c(k1 k1Var, n20.i iVar) {
        return (ss.z) dl0.i.e(k1Var.R0(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ss.z get() {
        return c(this.module, (n20.i) this.recommenderMapDataSourceProvider.get());
    }
}
