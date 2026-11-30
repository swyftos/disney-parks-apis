package hp;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<d> {
    private final dl0.j<ln0.w> publicDatabaseProvider;

    private e(dl0.j<ln0.w> jVar) {
        this.publicDatabaseProvider = jVar;
    }

    public static e a(dl0.j<ln0.w> jVar) {
        return new e(jVar);
    }

    public static d c(ln0.w wVar) {
        return new d(wVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((ln0.w) this.publicDatabaseProvider.get());
    }
}
