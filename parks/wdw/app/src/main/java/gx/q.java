package gx;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements jm0.e<hx.d> {
    private final jm0.j<ks.a> contentTypeProvider;
    private final h module;

    private q(h hVar, jm0.j<ks.a> jVar) {
        this.module = hVar;
        this.contentTypeProvider = jVar;
    }

    public static q a(h hVar, jm0.j<ks.a> jVar) {
        return new q(hVar, jVar);
    }

    public static hx.d c(h hVar, ks.a aVar) {
        return (hx.d) jm0.i.e(hVar.i(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hx.d get() {
        return c(this.module, (ks.a) this.contentTypeProvider.get());
    }
}
