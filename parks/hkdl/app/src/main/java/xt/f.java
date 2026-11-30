package xt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<e> {
    private final dl0.j<o80.b> mapFeatureToggleProvider;

    private f(dl0.j<o80.b> jVar) {
        this.mapFeatureToggleProvider = jVar;
    }

    public static f a(dl0.j<o80.b> jVar) {
        return new f(jVar);
    }

    public static e c(o80.b bVar) {
        return new e(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((o80.b) this.mapFeatureToggleProvider.get());
    }
}
