package com.disney.wdpro.wayfinding.model;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes30.dex */
public class b implements Serializable {
    public double lat;
    public double lng;

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.lat == this.lat && bVar.lng == this.lng) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.lat), Double.valueOf(this.lng));
    }
}
