package sx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements tk0.e<String> {
    private final j module;

    private k(j jVar) {
        this.module = jVar;
    }

    public static k a(j jVar) {
        return new k(jVar);
    }

    public static String c(j jVar) {
        return (String) tk0.i.e(jVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
