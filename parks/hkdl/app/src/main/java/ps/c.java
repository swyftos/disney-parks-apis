package ps;

import android.location.Location;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import java.util.Map;
import javax.inject.Inject;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class c {
    private final j analyticsHelper;
    private final l locationMonitor;

    @Inject
    public c(j jVar, l lVar) {
        this.analyticsHelper = jVar;
        this.locationMonitor = lVar;
    }

    public Location a() {
        Location locationB = this.locationMonitor.b(true);
        if (locationB != null) {
            return locationB;
        }
        this.locationMonitor.a(true);
        return this.locationMonitor.b(true);
    }

    public void b(String str, f fVar) {
        Map<String, String> mapO = this.analyticsHelper.o();
        mapO.putAll(fVar.a());
        this.analyticsHelper.b(str, mapO);
    }

    public void c(DynamicAnalytics dynamicAnalytics, f fVar) {
        if (dynamicAnalytics == null) {
            return;
        }
        Map<String, String> mapO = this.analyticsHelper.o();
        Map<String, String> mapA = (dynamicAnalytics.getData() == null || dynamicAnalytics.getData().isEmpty() || !dynamicAnalytics.getData().containsKey("link.category")) ? fVar.a() : fVar.b(dynamicAnalytics.getData().get("link.category"));
        mapO.putAll(mapA);
        Location locationA = a();
        if (locationA != null) {
            mapO.put("lat", String.valueOf(locationA.getLatitude()));
            mapO.put("long", String.valueOf(locationA.getLongitude()));
        }
        this.analyticsHelper.b(dynamicAnalytics.getAction(), mapO);
    }

    public void d(String str, f fVar) {
        Map<String, String> mapO = this.analyticsHelper.o();
        mapO.putAll(fVar.a());
        Location locationA = a();
        if (locationA != null) {
            mapO.put("lat", String.valueOf(locationA.getLatitude()));
            mapO.put("long", String.valueOf(locationA.getLongitude()));
        }
        this.analyticsHelper.b(str, mapO);
    }
}
