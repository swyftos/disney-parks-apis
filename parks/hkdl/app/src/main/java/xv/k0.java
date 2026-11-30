package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k0 implements dl0.e<wt.j> {
    private final dl0.j<o80.b> mapFeatureToggleProvider;
    private final h0 module;

    private k0(h0 h0Var, dl0.j<o80.b> jVar) {
        this.module = h0Var;
        this.mapFeatureToggleProvider = jVar;
    }

    public static k0 a(h0 h0Var, dl0.j<o80.b> jVar) {
        return new k0(h0Var, jVar);
    }

    public static wt.j c(h0 h0Var, o80.b bVar) {
        return (wt.j) dl0.i.e(h0Var.c(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wt.j get() {
        return c(this.module, (o80.b) this.mapFeatureToggleProvider.get());
    }
}
