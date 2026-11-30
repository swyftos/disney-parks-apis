package com.disney.wdpro.midichlorian;

import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CacheSpec {
    private String deafaultRegionSpec;
    private Map<String, String> regionsSpecMap = Maps.newHashMap();

    public CacheSpec(String str) {
        this.deafaultRegionSpec = (String) Preconditions.checkNotNull(str, "deafaultRegionSpec cannot be null");
    }

    String getRegionSpec(String str) {
        Preconditions.checkNotNull(str, "The region name cannot be null.");
        return this.regionsSpecMap.containsKey(str) ? this.regionsSpecMap.get(str) : this.deafaultRegionSpec;
    }
}
