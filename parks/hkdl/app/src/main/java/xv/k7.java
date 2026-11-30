package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k7 implements dl0.e<yk.b> {
    private final dl0.j<jw.j> configProvider;
    private final j7 module;

    private k7(j7 j7Var, dl0.j<jw.j> jVar) {
        this.module = j7Var;
        this.configProvider = jVar;
    }

    public static k7 a(j7 j7Var, dl0.j<jw.j> jVar) {
        return new k7(j7Var, jVar);
    }

    public static yk.b c(j7 j7Var, jw.j jVar) {
        return (yk.b) dl0.i.e(j7Var.a(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yk.b get() {
        return c(this.module, (jw.j) this.configProvider.get());
    }
}
