package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class h2 implements dl0.e<o10.b> {
    private final dl0.j<p10.c> digitalPassSourceProvider;
    private final k1 module;

    private h2(k1 k1Var, dl0.j<p10.c> jVar) {
        this.module = k1Var;
        this.digitalPassSourceProvider = jVar;
    }

    public static h2 a(k1 k1Var, dl0.j<p10.c> jVar) {
        return new h2(k1Var, jVar);
    }

    public static o10.b c(k1 k1Var, p10.c cVar) {
        return (o10.b) dl0.i.e(k1Var.V(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o10.b get() {
        return c(this.module, (p10.c) this.digitalPassSourceProvider.get());
    }
}
