package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class TimeZoneAttributeHandler implements ProfileAttributeHandler {
    private static final String LOG_SOURCE = "TimeZoneAttributeHandler";
    private final ProfileAttributeStore store;

    TimeZoneAttributeHandler(ProfileAttributeStore profileAttributeStore) {
        this.store = profileAttributeStore;
    }

    @Override // com.adobe.marketing.mobile.edge.identity.ProfileAttributeHandler
    public String getAttributeKey() {
        return CoreConstants.EventDataKeys.ProfileAttributes.TIMEZONE;
    }

    @Override // com.adobe.marketing.mobile.edge.identity.ProfileAttributeHandler
    public Map<String, Object> collectFromEvent(Event event) {
        String strOptString = DataReader.optString(event.getEventData(), getAttributeKey(), null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            return null;
        }
        if (strOptString.equals(this.store.getString(getAttributeKey()))) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Timezone '" + strOptString + "' is unchanged, skipping sync.", new Object[0]);
            return null;
        }
        this.store.setString(getAttributeKey(), strOptString);
        return Map.of(getAttributeKey(), strOptString);
    }

    @Override // com.adobe.marketing.mobile.edge.identity.ProfileAttributeHandler
    public Map<String, Object> collectFromStorage() {
        String string = this.store.getString(getAttributeKey());
        if (StringUtils.isNullOrEmpty(string)) {
            return null;
        }
        return Map.of(getAttributeKey(), string);
    }
}
