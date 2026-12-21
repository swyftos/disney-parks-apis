package com.adobe.marketing.mobile.services.caching;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CacheEntry {
    private final InputStream data;
    private final CacheExpiry expiry;
    private final Map<String, String> metadata;

    public CacheEntry(InputStream inputStream, CacheExpiry cacheExpiry, Map<String, String> map) {
        this.data = inputStream;
        this.expiry = cacheExpiry;
        this.metadata = map == null ? new HashMap() : new HashMap(map);
    }

    public InputStream getData() {
        return this.data;
    }

    public CacheExpiry getExpiry() {
        return this.expiry;
    }

    public Map<String, String> getMetadata() {
        return this.metadata;
    }
}
