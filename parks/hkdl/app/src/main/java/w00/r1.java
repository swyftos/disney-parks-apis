package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class r1 implements dl0.e<o10.b> {
    private final dl0.j<p10.a> bluetoothSourceProvider;
    private final k1 module;

    private r1(k1 k1Var, dl0.j<p10.a> jVar) {
        this.module = k1Var;
        this.bluetoothSourceProvider = jVar;
    }

    public static r1 a(k1 k1Var, dl0.j<p10.a> jVar) {
        return new r1(k1Var, jVar);
    }

    public static o10.b c(k1 k1Var, p10.a aVar) {
        return (o10.b) dl0.i.e(k1Var.F(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o10.b get() {
        return c(this.module, (p10.a) this.bluetoothSourceProvider.get());
    }
}
