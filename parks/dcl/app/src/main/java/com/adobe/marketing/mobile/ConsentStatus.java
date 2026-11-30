package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.braze.Constants;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
enum ConsentStatus {
    YES("y"),
    NO(Constants.BRAZE_PUSH_CUSTOM_NOTIFICATION_ID),
    PENDING("p");

    private static final String LOG_SOURCE = "ConsentStatus";
    private final String value;

    ConsentStatus(String str) {
        this.value = str;
    }

    String getValue() {
        return this.value;
    }

    static ConsentStatus fromString(String str) {
        for (ConsentStatus consentStatus : values()) {
            if (consentStatus.getValue().equalsIgnoreCase(str)) {
                return consentStatus;
            }
        }
        return EdgeConstants.Defaults.COLLECT_CONSENT_PENDING;
    }

    static ConsentStatus getCollectConsentOrDefault(Map<String, Object> map) {
        Map typedMap;
        try {
            Map typedMap2 = DataReader.getTypedMap(Object.class, map, "consents");
            return fromString((typedMap2 == null || (typedMap = DataReader.getTypedMap(Object.class, typedMap2, "collect")) == null) ? null : DataReader.getString(typedMap, "val"));
        } catch (DataReaderException unused) {
            Log.trace("Edge", LOG_SOURCE, "Failed to read collect consent from event data, defaulting to (p)", new Object[0]);
            return EdgeConstants.Defaults.COLLECT_CONSENT_PENDING;
        }
    }
}
