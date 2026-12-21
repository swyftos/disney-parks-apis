package com.adobe.marketing.mobile.launch.rulesengine.download;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import com.adobe.marketing.mobile.util.UrlUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class RulesLoader {
    private static final int DEFAULT_CONNECTION_TIMEOUT_SECONDS = 10;
    private static final int DEFAULT_READ_TIMEOUT_SECONDS = 10;
    static final String HTTP_HEADER_ETAG = "ETag";
    static final String HTTP_HEADER_IF_MODIFIED_SINCE = "If-Modified-Since";
    static final String HTTP_HEADER_IF_NONE_MATCH = "If-None-Match";
    static final String HTTP_HEADER_LAST_MODIFIED = "Last-Modified";
    private static final String TAG = "RulesLoader";
    private final String cacheName;
    private final RulesZipProcessingHelper rulesZipProcessingHelper;

    public RulesLoader(String str) {
        this(str, new RulesZipProcessingHelper());
    }

    RulesLoader(String str, RulesZipProcessingHelper rulesZipProcessingHelper) {
        if (StringUtils.isNullOrEmpty(str)) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.cacheName = str;
        this.rulesZipProcessingHelper = rulesZipProcessingHelper;
    }

    public void loadFromUrl(final String str, final AdobeCallback<RulesLoadResult> adobeCallback) {
        if (!UrlUtils.isValidUrl(str)) {
            Log.trace(TAG, this.cacheName, "Provided download url: %s is null or empty. ", str);
            adobeCallback.call(new RulesLoadResult(null, RulesLoadResult.Reason.INVALID_SOURCE));
        } else {
            ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(str, HttpMethod.GET, null, extractHeadersFromCache(ServiceProvider.getInstance().getCacheService().get(this.cacheName, str)), 10, 10), new NetworkCallback() { // from class: com.adobe.marketing.mobile.launch.rulesengine.download.RulesLoader$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    RulesLoader.m356$r8$lambda$dqo2wVbZpYoVbxmElS3_NKbVis(this.f$0, str, adobeCallback, httpConnecting);
                }
            });
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-dqo2wVbZpYoVbxmElS3_NKbVis, reason: not valid java name */
    public static /* synthetic */ void m356$r8$lambda$dqo2wVbZpYoVbxmElS3_NKbVis(RulesLoader rulesLoader, String str, AdobeCallback adobeCallback, HttpConnecting httpConnecting) {
        RulesLoadResult rulesLoadResultHandleDownloadResponse = rulesLoader.handleDownloadResponse(str, httpConnecting);
        if (httpConnecting != null) {
            httpConnecting.close();
        }
        adobeCallback.call(rulesLoadResultHandleDownloadResponse);
    }

    public RulesLoadResult loadFromAsset(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            new RulesLoadResult(null, RulesLoadResult.Reason.INVALID_SOURCE);
        }
        InputStream asset = ServiceProvider.getInstance().getDeviceInfoService().getAsset(str);
        if (asset == null) {
            Log.trace(TAG, this.cacheName, "Provided asset: %s is invalid.", str);
            return new RulesLoadResult(null, RulesLoadResult.Reason.INVALID_SOURCE);
        }
        return extractRules(str, asset, new HashMap());
    }

    public RulesLoadResult loadFromCache(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return new RulesLoadResult(null, RulesLoadResult.Reason.INVALID_SOURCE);
        }
        CacheResult cacheResult = ServiceProvider.getInstance().getCacheService().get(this.cacheName, str);
        if (cacheResult == null) {
            return new RulesLoadResult(null, RulesLoadResult.Reason.NO_DATA);
        }
        return new RulesLoadResult(StreamUtils.readAsString(cacheResult.getData()), RulesLoadResult.Reason.SUCCESS);
    }

    public String getCacheName() {
        return this.cacheName;
    }

    private RulesLoadResult handleDownloadResponse(String str, HttpConnecting httpConnecting) {
        if (httpConnecting == null) {
            Log.trace(TAG, this.cacheName, "Received null response.", new Object[0]);
            return new RulesLoadResult(null, RulesLoadResult.Reason.NO_DATA);
        }
        int responseCode = httpConnecting.getResponseCode();
        if (responseCode == 200) {
            return extractRules(str, httpConnecting.getInputStream(), extractMetadataFromResponse(httpConnecting));
        }
        if (responseCode != 304) {
            Log.trace(TAG, this.cacheName, "Received download response: %s", Integer.valueOf(httpConnecting.getResponseCode()));
            return new RulesLoadResult(null, RulesLoadResult.Reason.NO_DATA);
        }
        return new RulesLoadResult(null, RulesLoadResult.Reason.NOT_MODIFIED);
    }

    private RulesLoadResult extractRules(String str, InputStream inputStream, Map<String, String> map) {
        if (inputStream == null) {
            Log.debug(TAG, this.cacheName, "Zip content stream is null", new Object[0]);
            return new RulesLoadResult(null, RulesLoadResult.Reason.NO_DATA);
        }
        if (!this.rulesZipProcessingHelper.createTemporaryRulesDirectory(str)) {
            Log.debug(TAG, this.cacheName, "Cannot access application cache directory to create temp dir.", new Object[0]);
            return new RulesLoadResult(null, RulesLoadResult.Reason.CANNOT_CREATE_TEMP_DIR);
        }
        if (!this.rulesZipProcessingHelper.storeRulesInTemporaryDirectory(str, inputStream)) {
            Log.debug(TAG, this.cacheName, "Cannot read response content into temp dir.", new Object[0]);
            return new RulesLoadResult(null, RulesLoadResult.Reason.CANNOT_STORE_IN_TEMP_DIR);
        }
        String strUnzipRules = this.rulesZipProcessingHelper.unzipRules(str);
        if (strUnzipRules == null) {
            Log.debug(TAG, this.cacheName, "Failed to extract rules response zip into temp dir.", new Object[0]);
            return new RulesLoadResult(null, RulesLoadResult.Reason.ZIP_EXTRACTION_FAILED);
        }
        if (!ServiceProvider.getInstance().getCacheService().set(this.cacheName, str, new CacheEntry(new ByteArrayInputStream(strUnzipRules.getBytes(StandardCharsets.UTF_8)), CacheExpiry.never(), map))) {
            Log.debug(TAG, this.cacheName, "Could not cache rules from source %s", str);
        }
        this.rulesZipProcessingHelper.deleteTemporaryDirectory(str);
        return new RulesLoadResult(strUnzipRules, RulesLoadResult.Reason.SUCCESS);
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
        String responsePropertyValue = httpConnecting.getResponsePropertyValue("ETag");
        if (responsePropertyValue == null) {
            responsePropertyValue = "";
        }
        map.put("ETag", responsePropertyValue);
        return map;
    }

    private Map<String, String> extractHeadersFromCache(CacheResult cacheResult) {
        HashMap map = new HashMap();
        if (cacheResult == null) {
            return map;
        }
        Map<String, String> metadata = cacheResult.getMetadata();
        String str = metadata == null ? "" : metadata.get("ETag");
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
}
