package s70;

import dl0.e;
import dl0.i;
import dl0.j;
import i10.SessionSyncFiltersConfig;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class n0 implements e<e0.b> {
    private final j<SessionSyncFiltersConfig> configProvider;
    private final e0 module;

    private n0(e0 e0Var, j<SessionSyncFiltersConfig> jVar) {
        this.module = e0Var;
        this.configProvider = jVar;
    }

    public static n0 a(e0 e0Var, j<SessionSyncFiltersConfig> jVar) {
        return new n0(e0Var, jVar);
    }

    public static e0.b c(e0 e0Var, SessionSyncFiltersConfig sessionSyncFiltersConfig) {
        return (e0.b) i.e(e0Var.f(sessionSyncFiltersConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0.b get() {
        return c(this.module, (SessionSyncFiltersConfig) this.configProvider.get());
    }
}
