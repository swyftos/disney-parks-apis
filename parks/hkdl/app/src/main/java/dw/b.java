package dw;

import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements e<a> {
    private final j<DisneyLocationRegionsMonitor> locationRegionsMonitorProvider;

    private b(j<DisneyLocationRegionsMonitor> jVar) {
        this.locationRegionsMonitorProvider = jVar;
    }

    public static b a(j<DisneyLocationRegionsMonitor> jVar) {
        return new b(jVar);
    }

    public static a c(DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        return new a(disneyLocationRegionsMonitor);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((DisneyLocationRegionsMonitor) this.locationRegionsMonitorProvider.get());
    }
}
