package x20;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class k implements dl0.e<j> {
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private k(dl0.j<LiveConfigurations> jVar) {
        this.liveConfigurationsProvider = jVar;
    }

    public static k a(dl0.j<LiveConfigurations> jVar) {
        return new k(jVar);
    }

    public static j c(LiveConfigurations liveConfigurations) {
        return new j(liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
