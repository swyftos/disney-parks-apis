package xv;

import android.content.Context;
import com.disney.wdpro.park.model.AnalyticsConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c0 implements dl0.e<qm.n> {
    private final dl0.j<AnalyticsConfiguration> configProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<so.a> disneyLocaleProvider;
    private final dl0.j<b30.k> geofencePolygonVerticesProviderImplProvider;
    private final dl0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;

    private c0(dl0.j<Context> jVar, dl0.j<AnalyticsConfiguration> jVar2, dl0.j<so.a> jVar3, dl0.j<kotlinx.coroutines.l0> jVar4, dl0.j<com.disney.wdpro.commons.monitor.l> jVar5, dl0.j<b30.k> jVar6) {
        this.contextProvider = jVar;
        this.configProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
        this.locationMonitorProvider = jVar5;
        this.geofencePolygonVerticesProviderImplProvider = jVar6;
    }

    public static c0 a(dl0.j<Context> jVar, dl0.j<AnalyticsConfiguration> jVar2, dl0.j<so.a> jVar3, dl0.j<kotlinx.coroutines.l0> jVar4, dl0.j<com.disney.wdpro.commons.monitor.l> jVar5, dl0.j<b30.k> jVar6) {
        return new c0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static qm.n c(Context context, AnalyticsConfiguration analyticsConfiguration, so.a aVar, kotlinx.coroutines.l0 l0Var, com.disney.wdpro.commons.monitor.l lVar, b30.k kVar) {
        return (qm.n) dl0.i.e(b0.INSTANCE.a(context, analyticsConfiguration, aVar, l0Var, lVar, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qm.n get() {
        return c((Context) this.contextProvider.get(), (AnalyticsConfiguration) this.configProvider.get(), (so.a) this.disneyLocaleProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (b30.k) this.geofencePolygonVerticesProviderImplProvider.get());
    }
}
