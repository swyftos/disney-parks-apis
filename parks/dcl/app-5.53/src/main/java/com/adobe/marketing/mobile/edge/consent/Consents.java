package com.adobe.marketing.mobile.edge.consent;

import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class Consents {
    private Map<String, Object> consentsMap;

    private Consents() {
        this.consentsMap = new HashMap();
    }

    Consents(Consents consents) {
        this.consentsMap = new HashMap();
        if (consents == null) {
            return;
        }
        this.consentsMap = Utils.optDeepCopy(consents.consentsMap, new HashMap());
    }

    Consents(Map<String, Object> map) {
        this.consentsMap = new HashMap();
        if (map == null || map.isEmpty()) {
            return;
        }
        this.consentsMap = Utils.optDeepCopy(DataReader.optTypedMap(Object.class, map, "consents", new HashMap()), new HashMap());
    }

    String getTimestamp() {
        if (isEmpty()) {
            return null;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, this.consentsMap, "metadata", (Map) null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            return null;
        }
        return DataReader.optString(mapOptTypedMap, "time", (String) null);
    }

    void setTimestamp(long j) {
        if (isEmpty()) {
            return;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, this.consentsMap, "metadata", (Map) null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            mapOptTypedMap = new HashMap();
        }
        mapOptTypedMap.put("time", TimeUtils.getISO8601UTCDateWithMilliseconds(new Date(j)));
        this.consentsMap.put("metadata", mapOptTypedMap);
    }

    boolean isEmpty() {
        return MapUtils.isNullOrEmpty(this.consentsMap);
    }

    void merge(Consents consents) {
        if (consents == null || consents.isEmpty()) {
            return;
        }
        if (isEmpty()) {
            this.consentsMap = consents.consentsMap;
        } else {
            this.consentsMap.putAll(consents.consentsMap);
        }
    }

    Map<String, Object> asXDMMap() {
        Map<String, Object> mapOptDeepCopy = Utils.optDeepCopy(this.consentsMap, new HashMap());
        HashMap map = new HashMap();
        map.put("consents", mapOptDeepCopy);
        return map;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Consents)) {
            return false;
        }
        Consents consents = (Consents) obj;
        Map<String, Object> map = this.consentsMap;
        if (map == null) {
            return consents.consentsMap == null;
        }
        return map.equals(consents.consentsMap);
    }

    boolean equalsIgnoreTimestamp(Consents consents) {
        if (consents == null) {
            return false;
        }
        if (this == consents) {
            return true;
        }
        Consents consents2 = new Consents(this);
        Consents consents3 = new Consents(consents);
        consents2.removeTimeStamp();
        consents3.removeTimeStamp();
        return consents2.consentsMap.equals(consents3.consentsMap);
    }

    private void removeTimeStamp() {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, this.consentsMap, "metadata", (Map) null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            return;
        }
        mapOptTypedMap.remove("time");
        if (mapOptTypedMap.isEmpty()) {
            this.consentsMap.remove("metadata");
        } else {
            this.consentsMap.put("metadata", mapOptTypedMap);
        }
    }
}
