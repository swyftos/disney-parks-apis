package xv;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionFeatureFlags;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w1 implements dl0.e<DisneyLocationRegionFeatureFlags> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final s1 module;
    private final dl0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final dl0.j<jw.j> settingsProvider;

    private w1(s1 s1Var, dl0.j<jw.j> jVar, dl0.j<RemoteConfiguration> jVar2, dl0.j<bp.a> jVar3) {
        this.module = s1Var;
        this.settingsProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static w1 a(s1 s1Var, dl0.j<jw.j> jVar, dl0.j<RemoteConfiguration> jVar2, dl0.j<bp.a> jVar3) {
        return new w1(s1Var, jVar, jVar2, jVar3);
    }

    public static DisneyLocationRegionFeatureFlags c(s1 s1Var, jw.j jVar, RemoteConfiguration remoteConfiguration, bp.a aVar) {
        return (DisneyLocationRegionFeatureFlags) dl0.i.e(s1Var.d(jVar, remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DisneyLocationRegionFeatureFlags get() {
        return c(this.module, (jw.j) this.settingsProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
