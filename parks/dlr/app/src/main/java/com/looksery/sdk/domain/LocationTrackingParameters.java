package com.looksery.sdk.domain;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class LocationTrackingParameters {
    private final float mDistanceFilterMeters;
    private final long mLocationUpdateIntervalMillis;

    public LocationTrackingParameters(long j, float f) {
        this.mLocationUpdateIntervalMillis = j;
        this.mDistanceFilterMeters = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && LocationTrackingParameters.class == obj.getClass()) {
            LocationTrackingParameters locationTrackingParameters = (LocationTrackingParameters) obj;
            if (this.mLocationUpdateIntervalMillis != locationTrackingParameters.mLocationUpdateIntervalMillis && Float.compare(locationTrackingParameters.mDistanceFilterMeters, this.mDistanceFilterMeters) == 0) {
                return true;
            }
        }
        return false;
    }

    public float getDistanceFilterMeters() {
        return this.mDistanceFilterMeters;
    }

    public long getLocationUpdateIntervalMillis() {
        return this.mLocationUpdateIntervalMillis;
    }

    public int hashCode() {
        long j = this.mLocationUpdateIntervalMillis;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        float f = this.mDistanceFilterMeters;
        return i + (f != 0.0f ? Float.floatToIntBits(f) : 0);
    }

    public String toString() {
        return "LocationTrackingParameters{mLocationUpdateIntervalMillis=" + this.mLocationUpdateIntervalMillis + ", mDistanceFilterMeters=" + this.mDistanceFilterMeters + '}';
    }
}
