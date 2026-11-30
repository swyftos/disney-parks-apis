package gy;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<uy.a> {
    private final j module;

    private n(j jVar) {
        this.module = jVar;
    }

    public static n a(j jVar) {
        return new n(jVar);
    }

    public static uy.a c(j jVar) {
        return (uy.a) jm0.i.e(jVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public uy.a get() {
        return c(this.module);
    }
}
