package zw;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<String> {
    private final j module;

    private l(j jVar) {
        this.module = jVar;
    }

    public static l a(j jVar) {
        return new l(jVar);
    }

    public static String c(j jVar) {
        return (String) jm0.i.e(jVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
