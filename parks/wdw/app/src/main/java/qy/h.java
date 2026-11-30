package qy;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<String> {
    private final g module;

    private h(g gVar) {
        this.module = gVar;
    }

    public static h a(g gVar) {
        return new h(gVar);
    }

    public static String c(g gVar) {
        return (String) jm0.i.e(gVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
