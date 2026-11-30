package com.disney.wdpro.commons.utils;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class LatitudeLongitudeBounds implements Serializable {
    private static final long serialVersionUID = -791978361378315121L;
    private final LatitudeLongitude northeast;
    private final LatitudeLongitude southwest;

    public LatitudeLongitudeBounds(LatitudeLongitude latitudeLongitude, LatitudeLongitude latitudeLongitude2) {
        this.southwest = (LatitudeLongitude) Preconditions.checkNotNull(latitudeLongitude);
        this.northeast = (LatitudeLongitude) Preconditions.checkNotNull(latitudeLongitude2);
    }

    public LatitudeLongitude getSouthwest() {
        return this.southwest;
    }

    public LatitudeLongitude getNortheast() {
        return this.northeast;
    }

    public final boolean contains(LatitudeLongitude latitudeLongitude) {
        double latitude = latitudeLongitude.getLatitude();
        return this.southwest.getLatitude() <= latitude && latitude <= this.northeast.getLatitude() && contains(latitudeLongitude.getLongitude());
    }

    private boolean contains(double d) {
        if (this.southwest.getLongitude() <= this.northeast.getLongitude()) {
            return this.southwest.getLongitude() <= d && d <= this.northeast.getLongitude();
        }
        return this.southwest.getLongitude() <= d || d <= this.northeast.getLongitude();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LatitudeLongitudeBounds latitudeLongitudeBounds = (LatitudeLongitudeBounds) obj;
            if (this.southwest.equals(latitudeLongitudeBounds.southwest) && this.northeast.equals(latitudeLongitudeBounds.northeast)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.southwest.hashCode() * 31) + this.northeast.hashCode();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("southwest", this.southwest).add("northeast", this.northeast).toString();
    }

    public static final class Builder {
        private boolean empty = true;
        private double northLatitude;
        private double northLongitude;
        private double southLatitude;
        private double southLongitude;

        public LatitudeLongitudeBounds build() {
            return new LatitudeLongitudeBounds(new LatitudeLongitude(this.southLatitude, this.southLongitude), new LatitudeLongitude(this.northLatitude, this.northLongitude));
        }

        public Builder include(LatitudeLongitude latitudeLongitude) {
            if (this.empty) {
                this.empty = false;
                double latitude = latitudeLongitude.getLatitude();
                this.northLatitude = latitude;
                this.southLatitude = latitude;
                double longitude = latitudeLongitude.getLongitude();
                this.northLongitude = longitude;
                this.southLongitude = longitude;
            }
            double latitude2 = latitudeLongitude.getLatitude();
            double longitude2 = latitudeLongitude.getLongitude();
            if (latitude2 > this.northLatitude) {
                this.northLatitude = latitude2;
            }
            if (latitude2 < this.southLatitude) {
                this.southLatitude = latitude2;
            }
            if (longitude2 > this.northLongitude) {
                this.northLongitude = longitude2;
            }
            if (longitude2 < this.southLongitude) {
                this.southLongitude = longitude2;
            }
            return this;
        }
    }
}
