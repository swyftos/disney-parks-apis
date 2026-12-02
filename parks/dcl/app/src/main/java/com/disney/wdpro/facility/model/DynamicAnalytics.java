package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Deprecated
public class DynamicAnalytics implements Serializable {
    private String action;
    private Map<String, String> data;
    private String state;

    public DynamicAnalytics() {
    }

    public DynamicAnalytics(String str, String str2, Map<String, String> map) {
        this.state = str;
        this.action = str2;
        this.data = map;
    }

    public String getState() {
        return this.state;
    }

    public String getAction() {
        return this.action;
    }

    public Map<String, String> getData() {
        return this.data;
    }

    public DynamicAnalytics override(DynamicAnalytics dynamicAnalytics) {
        HashMap map = new HashMap();
        Map<String, String> map2 = this.data;
        if (map2 != null) {
            map.putAll(map2);
        }
        Map<String, String> data = dynamicAnalytics.getData();
        if (data != null) {
            map.putAll(data);
        }
        return new DynamicAnalytics(dynamicAnalytics.getState(), dynamicAnalytics.getAction(), map);
    }
}
