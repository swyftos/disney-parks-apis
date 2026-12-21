package com.adobe.marketing.mobile.places;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class PlacesConfiguration {
    private static final String CLASS_NAME = "PlacesConfiguration";
    private String endpoint;
    private boolean isValid;
    private List<PlacesLibrary> libraries;
    private long membershipTtl;

    PlacesConfiguration(Map<String, Object> map) {
        this();
        if (map == null) {
            this.isValid = false;
            Log.warning("Places", CLASS_NAME, "Constructor - Places Configuration : Configuration eventData is null", new Object[0]);
            return;
        }
        this.libraries = new ArrayList();
        List<Map> listOptTypedList = DataReader.optTypedList(Map.class, map, "places.libraries", (List) null);
        if (listOptTypedList == null) {
            this.isValid = false;
            Log.warning("Places", CLASS_NAME, "Constructor - No places libraries found in configuration", new Object[0]);
            return;
        }
        for (Map map2 : listOptTypedList) {
            if (map2 != null && !map2.isEmpty()) {
                String strOptString = DataReader.optString(map2, "id", "");
                if (StringUtils.isNullOrEmpty(strOptString)) {
                    Log.warning("Places", CLASS_NAME, "Constructor - Invalid places library Id.", new Object[0]);
                } else {
                    this.libraries.add(new PlacesLibrary(strOptString));
                }
            }
        }
        if (this.libraries.isEmpty()) {
            this.isValid = false;
            Log.warning("Places", CLASS_NAME, "Constructor - Places Configuration : No valid libraries found in configuration", new Object[0]);
            return;
        }
        String strOptString2 = DataReader.optString(map, "places.endpoint", "");
        this.endpoint = strOptString2;
        if (StringUtils.isNullOrEmpty(strOptString2)) {
            this.isValid = false;
            Log.warning("Places", CLASS_NAME, "Constructor - Places Configuration : No valid endpoint found in configuration", new Object[0]);
        } else {
            this.membershipTtl = DataReader.optLong(map, "places.membershipttl", 3600L);
            this.isValid = true;
        }
    }

    String getLibrariesQueryString() {
        StringBuilder sb = new StringBuilder();
        for (PlacesLibrary placesLibrary : this.libraries) {
            sb.append("&library=");
            sb.append(placesLibrary.getLibraryId());
        }
        return sb.toString();
    }

    String getEndpoint() {
        return this.endpoint;
    }

    boolean isValid() {
        return this.isValid;
    }

    long getMembershipTtl() {
        return this.membershipTtl;
    }

    private PlacesConfiguration() {
    }
}
