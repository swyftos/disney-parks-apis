package zu;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class p implements tk0.e<String> {
    private final n module;

    private p(n nVar) {
        this.module = nVar;
    }

    public static p a(n nVar) {
        return new p(nVar);
    }

    public static String c(n nVar) {
        return (String) tk0.i.e(nVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
