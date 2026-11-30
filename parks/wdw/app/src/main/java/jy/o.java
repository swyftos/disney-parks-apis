package jy;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<uy.a> {
    private final k module;

    private o(k kVar) {
        this.module = kVar;
    }

    public static o a(k kVar) {
        return new o(kVar);
    }

    public static uy.a c(k kVar) {
        return (uy.a) jm0.i.e(kVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public uy.a get() {
        return c(this.module);
    }
}
