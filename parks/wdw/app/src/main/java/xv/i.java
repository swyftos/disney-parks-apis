package xv;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<String> {
    private final g module;

    private i(g gVar) {
        this.module = gVar;
    }

    public static i a(g gVar) {
        return new i(gVar);
    }

    public static String c(g gVar) {
        return (String) jm0.i.e(gVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
