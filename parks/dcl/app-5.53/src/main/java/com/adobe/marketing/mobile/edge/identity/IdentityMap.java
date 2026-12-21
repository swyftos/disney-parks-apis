package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class IdentityMap {
    private static final String LOG_SOURCE = "IdentityMap";
    private final Map<String, List<IdentityItem>> identityItems = new HashMap();

    public List<IdentityItem> getIdentityItemsForNamespace(String str) {
        List<IdentityItem> list;
        ArrayList arrayList = new ArrayList();
        if (!StringUtils.isNullOrEmpty(str) && (list = this.identityItems.get(str)) != null) {
            Iterator<IdentityItem> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new IdentityItem(it.next()));
            }
        }
        return arrayList;
    }

    public List<String> getNamespaces() {
        return new ArrayList(this.identityItems.keySet());
    }

    public void addItem(IdentityItem identityItem, String str) {
        addItem(identityItem, str, false);
    }

    public void removeItem(IdentityItem identityItem, String str) {
        if (identityItem == null) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Remove item ignored as must contain a non-null IdentityItem.", new Object[0]);
        } else if (StringUtils.isNullOrEmpty(str)) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Remove item ignored as must contain a non-null/non-empty namespace.", new Object[0]);
        } else {
            removeItemFromMap(identityItem, str);
        }
    }

    public boolean isEmpty() {
        return this.identityItems.isEmpty();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"");
        sb.append("identityMap");
        sb.append("\": {");
        for (Map.Entry<String, List<IdentityItem>> entry : this.identityItems.entrySet()) {
            sb.append("\"");
            sb.append(entry.getKey());
            sb.append("\": [");
            Iterator<IdentityItem> it = entry.getValue().iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(",");
            }
            if (!entry.getValue().isEmpty()) {
                sb.deleteCharAt(sb.length() - 1);
            }
            sb.append("],");
        }
        if (!this.identityItems.isEmpty()) {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("}}");
        return sb.toString();
    }

    void addItem(IdentityItem identityItem, String str, boolean z) {
        if (identityItem == null) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Add item ignored as must contain a non-null IdentityItem.", new Object[0]);
        } else if (StringUtils.isNullOrEmpty(str)) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Add item ignored as must contain a non-null/non-empty namespace.", new Object[0]);
        } else {
            addItemToMap(identityItem, str, z);
        }
    }

    void merge(IdentityMap identityMap) {
        if (identityMap == null) {
            return;
        }
        for (String str : identityMap.identityItems.keySet()) {
            Iterator<IdentityItem> it = identityMap.identityItems.get(str).iterator();
            while (it.hasNext()) {
                addItem(it.next(), str);
            }
        }
    }

    void remove(IdentityMap identityMap) {
        if (identityMap == null) {
            return;
        }
        for (String str : identityMap.identityItems.keySet()) {
            Iterator<IdentityItem> it = identityMap.identityItems.get(str).iterator();
            while (it.hasNext()) {
                removeItem(it.next(), str);
            }
        }
    }

    boolean clearItemsForNamespace(String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : this.identityItems.keySet()) {
            if (str.equalsIgnoreCase(str2)) {
                arrayList.add(str2);
                z = true;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.identityItems.remove((String) it.next());
        }
        return z;
    }

    Map<String, Object> asXDMMap(boolean z) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (String str : this.identityItems.keySet()) {
            ArrayList arrayList = new ArrayList();
            Iterator<IdentityItem> it = this.identityItems.get(str).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toObjectMap());
            }
            map2.put(str, arrayList);
        }
        if (map2.isEmpty() && !z) {
            return map;
        }
        map.put("identityMap", map2);
        return map;
    }

    static IdentityMap fromXDMMap(Map<String, Object> map) {
        Map mapOptTypedMap;
        if (MapUtils.isNullOrEmpty(map) || (mapOptTypedMap = DataReader.optTypedMap(Object.class, map, "identityMap", (Map) null)) == null) {
            return null;
        }
        IdentityMap identityMap = new IdentityMap();
        for (String str : mapOptTypedMap.keySet()) {
            List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, mapOptTypedMap, str, (List) null);
            if (listOptTypedListOfMap != null) {
                Iterator it = listOptTypedListOfMap.iterator();
                while (it.hasNext()) {
                    IdentityItem identityItemFromData = IdentityItem.fromData((Map) it.next());
                    if (identityItemFromData != null) {
                        identityMap.addItemToMap(identityItemFromData, str, false);
                    }
                }
            }
        }
        return identityMap;
    }

    private void addItemToMap(IdentityItem identityItem, String str, boolean z) {
        List<IdentityItem> arrayList;
        if (StringUtils.isNullOrEmpty(identityItem.getId())) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Unable to add IdentityItem to IdentityMap with null or empty identifier value: %s", identityItem);
            return;
        }
        if (this.identityItems.containsKey(str)) {
            arrayList = this.identityItems.get(str);
        } else {
            arrayList = new ArrayList<>();
        }
        int iIndexOf = arrayList.indexOf(identityItem);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, identityItem);
        } else if (z) {
            arrayList.add(0, identityItem);
        } else {
            arrayList.add(identityItem);
        }
        this.identityItems.put(str, arrayList);
    }

    private void removeItemFromMap(IdentityItem identityItem, String str) {
        if (this.identityItems.containsKey(str)) {
            List<IdentityItem> list = this.identityItems.get(str);
            list.remove(identityItem);
            if (list.isEmpty()) {
                this.identityItems.remove(str);
            }
        }
    }
}
