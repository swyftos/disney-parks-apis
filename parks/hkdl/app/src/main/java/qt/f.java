package qt;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<e> {
    private final dl0.j<js.b> blockoutsRepositoryProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private f(dl0.j<js.b> jVar, dl0.j<LiveConfigurations> jVar2) {
        this.blockoutsRepositoryProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
    }

    public static f a(dl0.j<js.b> jVar, dl0.j<LiveConfigurations> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(js.b bVar, LiveConfigurations liveConfigurations) {
        return new e(bVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((js.b) this.blockoutsRepositoryProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
