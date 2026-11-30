package ry;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<oy.b> {
    private final e module;

    private l(e eVar) {
        this.module = eVar;
    }

    public static l a(e eVar) {
        return new l(eVar);
    }

    public static oy.b c(e eVar) {
        return (oy.b) jm0.i.e(eVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oy.b get() {
        return c(this.module);
    }
}
