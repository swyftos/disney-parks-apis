package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.park.model.FacilityAnalyticsNames;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c implements Serializable {
    private static final long serialVersionUID = 1;

    public enum a {
        RESTAURANT("Food"),
        MERCHANDISE("Merchandise"),
        UNKNOWN(FacilityAnalyticsNames.UNKNOWN);

        String name;

        a(String str) {
            this.name = str;
        }

        public String getFacilityTypeName() {
            return this.name;
        }
    }

    public a a() {
        throw null;
    }

    public String b() {
        throw null;
    }

    public String getId() {
        throw null;
    }

    public String getName() {
        throw null;
    }
}
