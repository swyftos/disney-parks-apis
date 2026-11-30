package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class e3 implements dl0.e<o10.b> {
    private final k1 module;
    private final dl0.j<p10.g> notificationsSourceProvider;

    private e3(k1 k1Var, dl0.j<p10.g> jVar) {
        this.module = k1Var;
        this.notificationsSourceProvider = jVar;
    }

    public static e3 a(k1 k1Var, dl0.j<p10.g> jVar) {
        return new e3(k1Var, jVar);
    }

    public static o10.b c(k1 k1Var, p10.g gVar) {
        return (o10.b) dl0.i.e(k1Var.s0(gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o10.b get() {
        return c(this.module, (p10.g) this.notificationsSourceProvider.get());
    }
}
