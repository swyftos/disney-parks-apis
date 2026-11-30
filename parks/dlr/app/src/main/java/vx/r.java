package vx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class r implements tk0.e<ay.b> {
    private final k module;

    private r(k kVar) {
        this.module = kVar;
    }

    public static r a(k kVar) {
        return new r(kVar);
    }

    public static ay.b c(k kVar) {
        return (ay.b) tk0.i.e(kVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ay.b get() {
        return c(this.module);
    }
}
