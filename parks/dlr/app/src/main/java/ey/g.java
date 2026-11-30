package ey;

/* JADX INFO: loaded from: classes32.dex */
public final class g implements tk0.e<String> {
    private final e module;

    private g(e eVar) {
        this.module = eVar;
    }

    public static g a(e eVar) {
        return new g(eVar);
    }

    public static String c(e eVar) {
        return (String) tk0.i.e(eVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
