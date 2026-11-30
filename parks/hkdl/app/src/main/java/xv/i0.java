package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i0 implements dl0.e<y10.a> {
    private final dl0.j<a30.d> genericMapPrivacyPermissionHandlerProvider;
    private final dl0.j<o80.b> mapFeatureToggleProvider;
    private final h0 module;

    private i0(h0 h0Var, dl0.j<o80.b> jVar, dl0.j<a30.d> jVar2) {
        this.module = h0Var;
        this.mapFeatureToggleProvider = jVar;
        this.genericMapPrivacyPermissionHandlerProvider = jVar2;
    }

    public static i0 a(h0 h0Var, dl0.j<o80.b> jVar, dl0.j<a30.d> jVar2) {
        return new i0(h0Var, jVar, jVar2);
    }

    public static y10.a c(h0 h0Var, o80.b bVar, a30.d dVar) {
        return (y10.a) dl0.i.e(h0Var.a(bVar, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y10.a get() {
        return c(this.module, (o80.b) this.mapFeatureToggleProvider.get(), (a30.d) this.genericMapPrivacyPermissionHandlerProvider.get());
    }
}
