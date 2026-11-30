package jw;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<c> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<f> hkdlEnvironmentProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<n> parkAppConfigurationProvider;
    private final dl0.j<o20.j> speedMonitorProvider;

    private d(dl0.j<bp.a> jVar, dl0.j<Context> jVar2, dl0.j<n> jVar3, dl0.j<o20.j> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<js.j> jVar6, dl0.j<f> jVar7) {
        this.appVersionUtilsProvider = jVar;
        this.contextProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.speedMonitorProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.experienceRepositoryProvider = jVar6;
        this.hkdlEnvironmentProvider = jVar7;
    }

    public static d a(dl0.j<bp.a> jVar, dl0.j<Context> jVar2, dl0.j<n> jVar3, dl0.j<o20.j> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<js.j> jVar6, dl0.j<f> jVar7) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static c c(bp.a aVar, Context context, n nVar, bl0.a<o20.j> aVar2, LiveConfigurations liveConfigurations, js.j jVar, f fVar) {
        return new c(aVar, context, nVar, aVar2, liveConfigurations, jVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((bp.a) this.appVersionUtilsProvider.get(), (Context) this.contextProvider.get(), (n) this.parkAppConfigurationProvider.get(), dl0.d.b(this.speedMonitorProvider), (LiveConfigurations) this.liveConfigurationsProvider.get(), (js.j) this.experienceRepositoryProvider.get(), (f) this.hkdlEnvironmentProvider.get());
    }
}
