package ao;

import android.location.Location;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.monitor.l;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
public class c {
    private static final String LAT = "lat";
    private static final String LON = "long";
    private final k analyticsHelper;
    private final l locationMonitor;

    @Inject
    public c(k kVar, l lVar) {
        this.analyticsHelper = kVar;
        this.locationMonitor = lVar;
    }

    public Location a() {
        Location locationC = this.locationMonitor.c(true);
        if (locationC != null) {
            return locationC;
        }
        this.locationMonitor.b(true);
        return this.locationMonitor.c(true);
    }

    public void b(String str, g gVar) {
        Map mapR = this.analyticsHelper.r();
        mapR.putAll(gVar.a());
        this.analyticsHelper.b(str, mapR);
    }

    public void c(String str, g gVar) {
        Map mapR = this.analyticsHelper.r();
        mapR.putAll(gVar.a());
        Location locationA = a();
        if (locationA != null) {
            mapR.put(LAT, String.valueOf(locationA.getLatitude()));
            mapR.put(LON, String.valueOf(locationA.getLongitude()));
        }
        this.analyticsHelper.b(str, mapR);
    }
}
