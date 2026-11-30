package fx;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<zs.a> {
    private final e module;

    private g(e eVar) {
        this.module = eVar;
    }

    public static g a(e eVar) {
        return new g(eVar);
    }

    public static zs.a c(e eVar) {
        return (zs.a) jm0.i.e(eVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zs.a get() {
        return c(this.module);
    }
}
