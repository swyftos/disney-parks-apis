package xt;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.r;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k implements dl0.e<j> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<ut.a> clusterRendererHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<r> mapConfigurationProvider;
    private final dl0.j<zt.a> tileProvider;

    private k(dl0.j<r> jVar, dl0.j<zt.a> jVar2, dl0.j<qm.j> jVar3, dl0.j<Context> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<ut.a> jVar6) {
        this.mapConfigurationProvider = jVar;
        this.tileProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.contextProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.clusterRendererHelperProvider = jVar6;
    }

    public static k a(dl0.j<r> jVar, dl0.j<zt.a> jVar2, dl0.j<qm.j> jVar3, dl0.j<Context> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<ut.a> jVar6) {
        return new k(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static j c(r rVar, zt.a aVar, qm.j jVar, Context context, LiveConfigurations liveConfigurations, ut.a aVar2) {
        return new j(rVar, aVar, jVar, context, liveConfigurations, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((r) this.mapConfigurationProvider.get(), (zt.a) this.tileProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (ut.a) this.clusterRendererHelperProvider.get());
    }
}
