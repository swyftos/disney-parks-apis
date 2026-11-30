package com.disney.wdpro.commons.utils;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LatitudeLongitude {
    public static double MAX_LATITUDE = 90.0d;
    public static double MAX_LONGITUDE = 180.0d;
    public static double MIN_LATITUDE = -90.0d;
    public static double MIN_LONGITUDE = -180.0d;
    private double latitude;
    private double longitude;

    public LatitudeLongitude(double d, double d2) {
        Preconditions.checkArgument(isLatitudeLongitudeValid(d, d2), "latitude must be between %d and %dand longitude must be between %d and %d\"", Double.valueOf(MIN_LATITUDE), Double.valueOf(MAX_LATITUDE), Double.valueOf(MIN_LONGITUDE), Double.valueOf(MAX_LONGITUDE));
        this.latitude = d;
        this.longitude = d2;
    }

    public static boolean isLatitudeLongitudeValid(double d, double d2) {
        return d >= MIN_LATITUDE && d <= MAX_LATITUDE && d2 >= MIN_LONGITUDE && d2 <= MAX_LONGITUDE;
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

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.latitude);
        int i = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.longitude);
        return (i * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("latitude", this.latitude).add("longitude", this.longitude).toString();
    }
}
