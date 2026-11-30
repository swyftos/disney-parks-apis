package com.adobe.marketing.mobile;

import java.util.Map;
import ld.t;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
enum ConsentStatus {
    YES("y"),
    NO("n"),
    PENDING("p");

    private static final String LOG_SOURCE = "ConsentStatus";
    private final String value;

    ConsentStatus(String str) {
        this.value = str;
    }

    static ConsentStatus fromString(String str) {
        for (ConsentStatus consentStatus : values()) {
            if (consentStatus.getValue().equalsIgnoreCase(str)) {
                return consentStatus;
            }
        }
        return EdgeConstants.Defaults.b;
    }

    static ConsentStatus getCollectConsentOrDefault(Map<String, Object> map) {
        Map mapJ;
        try {
            Map mapJ2 = ae.b.j(Object.class, map, "consents");
            return fromString((mapJ2 == null || (mapJ = ae.b.j(Object.class, mapJ2, "collect")) == null) ? null : ae.b.e(mapJ, "val"));
        } catch (ae.c unused) {
            t.e("Edge", LOG_SOURCE, "Failed to read collect consent from event data, defaulting to (p)", new Object[0]);
            return EdgeConstants.Defaults.b;
        }
    }

    String getValue() {
        return this.value;
    }
}
