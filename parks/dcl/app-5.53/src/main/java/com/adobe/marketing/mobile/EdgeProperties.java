package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class EdgeProperties {
    private final String LOG_SOURCE = "EdgeProperties";
    private String locationHint;
    private Calendar locationHintExpiryDate;
    private final NamedCollection namedCollection;

    EdgeProperties(NamedCollection namedCollection) {
        this.namedCollection = namedCollection;
    }

    String getLocationHint() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        Calendar calendar2 = this.locationHintExpiryDate;
        if (calendar2 == null || !calendar2.after(calendar)) {
            return null;
        }
        return this.locationHint;
    }

    Boolean setLocationHint(String str, int i) {
        String locationHint = getLocationHint();
        Boolean boolValueOf = Boolean.valueOf((locationHint == null && !StringUtils.isNullOrEmpty(str)) || !(locationHint == null || locationHint.equals(str)));
        if (StringUtils.isNullOrEmpty(str)) {
            this.locationHint = null;
            this.locationHintExpiryDate = null;
        } else {
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
            calendar.add(13, Math.max(i, 0));
            this.locationHint = str;
            this.locationHintExpiryDate = calendar;
        }
        saveToPersistence();
        return boolValueOf;
    }

    void loadFromPersistence() {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.warning("Edge", "EdgeProperties", "Local Storage Service is null. Unable to load properties from persistence.", new Object[0]);
            return;
        }
        String string = namedCollection.getString("locationHint", null);
        long j = this.namedCollection.getLong("locationHintExpiryTimestamp", 0L);
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        calendar.setTimeInMillis(j);
        this.locationHint = string;
        this.locationHintExpiryDate = calendar;
    }

    void saveToPersistence() {
        if (this.namedCollection == null) {
            Log.warning("Edge", "EdgeProperties", "Local Storage Service is null. Unable to save properties to persistence.", new Object[0]);
            return;
        }
        if (StringUtils.isNullOrEmpty(this.locationHint)) {
            this.namedCollection.remove("locationHint");
        } else {
            this.namedCollection.setString("locationHint", this.locationHint);
        }
        Calendar calendar = this.locationHintExpiryDate;
        if (calendar == null) {
            this.namedCollection.remove("locationHintExpiryTimestamp");
        } else {
            this.namedCollection.setLong("locationHintExpiryTimestamp", calendar.getTimeInMillis());
        }
    }

    Map<String, Object> toEventData() {
        HashMap map = new HashMap();
        String locationHint = getLocationHint();
        if (locationHint != null) {
            map.put("locationHint", locationHint);
        }
        return map;
    }
}
