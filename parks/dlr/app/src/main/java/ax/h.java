package ax;

/* JADX INFO: loaded from: classes32.dex */
public final class h implements tk0.e<String> {
    private final f module;

    private h(f fVar) {
        this.module = fVar;
    }

    public static h a(f fVar) {
        return new h(fVar);
    }

    public static String c(f fVar) {
        return (String) tk0.i.e(fVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
