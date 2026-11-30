package jy;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements jm0.e<oy.b> {
    private final k module;

    private r(k kVar) {
        this.module = kVar;
    }

    public static r a(k kVar) {
        return new r(kVar);
    }

    public static oy.b c(k kVar) {
        return (oy.b) jm0.i.e(kVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oy.b get() {
        return c(this.module);
    }
}
