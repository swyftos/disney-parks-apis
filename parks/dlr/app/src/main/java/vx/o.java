package vx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class o implements tk0.e<hy.a> {
    private final k module;

    private o(k kVar) {
        this.module = kVar;
    }

    public static o a(k kVar) {
        return new o(kVar);
    }

    public static hy.a c(k kVar) {
        return (hy.a) tk0.i.e(kVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hy.a get() {
        return c(this.module);
    }
}
