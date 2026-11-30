package pv;

import android.location.Location;
import com.braze.BrazeUser;
import com.braze.IBraze;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, d2 = {"Lpv/l;", "Lc10/d;", "Lcom/braze/IBraze;", "iBraze", "", "shouldGetContentCardIds", "Lb30/k;", "geofencePolygonVerticesProviderImpl", "<init>", "(Lcom/braze/IBraze;ZLb30/k;)V", "Landroid/location/Location;", "location", "isRequestImmediateDataFlush", "", "h", "(Landroid/location/Location;Z)V", "Lb30/k;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l extends c10.d {
    private final b30.k geofencePolygonVerticesProviderImpl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(IBraze iBraze, boolean z, b30.k kVar) {
        super(iBraze, z);
        Intrinsics.checkNotNullParameter(iBraze, "iBraze");
        Intrinsics.checkNotNullParameter(kVar, "geofencePolygonVerticesProviderImpl");
        this.geofencePolygonVerticesProviderImpl = kVar;
    }

    public void h(Location location, boolean isRequestImmediateDataFlush) {
        BrazeUser currentUser;
        Intrinsics.checkNotNullParameter(location, "location");
        Location locationA = this.geofencePolygonVerticesProviderImpl.a(location);
        if (locationA != null && (currentUser = j().getCurrentUser()) != null) {
            BrazeUser.setLastKnownLocation$default(currentUser, locationA.getLatitude(), locationA.getLongitude(), Double.valueOf(locationA.getAltitude()), Double.valueOf(locationA.getAccuracy()), (Double) null, 16, (Object) null);
        }
        if (isRequestImmediateDataFlush) {
            j().requestImmediateDataFlush();
        }
    }
}
