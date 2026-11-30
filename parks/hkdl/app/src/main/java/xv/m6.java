package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m6 implements dl0.e<y20.u> {
    private final dl0.j<jw.j> hkdlSecretConfigProvider;
    private final a6 module;

    private m6(a6 a6Var, dl0.j<jw.j> jVar) {
        this.module = a6Var;
        this.hkdlSecretConfigProvider = jVar;
    }

    public static m6 a(a6 a6Var, dl0.j<jw.j> jVar) {
        return new m6(a6Var, jVar);
    }

    public static y20.u c(a6 a6Var, jw.j jVar) {
        return (y20.u) dl0.i.e(a6Var.l(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y20.u get() {
        return c(this.module, (jw.j) this.hkdlSecretConfigProvider.get());
    }
}
