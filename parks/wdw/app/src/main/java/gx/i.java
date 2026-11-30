package gx;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<ks.a> {
    private final h module;

    private i(h hVar) {
        this.module = hVar;
    }

    public static i a(h hVar) {
        return new i(hVar);
    }

    public static ks.a c(h hVar) {
        return (ks.a) jm0.i.e(hVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ks.a get() {
        return c(this.module);
    }
}
