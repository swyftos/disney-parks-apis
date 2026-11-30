package com.disney.wdpro.wayfinding.googlemaps.model;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes30.dex */
public class b implements Serializable {
    private com.disney.wdpro.wayfinding.model.b northeast;
    private com.disney.wdpro.wayfinding.model.b southwest;

    public com.disney.wdpro.wayfinding.model.b a() {
        return this.northeast;
    }

    public com.disney.wdpro.wayfinding.model.b b() {
        return this.southwest;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            com.disney.wdpro.wayfinding.model.b bVarA = bVar.a();
            com.disney.wdpro.wayfinding.model.b bVarB = bVar.b();
            if (bVarA != null && bVarB != null && bVarA.equals(this.northeast) && bVarB.equals(this.southwest)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.northeast, this.southwest);
    }
}
