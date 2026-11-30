package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q implements dl0.e<n10.d> {
    private final c module;

    private q(c cVar) {
        this.module = cVar;
    }

    public static q a(c cVar) {
        return new q(cVar);
    }

    public static n10.d c(c cVar) {
        return (n10.d) dl0.i.e(cVar.n());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n10.d get() {
        return c(this.module);
    }
}
