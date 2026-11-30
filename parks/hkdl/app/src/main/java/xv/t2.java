package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t2 implements dl0.e<ap.f> {
    private final dl0.j<ap.a> aesDecryptionHandlerProvider;
    private final c2 module;

    private t2(c2 c2Var, dl0.j<ap.a> jVar) {
        this.module = c2Var;
        this.aesDecryptionHandlerProvider = jVar;
    }

    public static t2 a(c2 c2Var, dl0.j<ap.a> jVar) {
        return new t2(c2Var, jVar);
    }

    public static ap.f c(c2 c2Var, ap.a aVar) {
        return (ap.f) dl0.i.e(c2Var.q(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ap.f get() {
        return c(this.module, (ap.a) this.aesDecryptionHandlerProvider.get());
    }
}
