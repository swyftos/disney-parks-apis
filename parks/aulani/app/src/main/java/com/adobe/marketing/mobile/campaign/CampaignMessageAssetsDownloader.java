package com.adobe.marketing.mobile.campaign;

import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheService;
import com.adobe.marketing.mobile.util.UrlUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class CampaignMessageAssetsDownloader {
    private static final String SELF_TAG = "CampaignMessageAssetsDownloader";
    private File assetDir;
    private final List<String> assetsCollection;
    private final String messageId;
    private final Networking networkService = ServiceProvider.getInstance().getNetworkService();
    private final DeviceInforming deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
    private final CacheService cacheService = ServiceProvider.getInstance().getCacheService();

    CampaignMessageAssetsDownloader(List<String> list, String str) {
        this.assetsCollection = list;
        this.messageId = str;
        createMessageAssetCacheDirectory();
    }

    void downloadAssetCollection() {
        ArrayList<String> arrayList = new ArrayList();
        List<String> list = this.assetsCollection;
        if (list != null && !list.isEmpty()) {
            for (String str : this.assetsCollection) {
                if (assetIsDownloadable(str)) {
                    arrayList.add(str);
                }
            }
        }
        Utils.clearCachedAssetsNotInList(this.assetDir, arrayList);
        for (final String str2 : arrayList) {
            this.networkService.connectAsync(new NetworkRequest(str2, HttpMethod.GET, null, Utils.extractHeadersFromCache(this.cacheService.get(this.assetDir + File.separator + this.messageId, str2)), 5, 5), new NetworkCallback() { // from class: com.adobe.marketing.mobile.campaign.CampaignMessageAssetsDownloader$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    this.f$0.m93x6285f8fd(str2, httpConnecting);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$downloadAssetCollection$0$com-adobe-marketing-mobile-campaign-CampaignMessageAssetsDownloader, reason: not valid java name */
    /* synthetic */ void m93x6285f8fd(String str, HttpConnecting httpConnecting) {
        if (httpConnecting == null) {
            Log.warning("Campaign", SELF_TAG, "downloadAssetCollection - Internet not available. Failed to download asset from URL: %s", str);
            return;
        }
        if (httpConnecting.getResponseCode() == 304) {
            Log.debug("Campaign", SELF_TAG, "downloadAssetCollection - Asset was cached previously: %s", str);
            httpConnecting.close();
        } else if (httpConnecting.getResponseCode() != 200) {
            Log.debug("Campaign", SELF_TAG, "downloadAssetCollection - Failed to download asset from URL: %s", str);
            httpConnecting.close();
        } else {
            cacheAssetData(httpConnecting, str, this.messageId);
            httpConnecting.close();
        }
    }

    private void cacheAssetData(HttpConnecting httpConnecting, String str, String str2) {
        if (!createDirectoryIfNeeded(str2)) {
            Log.debug("Campaign", SELF_TAG, "cacheAssetData - Cannot cache asset for message id %s, failed to create cache directory.", str2);
            return;
        }
        Log.debug("Campaign", SELF_TAG, "cacheAssetData - Caching asset %s for message id %s.", str, str2);
        this.cacheService.set("campaign" + File.separator + "messages" + File.separator + str2, str, new CacheEntry(httpConnecting.getInputStream(), CacheExpiry.never(), Utils.extractMetadataFromResponse(httpConnecting)));
    }

    private boolean assetIsDownloadable(String str) {
        if (UrlUtils.isValidUrl(str)) {
            return str.startsWith("http") || str.startsWith("https");
        }
        return false;
    }

    private void createMessageAssetCacheDirectory() {
        try {
            File file = new File(this.deviceInfoService.getApplicationCacheDir() + File.separator + "aepsdkcache" + File.separator + "campaign" + File.separator + "messages");
            this.assetDir = file;
            if (file.exists() || this.assetDir.mkdirs()) {
                return;
            }
            Log.warning("Campaign", SELF_TAG, "createMessageAssetCacheDirectory - Unable to create directory for caching message assets", new Object[0]);
        } catch (Exception e) {
            Log.warning("Campaign", SELF_TAG, "createMessageAssetCacheDirectory - An unexpected error occurred while managing assets cache directory: \n %s", e);
        }
    }

    private boolean createDirectoryIfNeeded(String str) {
        if (!this.assetDir.exists()) {
            return false;
        }
        File file = new File(this.assetDir + File.separator + str);
        if (file.exists()) {
            return true;
        }
        return file.mkdir();
    }
}
