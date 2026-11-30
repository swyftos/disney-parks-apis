package qy;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<oy.b> {
    private final g module;

    private n(g gVar) {
        this.module = gVar;
    }

    public static n a(g gVar) {
        return new n(gVar);
    }

    public static oy.b c(g gVar) {
        return (oy.b) jm0.i.e(gVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oy.b get() {
        return c(this.module);
    }
}
