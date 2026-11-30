package com.adobe.marketing.mobile.services.caching;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
