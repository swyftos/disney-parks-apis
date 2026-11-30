package xv;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p3 implements dl0.e<com.disney.wdpro.facilityui.fragments.r3> {
    private final dl0.j<Bus> busProvider;
    private final dl0.j<qt.h> facetCategoryConfigProvider;
    private final dl0.j<ps.c> facilityUIAnalyticsTrackerProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final c2 module;

    private p3(c2 c2Var, dl0.j<ps.c> jVar, dl0.j<Bus> jVar2, dl0.j<qt.h> jVar3, dl0.j<LiveConfigurations> jVar4) {
        this.module = c2Var;
        this.facilityUIAnalyticsTrackerProvider = jVar;
        this.busProvider = jVar2;
        this.facetCategoryConfigProvider = jVar3;
        this.liveConfigurationsProvider = jVar4;
    }

    public static p3 a(c2 c2Var, dl0.j<ps.c> jVar, dl0.j<Bus> jVar2, dl0.j<qt.h> jVar3, dl0.j<LiveConfigurations> jVar4) {
        return new p3(c2Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.facilityui.fragments.r3 c(c2 c2Var, ps.c cVar, Bus bus, qt.h hVar, LiveConfigurations liveConfigurations) {
        return (com.disney.wdpro.facilityui.fragments.r3) dl0.i.e(c2Var.M(cVar, bus, hVar, liveConfigurations));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.r3 get() {
        return c(this.module, (ps.c) this.facilityUIAnalyticsTrackerProvider.get(), (Bus) this.busProvider.get(), (qt.h) this.facetCategoryConfigProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
