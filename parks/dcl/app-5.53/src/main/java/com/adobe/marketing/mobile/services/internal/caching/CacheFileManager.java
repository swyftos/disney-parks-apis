package com.adobe.marketing.mobile.services.internal.caching;

import com.adobe.marketing.mobile.internal.util.FileUtils;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.util.StringEncoder;
import com.adobe.marketing.mobile.util.StringUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class CacheFileManager {
    static final String CACHE_METADATA_FILE_EXT = "_metadata.txt";
    private static final String TAG = "CacheFileManager";
    private final String rootCacheDirName;

    CacheFileManager(String str) {
        this.rootCacheDirName = str;
    }

    File createCache(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return null;
        }
        File applicationCacheDir = ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir();
        if (!FileUtils.isWritableDirectory(applicationCacheDir)) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "App cache directory is not writable.", new Object[0]);
            return null;
        }
        File file = new File(applicationCacheDir, this.rootCacheDirName + File.separator + str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        Log.debug(ServiceConstants.LOG_TAG, TAG, "Cannot create cache bucket.", new Object[0]);
        return null;
    }

    File getCacheFile(String str, String str2) {
        String cacheLocation = getCacheLocation(str, str2);
        if (cacheLocation == null) {
            return null;
        }
        File file = new File(cacheLocation);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    Map<String, String> getCacheMetadata(String str, String str2) {
        if (!canProcess(str, str2)) {
            return null;
        }
        String metadataLocation = getMetadataLocation(str, str2);
        if (metadataLocation == null) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Metadata location forcache name: [%s], cache key [%s] is null.", str, str2);
            return null;
        }
        String asString = FileUtils.readAsString(new File(metadataLocation));
        if (asString == null) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Metadata stored forcache name: [%s], cache key [%s] is null.", str, str2);
            return null;
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(new JSONTokener(asString));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (JSONException e) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Cannot create cache metadata forcache name: [%s], cache key: [%s] due to %s", str, str2, e.getMessage());
            return null;
        }
    }

    boolean createCacheFile(String str, String str2, CacheEntry cacheEntry) {
        if (!canProcess(str, str2)) {
            return false;
        }
        String cacheLocation = getCacheLocation(str, str2);
        if (cacheLocation == null) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Entry location for cache name: [%s], cache key [%s] is null.", str, str2);
            return false;
        }
        if (!FileUtils.readInputStreamIntoFile(new File(cacheLocation), cacheEntry.getData(), false)) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Failed to save cache file for cache name: [%s], cache key [%s].", str, str2);
            return false;
        }
        if (createCacheMetadataFile(cacheEntry, cacheLocation, getMetadataLocation(str, str2))) {
            return true;
        }
        Log.debug(ServiceConstants.LOG_TAG, TAG, "Failed to save metadata forcache name: [%s], cache key [%s].", str, str2);
        FileUtils.deleteFile(new File(cacheLocation), true);
        return false;
    }

    private boolean createCacheMetadataFile(CacheEntry cacheEntry, String str, String str2) {
        if (cacheEntry != null && !StringUtils.isNullOrEmpty(str2)) {
            HashMap map = new HashMap();
            map.put("pathToFile", str);
            Date expiration = cacheEntry.getExpiry().getExpiration();
            if (expiration != null) {
                map.put("expiryInMillis", String.valueOf(expiration.getTime()));
            }
            if (cacheEntry.getMetadata() != null) {
                map.putAll(cacheEntry.getMetadata());
            }
            try {
                return FileUtils.readInputStreamIntoFile(new File(str2), new ByteArrayInputStream(JSONObjectInstrumentation.toString(new JSONObject(map)).getBytes(StandardCharsets.UTF_8)), false);
            } catch (Exception e) {
                Log.debug(ServiceConstants.LOG_TAG, TAG, "Cannot create cache metadata %s", e);
            }
        }
        return false;
    }

    boolean deleteCacheFile(String str, String str2) {
        if (!canProcess(str, str2)) {
            return false;
        }
        File cacheFile = getCacheFile(str, str2);
        if (cacheFile == null) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Cannot delete cache file. No file to delete.", new Object[0]);
            return true;
        }
        if (!FileUtils.deleteFile(cacheFile, true)) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Failed to delete cache file for cache name [%s], key: [%s]", str, str2);
            return false;
        }
        String metadataLocation = getMetadataLocation(str, str2);
        if (metadataLocation != null) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "Failed to delete cache metadata file for cache name [%s], key: [%s]", str, str2);
            FileUtils.deleteFile(new File(metadataLocation), true);
        }
        return true;
    }

    String getCacheLocation(String str, String str2) {
        if (!canProcess(str, str2)) {
            return null;
        }
        String strSha2hash = StringEncoder.sha2hash(str2);
        StringBuilder sb = new StringBuilder();
        sb.append(ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir().getPath());
        String str3 = File.separator;
        sb.append(str3);
        sb.append(this.rootCacheDirName);
        sb.append(str3);
        sb.append(str);
        sb.append(str3);
        sb.append(strSha2hash);
        return sb.toString();
    }

    String getMetadataLocation(String str, String str2) {
        if (!canProcess(str, str2)) {
            return null;
        }
        return getCacheLocation(str, str2) + CACHE_METADATA_FILE_EXT;
    }

    private boolean canProcess(String str, String str2) {
        return (StringUtils.isNullOrEmpty(str) || StringUtils.isNullOrEmpty(str2)) ? false : true;
    }
}
