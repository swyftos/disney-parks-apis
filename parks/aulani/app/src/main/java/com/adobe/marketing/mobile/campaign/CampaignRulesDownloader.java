package com.adobe.marketing.mobile.campaign;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.internal.util.StringEncoder;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngine;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.launch.rulesengine.download.RulesLoadResult;
import com.adobe.marketing.mobile.launch.rulesengine.json.JSONRulesParser;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.caching.CacheService;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class CampaignRulesDownloader {
    private static final String SELF_TAG = "CampaignRulesDownloader";
    private static final String TEMP_RULES_DIR = "campaign_temp";
    private final CacheService cacheService;
    private CampaignMessageAssetsDownloader campaignMessageAssetsDownloader;
    private final NamedCollection campaignNamedCollection;
    private final LaunchRulesEngine campaignRulesEngine;
    private final ExtensionApi extensionApi;
    private final Networking networkService = ServiceProvider.getInstance().getNetworkService();

    CampaignRulesDownloader(ExtensionApi extensionApi, LaunchRulesEngine launchRulesEngine, NamedCollection namedCollection, CacheService cacheService) {
        this.extensionApi = extensionApi;
        this.campaignRulesEngine = launchRulesEngine;
        this.campaignNamedCollection = namedCollection;
        this.cacheService = cacheService;
    }

    void loadRulesFromUrl(final String str, String str2) {
        if (this.networkService == null) {
            Log.debug("Campaign", SELF_TAG, "loadRulesFromUrl - Cannot download rules, the network service is unavailable.", new Object[0]);
            return;
        }
        if (StringUtils.isNullOrEmpty(str)) {
            Log.warning("Campaign", SELF_TAG, "loadRulesFromUrl - Cannot download rules, provided url is null or empty. Cached rules will be used if present.", new Object[0]);
            return;
        }
        Map map = new HashMap();
        CacheResult cacheResult = this.cacheService.get("campaign" + File.separator + "campaignRules", "campaign_rules.zip");
        if (cacheResult != null) {
            map = Utils.extractHeadersFromCache(cacheResult);
        }
        Map map2 = map;
        if (!StringUtils.isNullOrEmpty(str2)) {
            map2.put("X-InApp-Auth", str2);
        }
        this.networkService.connectAsync(new NetworkRequest(str, HttpMethod.GET, null, map2, 5, 5), new NetworkCallback() { // from class: com.adobe.marketing.mobile.campaign.CampaignRulesDownloader$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                this.f$0.m94x65236cd2(str, httpConnecting);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadRulesFromUrl$0$com-adobe-marketing-mobile-campaign-CampaignRulesDownloader, reason: not valid java name */
    /* synthetic */ void m94x65236cd2(String str, HttpConnecting httpConnecting) {
        if (httpConnecting == null) {
            Log.warning("Campaign", SELF_TAG, "loadRulesFromUrl - No internet connection. Unable to download rules.", str);
        } else {
            onRulesDownloaded(str, httpConnecting);
        }
    }

    private void onRulesDownloaded(String str, HttpConnecting httpConnecting) {
        int responseCode = httpConnecting.getResponseCode();
        if (responseCode == 200) {
            RulesLoadResult rulesLoadResultExtractRules = extractRules(str, httpConnecting.getInputStream(), Utils.extractMetadataFromResponse(httpConnecting));
            if (rulesLoadResultExtractRules.getReason() == RulesLoadResult.Reason.SUCCESS) {
                updateUrlInNamedCollection(str);
            }
            httpConnecting.close();
            registerRules(rulesLoadResultExtractRules);
            return;
        }
        if (responseCode == 304) {
            Log.trace("Campaign", SELF_TAG, "Rules from %s have not been modified. Will not re-download rules.", str);
            httpConnecting.close();
        } else {
            Log.error("Campaign", SELF_TAG, "Received download response: %s", Integer.valueOf(httpConnecting.getResponseCode()));
            httpConnecting.close();
        }
    }

    void registerRules(RulesLoadResult rulesLoadResult) {
        List<LaunchRule> list;
        if (rulesLoadResult.getData() == null || (list = JSONRulesParser.parse(rulesLoadResult.getData(), this.extensionApi)) == null) {
            return;
        }
        Log.trace("Campaign", SELF_TAG, "Registering %s Campaign rule(s).", Integer.valueOf(list.size()));
        this.campaignRulesEngine.replaceRules(list);
        cacheRemoteAssets(list);
    }

    void cacheRemoteAssets(List<LaunchRule> list) {
        if (list == null || list.isEmpty()) {
            Log.debug("Campaign", SELF_TAG, "cacheRemoteAssets - Cannot load consequences, campaign rules list is null or empty.", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<LaunchRule> it = list.iterator();
        while (it.hasNext()) {
            for (RuleConsequence ruleConsequence : it.next().getConsequenceList()) {
                String type = ruleConsequence.getType();
                Map<String, Object> detail = ruleConsequence.getDetail();
                String strOptString = DataReader.optString(detail, MessagingConstants.ContentCard.UIKeys.TEMPLATE, "");
                if (!StringUtils.isNullOrEmpty(type) && type.equals("iam") && strOptString.equals("fullscreen")) {
                    String id = ruleConsequence.getId();
                    if (StringUtils.isNullOrEmpty(id)) {
                        Log.debug("Campaign", SELF_TAG, "cacheRemoteAssets - Can't download assets, Consequence id is null", new Object[0]);
                    } else {
                        arrayList.add(id);
                        List<String> listCreateAssetUrlList = createAssetUrlList(detail);
                        if (listCreateAssetUrlList == null || listCreateAssetUrlList.isEmpty()) {
                            Log.debug("Campaign", SELF_TAG, "cacheRemoteAssets - Can't download assets, no remote assets found in consequence for message id %s", ruleConsequence.getId());
                            break;
                        } else {
                            CampaignMessageAssetsDownloader campaignMessageAssetsDownloader = new CampaignMessageAssetsDownloader(listCreateAssetUrlList, id);
                            this.campaignMessageAssetsDownloader = campaignMessageAssetsDownloader;
                            campaignMessageAssetsDownloader.downloadAssetCollection();
                        }
                    }
                }
            }
        }
        Utils.clearCachedAssetsNotInList(new File(ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir() + File.separator + "campaign" + File.separator + "messages"), arrayList);
    }

    private RulesLoadResult extractRules(String str, InputStream inputStream, Map<String, String> map) {
        if (inputStream == null) {
            Log.debug("Campaign", "campaign", "Zip content stream is null", new Object[0]);
            return new RulesLoadResult(null, RulesLoadResult.Reason.NO_DATA);
        }
        File temporaryDirectory = getTemporaryDirectory(str);
        if (!temporaryDirectory.exists() && !temporaryDirectory.mkdirs()) {
            Log.debug("Campaign", SELF_TAG, "Cannot access application cache directory to create temp dir.", new Object[0]);
            return new RulesLoadResult(null, RulesLoadResult.Reason.CANNOT_CREATE_TEMP_DIR);
        }
        if (!FileUtils.readInputStreamIntoFile(getZipFileHandle(str), inputStream, false)) {
            Log.debug("Campaign", SELF_TAG, "Couldn't extract zip contents to temp directory.", new Object[0]);
            return new RulesLoadResult(null, RulesLoadResult.Reason.CANNOT_STORE_IN_TEMP_DIR);
        }
        if (!FileUtils.extractFromZip(getZipFileHandle(str), temporaryDirectory.getPath())) {
            Log.debug("Campaign", SELF_TAG, "Failed to extract rules response zip into temp dir.", new Object[0]);
            return new RulesLoadResult(null, RulesLoadResult.Reason.ZIP_EXTRACTION_FAILED);
        }
        if (!cacheExtractedFiles(temporaryDirectory, map)) {
            Log.debug("Campaign", SELF_TAG, "Could not cache rules from source %s", str);
        }
        deleteTemporaryDirectory(str);
        return new RulesLoadResult(StreamUtils.readAsString(this.cacheService.get("campaign" + File.separator + "campaignRules", "rules.json").getData()), RulesLoadResult.Reason.SUCCESS);
    }

    private List<String> createAssetUrlList(Map<String, Object> map) {
        ArrayList arrayList = null;
        if (map == null) {
            return null;
        }
        List list = (List) map.get("remoteAssets");
        if (list != null && !list.isEmpty()) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.addAll((List) it.next());
            }
        }
        return arrayList;
    }

    private File getTemporaryDirectory(String str) {
        return new File(ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir().getPath() + File.separator + TEMP_RULES_DIR + File.separator + StringEncoder.sha2hash(str));
    }

    private File getZipFileHandle(String str) {
        return new File(getTemporaryDirectory(str).getPath() + File.separator + "campaign_rules.zip");
    }

    private void deleteTemporaryDirectory(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return;
        }
        FileUtils.deleteFile(getTemporaryDirectory(str), true);
    }

    private boolean cacheExtractedFiles(File file, Map<String, String> map) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                cacheExtractedFiles(file2, map);
            } else {
                try {
                    String name = file2.getName();
                    Log.trace("Campaign", SELF_TAG, "Caching file (%s)", name);
                    this.cacheService.set("campaign" + File.separator + "campaignRules", name, new CacheEntry(new FileInputStream(file2), CacheExpiry.never(), map));
                } catch (FileNotFoundException unused) {
                    return false;
                }
            }
        }
        return true;
    }

    private void updateUrlInNamedCollection(String str) {
        if (this.campaignNamedCollection == null) {
            Log.trace("Campaign", SELF_TAG, "updateUrlInNamedCollection - Campaign Named Collection is null, cannot store url.", new Object[0]);
        } else if (StringUtils.isNullOrEmpty(str)) {
            Log.trace("Campaign", SELF_TAG, "updateUrlInNamedCollection - Removing remotes URL key in Campaign Named Collection.", new Object[0]);
            this.campaignNamedCollection.remove("CampaignRemoteUrl");
        } else {
            Log.trace("Campaign", SELF_TAG, "updateUrlInNamedCollection - Persisting remotes URL (%s) in Campaign Named Collection.", str);
            this.campaignNamedCollection.setString("CampaignRemoteUrl", str);
        }
    }
}
