package fx;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<zs.a> {
    private final e module;

    private i(e eVar) {
        this.module = eVar;
    }

    public static i a(e eVar) {
        return new i(eVar);
    }

    public static zs.a c(e eVar) {
        return (zs.a) jm0.i.e(eVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zs.a get() {
        return c(this.module);
    }
}
