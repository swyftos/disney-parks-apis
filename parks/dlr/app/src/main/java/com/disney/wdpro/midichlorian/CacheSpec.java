package com.disney.wdpro.midichlorian;

import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public class CacheSpec {
    private String deafaultRegionSpec;
    private Map<String, String> regionsSpecMap = q1.t();

    public CacheSpec(String str) {
        this.deafaultRegionSpec = (String) s.t(str, "deafaultRegionSpec cannot be null");
    }

    public void addCustomRegionSpec(String str, String str2) {
        s.t(str, "The region name cannot be null.");
        s.t(str2, "The spec name cannot be null.");
        this.regionsSpecMap.put(str, str2);
    }

    public void addDefaultSpec(Class<?> cls, String str) {
        s.t(cls, "The cachedType name cannot be null.");
        s.t(str, "The spec name cannot be null.");
        this.regionsSpecMap.put(cls.getSimpleName(), str);
    }

    String getRegionSpec(String str) {
        s.t(str, "The region name cannot be null.");
        return this.regionsSpecMap.containsKey(str) ? this.regionsSpecMap.get(str) : this.deafaultRegionSpec;
    }
}
