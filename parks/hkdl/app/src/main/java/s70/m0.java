package s70;

import com.disney.wdpro.commons.config.LiveConfigurations;
import dl0.e;
import dl0.i;
import dl0.j;
import i10.SessionSyncFiltersConfig;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m0 implements e<SessionSyncFiltersConfig> {
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final e0 module;

    private m0(e0 e0Var, j<LiveConfigurations> jVar) {
        this.module = e0Var;
        this.liveConfigurationsProvider = jVar;
    }

    public static m0 a(e0 e0Var, j<LiveConfigurations> jVar) {
        return new m0(e0Var, jVar);
    }

    public static SessionSyncFiltersConfig c(e0 e0Var, LiveConfigurations liveConfigurations) {
        return (SessionSyncFiltersConfig) i.e(e0Var.e(liveConfigurations));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionSyncFiltersConfig get() {
        return c(this.module, (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
