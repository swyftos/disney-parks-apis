package com.disney.wdpro.midichlorian;

import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CacheSpec {
    private String deafaultRegionSpec;
    private Map<String, String> regionsSpecMap = Maps.newHashMap();

    public CacheSpec(String str) {
        this.deafaultRegionSpec = (String) Preconditions.checkNotNull(str, "deafaultRegionSpec cannot be null");
    }

    public void addCustomRegionSpec(String str, String str2) {
        Preconditions.checkNotNull(str, "The region name cannot be null.");
        Preconditions.checkNotNull(str2, "The spec name cannot be null.");
        this.regionsSpecMap.put(str, str2);
    }

    public void addDefaultSpec(Class<?> cls, String str) {
        Preconditions.checkNotNull(cls, "The cachedType name cannot be null.");
        Preconditions.checkNotNull(str, "The spec name cannot be null.");
        this.regionsSpecMap.put(cls.getSimpleName(), str);
    }

    String getRegionSpec(String str) {
        Preconditions.checkNotNull(str, "The region name cannot be null.");
        return this.regionsSpecMap.containsKey(str) ? this.regionsSpecMap.get(str) : this.deafaultRegionSpec;
    }
}
