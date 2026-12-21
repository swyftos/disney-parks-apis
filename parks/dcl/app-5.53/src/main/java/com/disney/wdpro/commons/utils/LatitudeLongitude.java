package com.disney.wdpro.commons.utils;

import com.braze.models.IBrazeLocation;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class LatitudeLongitude implements Serializable {
    private static final long serialVersionUID = -6662272577946126657L;
    private double latitude;
    private double longitude;

    public static boolean isLatitudeLongitudeValid(double d, double d2) {
        return d >= -90.0d && d <= 90.0d && d2 >= -180.0d && d2 <= 180.0d;
    }

    public LatitudeLongitude(double d, double d2) {
        Preconditions.checkArgument(isLatitudeLongitudeValid(d, d2), "latitude must be between %d and %dand longitude must be between %d and %d\"", Double.valueOf(-90.0d), Double.valueOf(90.0d), Double.valueOf(-180.0d), Double.valueOf(180.0d));
        this.latitude = d;
        this.longitude = d2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LatitudeLongitude latitudeLongitude = (LatitudeLongitude) obj;
            if (Double.compare(latitudeLongitude.latitude, this.latitude) == 0 && Double.compare(latitudeLongitude.longitude, this.longitude) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.latitude);
        int i = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.longitude);
        return (i * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add(IBrazeLocation.LATITUDE, this.latitude).add(IBrazeLocation.LONGITUDE, this.longitude).toString();
    }
}
