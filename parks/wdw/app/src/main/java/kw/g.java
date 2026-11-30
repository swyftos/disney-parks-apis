package kw;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<String> {
    private final d module;

    private g(d dVar) {
        this.module = dVar;
    }

    public static g a(d dVar) {
        return new g(dVar);
    }

    public static String c(d dVar) {
        return (String) jm0.i.e(dVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
