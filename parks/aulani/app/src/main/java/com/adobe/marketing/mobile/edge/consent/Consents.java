package com.adobe.marketing.mobile.edge.consent;

import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import com.disney.wdpro.commons.deeplink.DeepLinkEEC;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, this.consentsMap, "metadata", null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            return null;
        }
        return DataReader.optString(mapOptTypedMap, DeepLinkEEC.TIME, null);
    }

    void setTimestamp(long j) {
        if (isEmpty()) {
            return;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, this.consentsMap, "metadata", null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            mapOptTypedMap = new HashMap();
        }
        mapOptTypedMap.put(DeepLinkEEC.TIME, TimeUtils.getISO8601UTCDateWithMilliseconds(new Date(j)));
        this.consentsMap.put("metadata", mapOptTypedMap);
    }

    boolean isEmpty() {
        return MapUtils.isNullOrEmpty(this.consentsMap);
    }

    String getCollectVal() {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, this.consentsMap, "collect", null);
        if (mapOptTypedMap == null) {
            return null;
        }
        return DataReader.optString(mapOptTypedMap, "val", null);
    }

    void merge(Consents consents) {
        if (consents == null || consents.isEmpty()) {
            return;
        }
        Map<String, Object> mapOptDeepCopy = Utils.optDeepCopy(consents.consentsMap, new HashMap());
        if (isEmpty()) {
            this.consentsMap = mapOptDeepCopy;
        } else {
            this.consentsMap = deepMergeMaps(this.consentsMap, mapOptDeepCopy);
        }
    }

    private Map<String, Object> deepMergeMaps(Map<String, Object> map, Map<String, Object> map2) {
        if (map == null) {
            return map2;
        }
        if (map2 == null) {
            return map;
        }
        HashMap map3 = new HashMap(map);
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Object obj = map3.get(key);
            if ((obj instanceof Map) && (value instanceof Map)) {
                map3.put(key, deepMergeMaps((Map) obj, (Map) value));
            } else {
                map3.put(key, value);
            }
        }
        return map3;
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
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, this.consentsMap, "metadata", null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            return;
        }
        mapOptTypedMap.remove(DeepLinkEEC.TIME);
        if (mapOptTypedMap.isEmpty()) {
            this.consentsMap.remove("metadata");
        } else {
            this.consentsMap.put("metadata", mapOptTypedMap);
        }
    }
}
