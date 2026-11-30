package a10;

import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d implements dl0.e<c> {
    private final dl0.j<u> configProvider;
    private final dl0.j<qm.n> crashHelperProvider;

    private d(dl0.j<u> jVar, dl0.j<qm.n> jVar2) {
        this.configProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static d a(dl0.j<u> jVar, dl0.j<qm.n> jVar2) {
        return new d(jVar, jVar2);
    }

    public static c c(u uVar, qm.n nVar) {
        return new c(uVar, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((u) this.configProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
