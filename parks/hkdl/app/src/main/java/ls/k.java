package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k implements dl0.e<jt.d> {
    private final d module;

    private k(d dVar) {
        this.module = dVar;
    }

    public static k a(d dVar) {
        return new k(dVar);
    }

    public static jt.d c(d dVar) {
        return (jt.d) dl0.i.e(dVar.h());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jt.d get() {
        return c(this.module);
    }
}
