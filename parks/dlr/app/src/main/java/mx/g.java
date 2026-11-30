package mx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<String> {
    private final f module;

    private g(f fVar) {
        this.module = fVar;
    }

    public static g a(f fVar) {
        return new g(fVar);
    }

    public static String c(f fVar) {
        return (String) tk0.i.e(fVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
