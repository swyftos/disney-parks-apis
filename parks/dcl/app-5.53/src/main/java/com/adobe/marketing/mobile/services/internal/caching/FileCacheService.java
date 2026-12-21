package com.adobe.marketing.mobile.services.internal.caching;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.caching.CacheService;
import java.io.File;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class FileCacheService implements CacheService {
    static final String ROOT_CACHE_DIR_NAME = "aepsdkcache";
    private static final String TAG = "FileCacheService";
    private final CacheFileManager cacheFileManager = new CacheFileManager(ROOT_CACHE_DIR_NAME);

    @Override // com.adobe.marketing.mobile.services.caching.CacheService
    public boolean set(String str, String str2, CacheEntry cacheEntry) {
        if (this.cacheFileManager.createCache(str) == null) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Could not set value for key: [%s] in cache: [%s].Cache creation failed.", new Object[0]);
            return false;
        }
        return this.cacheFileManager.createCacheFile(str, str2, cacheEntry);
    }

    @Override // com.adobe.marketing.mobile.services.caching.CacheService
    public CacheResult get(String str, String str2) {
        File cacheFile = this.cacheFileManager.getCacheFile(str, str2);
        if (cacheFile == null) {
            return null;
        }
        Map<String, String> cacheMetadata = this.cacheFileManager.getCacheMetadata(str, str2);
        if (cacheMetadata == null) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Could not find metadata for key: [%s] in cache: [%s].", new Object[0]);
            remove(str, str2);
            return null;
        }
        CacheExpiry expiryFromEpoch = getExpiryFromEpoch(cacheMetadata.get("expiryInMillis"));
        if (expiryFromEpoch.isExpired()) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Cache entry for key: [%s] in cache: [%s] has expired.", new Object[0]);
            remove(str, str2);
            return null;
        }
        return new FileCacheResult(cacheFile, expiryFromEpoch, cacheMetadata);
    }

    @Override // com.adobe.marketing.mobile.services.caching.CacheService
    public boolean remove(String str, String str2) {
        return this.cacheFileManager.deleteCacheFile(str, str2);
    }

    private CacheExpiry getExpiryFromEpoch(String str) {
        try {
            if (str == null) {
                return CacheExpiry.never();
            }
            return CacheExpiry.at(new Date(Long.parseLong(str)));
        } catch (NumberFormatException unused) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Failed to parse expiry from stored metadata. Marking as expired", new Object[0]);
            return CacheExpiry.at(new Date(0L));
        }
    }
}
