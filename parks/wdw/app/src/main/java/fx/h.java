package fx;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<zs.a> {
    private final e module;

    private h(e eVar) {
        this.module = eVar;
    }

    public static h a(e eVar) {
        return new h(eVar);
    }

    public static zs.a c(e eVar) {
        return (zs.a) jm0.i.e(eVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zs.a get() {
        return c(this.module);
    }
}
