package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<qm.a> {
    private final d module;

    private e(d dVar) {
        this.module = dVar;
    }

    public static e a(d dVar) {
        return new e(dVar);
    }

    public static qm.a c(d dVar) {
        return (qm.a) dl0.i.e(dVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qm.a get() {
        return c(this.module);
    }
}
