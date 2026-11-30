package kv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<String> {
    private final g module;

    private i(g gVar) {
        this.module = gVar;
    }

    public static i a(g gVar) {
        return new i(gVar);
    }

    public static String c(g gVar) {
        return (String) tk0.i.e(gVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
