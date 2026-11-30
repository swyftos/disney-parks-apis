package dy;

/* JADX INFO: loaded from: classes32.dex */
public final class n implements tk0.e<ay.b> {
    private final g module;

    private n(g gVar) {
        this.module = gVar;
    }

    public static n a(g gVar) {
        return new n(gVar);
    }

    public static ay.b c(g gVar) {
        return (ay.b) tk0.i.e(gVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ay.b get() {
        return c(this.module);
    }
}
