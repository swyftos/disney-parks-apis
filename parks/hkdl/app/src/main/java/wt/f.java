package wt;

import js.q;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<e> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<q> finderConfigurationRepositoryProvider;

    private f(dl0.j<q> jVar, dl0.j<qm.j> jVar2) {
        this.finderConfigurationRepositoryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static f a(dl0.j<q> jVar, dl0.j<qm.j> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(q qVar, qm.j jVar) {
        return new e(qVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((q) this.finderConfigurationRepositoryProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
