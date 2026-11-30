package at;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a0 implements dl0.e<z> {
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private a0(dl0.j<LiveConfigurations> jVar, dl0.j<bp.l> jVar2) {
        this.liveConfigurationsProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static a0 a(dl0.j<LiveConfigurations> jVar, dl0.j<bp.l> jVar2) {
        return new a0(jVar, jVar2);
    }

    public static z c(LiveConfigurations liveConfigurations, bp.l lVar) {
        return new z(liveConfigurations, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z get() {
        return c((LiveConfigurations) this.liveConfigurationsProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
