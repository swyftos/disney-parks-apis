package ol;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.android.mdx.application.MdxApplication;
import com.disney.wdpro.beaconanalytics.BeaconAnalytics;
import com.disney.wdpro.beaconservices.manager.BeaconConfig;
import com.disney.wdpro.beaconservices.manager.GeofenceManager;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
import fp0.i;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes32.dex */
public class b implements a {
    private static final String APP_VERSION = "appVersion";
    private static final String TAG = "b";
    private i adobeBeaconNotifier;
    private final k analyticsHelper;
    private final BeaconAnalytics beaconAnalytics;
    private final BeaconConfig beaconConfig;
    private final GeofenceManager beaconGeofenceManager;
    private final Context context;
    private final MbleSecretConfig mbleSecretConfig;
    private final n parkAppConfiguration;
    private final Vendomatic vendomatic;

    @Inject
    public b(Context context, GeofenceManager geofenceManager, BeaconConfig beaconConfig, BeaconAnalytics beaconAnalytics, Vendomatic vendomatic, MbleSecretConfig mbleSecretConfig, k kVar, n nVar) {
        this.context = context.getApplicationContext();
        this.beaconGeofenceManager = geofenceManager;
        this.beaconConfig = beaconConfig;
        this.beaconAnalytics = beaconAnalytics;
        this.vendomatic = vendomatic;
        this.mbleSecretConfig = mbleSecretConfig;
        this.analyticsHelper = kVar;
        this.parkAppConfiguration = nVar;
    }

    @Override // ol.a
    public void a(MdxApplication mdxApplication) {
        this.beaconConfig.loadFrom(this.vendomatic.getBeaconConfig());
    }
}
