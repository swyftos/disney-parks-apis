package fx;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<zs.a> {
    private final e module;

    private f(e eVar) {
        this.module = eVar;
    }

    public static f a(e eVar) {
        return new f(eVar);
    }

    public static zs.a c(e eVar) {
        return (zs.a) jm0.i.e(eVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zs.a get() {
        return c(this.module);
    }
}
