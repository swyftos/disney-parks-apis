package com.disney.wdpro.commons.utils;

import com.disney.wdpro.analytics.AdobeAnalyticsHelper;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class LatitudeLongitude implements Serializable {
    public static final double MAX_LATITUDE = 90.0d;
    public static final double MAX_LONGITUDE = 180.0d;
    public static final double MIN_LATITUDE = -90.0d;
    public static final double MIN_LONGITUDE = -180.0d;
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

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public boolean hasCoordinates() {
        return (this.latitude == 0.0d || this.longitude == 0.0d) ? false : true;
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
        return MoreObjects.toStringHelper(this).add(AdobeAnalyticsHelper.KEY_LATITUDE, this.latitude).add(AdobeAnalyticsHelper.KEY_LONGITUDE, this.longitude).toString();
    }
}
