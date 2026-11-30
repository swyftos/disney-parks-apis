package sx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<hy.a> {
    private final j module;

    private n(j jVar) {
        this.module = jVar;
    }

    public static n a(j jVar) {
        return new n(jVar);
    }

    public static hy.a c(j jVar) {
        return (hy.a) tk0.i.e(jVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hy.a get() {
        return c(this.module);
    }
}
