package com.disney.wdpro.dash.couchbase;

import com.disney.wdpro.park.activities.FinderActivity;
import com.google.android.gms.common.GoogleApiAvailability;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public class j {
    private static final int PLAY_SERVICES_RESOLUTION_REQUEST = 9000;

    @Inject
    public j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(FinderActivity finderActivity) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(finderActivity);
        if (iIsGooglePlayServicesAvailable == 0 || !googleApiAvailability.isUserResolvableError(iIsGooglePlayServicesAvailable)) {
            return;
        }
        googleApiAvailability.getErrorDialog(finderActivity, iIsGooglePlayServicesAvailable, PLAY_SERVICES_RESOLUTION_REQUEST).show();
    }
}
