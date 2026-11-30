package mv;

/* JADX INFO: loaded from: classes37.dex */
public final class p implements jm0.e<String> {
    private final n module;

    private p(n nVar) {
        this.module = nVar;
    }

    public static p a(n nVar) {
        return new p(nVar);
    }

    public static String c(n nVar) {
        return (String) jm0.i.e(nVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
