package com.disney.wdpro.midichlorian;

import com.google.common.base.p;
import com.google.common.collect.v0;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class CacheSpec {
    private String deafaultRegionSpec;
    private Map<String, String> regionsSpecMap = v0.n();

    public CacheSpec(String str) {
        this.deafaultRegionSpec = (String) p.t(str, "deafaultRegionSpec cannot be null");
    }

    public void addCustomRegionSpec(String str, String str2) {
        p.t(str, "The region name cannot be null.");
        p.t(str2, "The spec name cannot be null.");
        this.regionsSpecMap.put(str, str2);
    }

    public void addDefaultSpec(Class<?> cls, String str) {
        p.t(cls, "The cachedType name cannot be null.");
        p.t(str, "The spec name cannot be null.");
        this.regionsSpecMap.put(cls.getSimpleName(), str);
    }

    String getRegionSpec(String str) {
        p.t(str, "The region name cannot be null.");
        return this.regionsSpecMap.containsKey(str) ? this.regionsSpecMap.get(str) : this.deafaultRegionSpec;
    }
}
