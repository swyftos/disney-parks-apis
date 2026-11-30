package com.disney.wdpro.opp.dine.common;

import android.location.Location;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/LocationHelperImpl;", "Lcom/disney/wdpro/opp/dine/common/LocationHelper;", "<init>", "()V", "calculateDistanceBetween", "", "latitudeOne", "", "longitudeOne", "latitudeTwo", "longitudeTwo", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationHelperImpl implements LocationHelper {
    public static final int $stable = 0;

    @Inject
    public LocationHelperImpl() {
    }

    @Override // com.disney.wdpro.opp.dine.common.LocationHelper
    public float calculateDistanceBetween(double latitudeOne, double longitudeOne, double latitudeTwo, double longitudeTwo) {
        float[] fArr = new float[3];
        Location.distanceBetween(latitudeOne, longitudeOne, latitudeTwo, longitudeTwo, fArr);
        return fArr[0];
    }
}
