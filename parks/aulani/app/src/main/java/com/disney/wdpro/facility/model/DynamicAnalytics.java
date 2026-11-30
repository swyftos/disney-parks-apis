package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    @Nullable
    public String getState() {
        return this.state;
    }

    @Nullable
    public String getAction() {
        return this.action;
    }

    @Nullable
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
