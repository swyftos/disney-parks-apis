package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MediaObject.java */
/* JADX INFO: loaded from: classes2.dex */
class StateInfo {
    private static final String LOG_TAG = "StateInfo";
    private final String stateName;

    private StateInfo(String str) {
        this.stateName = str;
    }

    public String getStateName() {
        return this.stateName;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof StateInfo) {
            return this.stateName.equals(((StateInfo) obj).stateName);
        }
        return false;
    }

    public HashMap<String, Object> toObjectMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("state.name", this.stateName);
        return map;
    }

    public String toString() {
        return "{ class: \"StateInfo\", stateName: \"" + this.stateName + "\"}";
    }

    public static StateInfo create(String str) {
        if (str == null || str.length() == 0) {
            Log.debug("Media", LOG_TAG, "create - Error parsing StateInfo, state name cannot be empty", new Object[0]);
            return null;
        }
        if (!Pattern.compile("^[a-zA-Z0-9_.]{1,64}$").matcher(str).find()) {
            Log.debug("Media", LOG_TAG, "create - Error creating StateInfo, state name cannot contain special characters. Only alphabets, digits, '_' and '.' are allowed.", new Object[0]);
            return null;
        }
        return new StateInfo(str);
    }

    public static StateInfo fromObjectMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return create(DataReader.optString(map, "state.name", null));
    }
}
