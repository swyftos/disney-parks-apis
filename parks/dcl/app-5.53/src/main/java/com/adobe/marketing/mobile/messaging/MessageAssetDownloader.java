package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.internal.util.StringEncoder;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.caching.CacheService;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MessageAssetDownloader {
    private static final String SELF_TAG = "MessageAssetDownloader";
    private File assetDir;
    private final List<String> assetsCollection;
    private final CacheService cacheService = ServiceProvider.getInstance().getCacheService();
    private final String assetCacheLocation = InternalMessagingUtils.getAssetCacheLocation();

    MessageAssetDownloader(List<String> list) {
        this.assetsCollection = list;
        createAssetCacheDirectory();
    }

    void downloadAssetCollection() {
        if (StringUtils.isNullOrEmpty(this.assetCacheLocation)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "downloadAssetCollection - Failed to download assets, the asset cache location is not available.", new Object[0]);
            return;
        }
        List<String> list = this.assetsCollection;
        if (list == null || list.isEmpty()) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "downloadAssetCollection - Empty list of assets provided, will not download any assets.", new Object[0]);
            return;
        }
        File file = this.assetDir;
        if (file != null) {
            clearCachedAssetsNotInList(file, this.assetsCollection);
        }
        for (final String str : this.assetsCollection) {
            ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(str, HttpMethod.GET, null, extractHeadersFromCache(this.cacheService.get(this.assetCacheLocation, str)), 5, 5), new NetworkCallback() { // from class: com.adobe.marketing.mobile.messaging.MessageAssetDownloader$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    MessageAssetDownloader.$r8$lambda$UJfcK40L_nzxwE6gYeW7r3S3r4c(this.f$0, str, httpConnecting);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$UJfcK40L_nzxwE6gYeW7r3S3r4c(MessageAssetDownloader messageAssetDownloader, String str, HttpConnecting httpConnecting) {
        messageAssetDownloader.getClass();
        if (httpConnecting == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "downloadAssetCollection - connection returned from NetworkService was null. Aborting asset download for: %s", str);
            return;
        }
        if (httpConnecting.getResponseCode() == 304) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "downloadAssetCollection - Asset was cached previously: %s", str);
            httpConnecting.close();
        } else if (httpConnecting.getResponseCode() != 200) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "downloadAssetCollection - Failed to download asset from URL: %s", str);
            httpConnecting.close();
        } else {
            messageAssetDownloader.cacheAssetData(httpConnecting, str);
            httpConnecting.close();
        }
    }

    private void clearCachedAssetsNotInList(File file, List<String> list) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                clearCachedAssetsNotInList(file2, list);
            }
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!file.getName().equals(StringEncoder.sha2hash(it.next())) && file.exists()) {
                file.delete();
            }
        }
    }

    private HashMap<String, String> extractMetadataFromResponse(HttpConnecting httpConnecting) {
        String strValueOf;
        HashMap<String, String> map = new HashMap<>();
        Date rFC2822Date = TimeUtils.parseRFC2822Date(httpConnecting.getResponsePropertyValue("Last-Modified"), TimeZone.getTimeZone("GMT"), Locale.US);
        if (rFC2822Date == null) {
            strValueOf = String.valueOf(new Date(0L).getTime());
        } else {
            strValueOf = String.valueOf(rFC2822Date.getTime());
        }
        map.put("Last-Modified", strValueOf);
        String responsePropertyValue = httpConnecting.getResponsePropertyValue(NetworkingConstants.Headers.ETAG);
        if (responsePropertyValue == null) {
            responsePropertyValue = "";
        }
        map.put(NetworkingConstants.Headers.ETAG, responsePropertyValue);
        return map;
    }

    private Map<String, String> extractHeadersFromCache(CacheResult cacheResult) {
        HashMap map = new HashMap();
        if (cacheResult == null) {
            return map;
        }
        Map<String, String> metadata = cacheResult.getMetadata();
        String str = metadata == null ? "" : metadata.get(NetworkingConstants.Headers.ETAG);
        map.put("If-None-Match", str != null ? str : "");
        String str2 = metadata == null ? null : metadata.get("Last-Modified");
        long j = 0;
        if (str2 != null) {
            try {
                j = Long.parseLong(str2);
            } catch (NumberFormatException unused) {
            }
        }
        map.put("If-Modified-Since", TimeUtils.getRFC2822Date(j, TimeZone.getTimeZone("GMT"), Locale.US));
        return map;
    }

    private void cacheAssetData(HttpConnecting httpConnecting, String str) {
        if (StringUtils.isNullOrEmpty(this.assetCacheLocation)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "cacheAssetData - Failed to cache asset from %s, the asset cache location is not available.", str);
            return;
        }
        if (!createAssetCacheDirectory()) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "cacheAssetData - Cannot cache asset, failed to create image cache directory.", new Object[0]);
            return;
        }
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "cacheAssetData - Caching asset %s.", str);
        this.cacheService.set(this.assetCacheLocation, str, new CacheEntry(httpConnecting.getInputStream(), CacheExpiry.never(), extractMetadataFromResponse(httpConnecting)));
    }

    private boolean createAssetCacheDirectory() {
        if (StringUtils.isNullOrEmpty(this.assetCacheLocation)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "createAssetCacheDirectory - Failed to create asset cache directory, the asset cache location is not available.", new Object[0]);
            return false;
        }
        try {
            File file = new File(this.assetCacheLocation);
            this.assetDir = file;
            if (file.exists()) {
                return true;
            }
            return this.assetDir.mkdirs();
        } catch (Exception e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "createAssetCacheDirectory - An unexpected error occurred while managing the image cache directory: \n %s", e.getLocalizedMessage());
            return false;
        }
    }
}
