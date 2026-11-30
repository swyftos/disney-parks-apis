package qv;

import b30.k;
import com.disney.wdpro.commons.monitor.l;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements e<a> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<k> geofencePolygonCoordinatesProviderImplProvider;
    private final j<l> locationMonitorProvider;

    private b(j<qm.j> jVar, j<l> jVar2, j<k> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.locationMonitorProvider = jVar2;
        this.geofencePolygonCoordinatesProviderImplProvider = jVar3;
    }

    public static b a(j<qm.j> jVar, j<l> jVar2, j<k> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(qm.j jVar, l lVar, k kVar) {
        return new a(jVar, lVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((qm.j) this.analyticsHelperProvider.get(), (l) this.locationMonitorProvider.get(), (k) this.geofencePolygonCoordinatesProviderImplProvider.get());
    }
}
