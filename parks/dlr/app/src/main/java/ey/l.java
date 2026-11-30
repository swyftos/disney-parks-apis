package ey;

/* JADX INFO: loaded from: classes32.dex */
public final class l implements tk0.e<ay.b> {
    private final e module;

    private l(e eVar) {
        this.module = eVar;
    }

    public static l a(e eVar) {
        return new l(eVar);
    }

    public static ay.b c(e eVar) {
        return (ay.b) tk0.i.e(eVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ay.b get() {
        return c(this.module);
    }
}
