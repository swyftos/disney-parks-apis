package s70;

import com.disney.wdpro.commons.config.LiveConfigurations;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class j0 implements e<Boolean> {
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final e0 module;

    private j0(e0 e0Var, j<LiveConfigurations> jVar) {
        this.module = e0Var;
        this.liveConfigurationsProvider = jVar;
    }

    public static j0 a(e0 e0Var, j<LiveConfigurations> jVar) {
        return new j0(e0Var, jVar);
    }

    public static boolean c(e0 e0Var, LiveConfigurations liveConfigurations) {
        return e0Var.b(liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean get() {
        return Boolean.valueOf(c(this.module, (LiveConfigurations) this.liveConfigurationsProvider.get()));
    }
}
