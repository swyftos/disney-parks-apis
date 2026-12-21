package com.disney.wdpro.commons.utils;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class LatitudeLongitudeBounds implements Serializable {
    private static final long serialVersionUID = -791978361378315121L;
    private final LatitudeLongitude northeast;
    private final LatitudeLongitude southwest;

    public LatitudeLongitudeBounds(LatitudeLongitude latitudeLongitude, LatitudeLongitude latitudeLongitude2) {
        this.southwest = (LatitudeLongitude) Preconditions.checkNotNull(latitudeLongitude);
        this.northeast = (LatitudeLongitude) Preconditions.checkNotNull(latitudeLongitude2);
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
}
