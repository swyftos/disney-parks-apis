package ep;

import com.disney.wdpro.park.activities.FinderActivity;
import com.google.android.gms.common.GoogleApiAvailability;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
public class m {
    @Inject
    public m() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(FinderActivity finderActivity) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(finderActivity);
        if (iIsGooglePlayServicesAvailable == 0 || !googleApiAvailability.isUserResolvableError(iIsGooglePlayServicesAvailable)) {
            return;
        }
        googleApiAvailability.getErrorDialog(finderActivity, iIsGooglePlayServicesAvailable, 9000).show();
    }
}
