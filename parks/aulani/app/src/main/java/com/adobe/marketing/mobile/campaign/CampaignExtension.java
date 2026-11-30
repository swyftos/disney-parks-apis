package com.adobe.marketing.mobile.campaign;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.adobe.marketing.mobile.Campaign;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngine;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.launch.rulesengine.download.RulesLoadResult;
import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.DataStoring;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.PersistentHitQueue;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.caching.CacheService;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class CampaignExtension extends Extension {
    private static final String CLICKED_STRING_VALUE = "2";
    private static final String DATA_FOR_MESSAGE_REQUEST_EVENT_NAME = "DataForMessageRequest";
    private static final String INTERNAL_GENERIC_DATA_EVENT_NAME = "InternalGenericDataEvent";
    private static final String VIEWED_STRING_VALUE = "1";
    private final String SELF_TAG;
    private final CacheService cacheService;
    private final PersistentHitQueue campaignPersistentHitQueue;
    private final CampaignRulesDownloader campaignRulesDownloader;
    private final LaunchRulesEngine campaignRulesEngine;
    private final CampaignState campaignState;
    private final DataStoring dataStoreService;
    private final ExtensionApi extensionApi;
    private boolean hasCachedRulesLoaded;
    private boolean hasToDownloadRules;
    private String linkageFields;

    public CampaignExtension(ExtensionApi extensionApi) {
        super(extensionApi);
        this.SELF_TAG = "CampaignExtension";
        this.hasCachedRulesLoaded = false;
        this.hasToDownloadRules = true;
        this.extensionApi = extensionApi;
        this.dataStoreService = ServiceProvider.getInstance().getDataStoreService();
        migrateFromACPCampaign(getNamedCollection());
        LaunchRulesEngine launchRulesEngine = new LaunchRulesEngine("com.adobe.module.campaign.rulesengine", extensionApi);
        this.campaignRulesEngine = launchRulesEngine;
        CacheService cacheService = ServiceProvider.getInstance().getCacheService();
        this.cacheService = cacheService;
        this.campaignRulesDownloader = new CampaignRulesDownloader(extensionApi, launchRulesEngine, getNamedCollection(), cacheService);
        this.campaignPersistentHitQueue = new PersistentHitQueue(ServiceProvider.getInstance().getDataQueueService().getDataQueue("com.adobe.module.campaign"), new CampaignHitProcessor());
        this.campaignState = new CampaignState();
    }

    CampaignExtension(ExtensionApi extensionApi, PersistentHitQueue persistentHitQueue, DataStoring dataStoring, LaunchRulesEngine launchRulesEngine, CampaignState campaignState, CacheService cacheService, CampaignRulesDownloader campaignRulesDownloader) {
        super(extensionApi);
        this.SELF_TAG = "CampaignExtension";
        this.hasCachedRulesLoaded = false;
        this.hasToDownloadRules = true;
        this.extensionApi = extensionApi;
        this.dataStoreService = dataStoring;
        this.campaignRulesEngine = launchRulesEngine;
        this.cacheService = cacheService;
        this.campaignRulesDownloader = campaignRulesDownloader;
        this.campaignPersistentHitQueue = persistentHitQueue;
        this.campaignState = campaignState;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.module.campaign";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Campaign";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return Campaign.extensionVersion();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        Log.debug("Campaign", "CampaignExtension", "Registered Campaign extension - version %s", getVersion());
        getApi().registerEventListener(EventType.CAMPAIGN, EventSource.REQUEST_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.campaign.CampaignExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleLinkageFieldsEvent(event);
            }
        });
        getApi().registerEventListener(EventType.CAMPAIGN, EventSource.REQUEST_RESET, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.campaign.CampaignExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleLinkageFieldsEvent(event);
            }
        });
        getApi().registerEventListener(EventType.CONFIGURATION, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.campaign.CampaignExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processConfigurationResponse(event);
            }
        });
        getApi().registerEventListener(EventType.GENERIC_DATA, EventSource.OS, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.campaign.CampaignExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processMessageInformation(event);
            }
        });
        getApi().registerEventListener(EventType.LIFECYCLE, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.campaign.CampaignExtension$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processLifecycleUpdate(event);
            }
        });
        getApi().registerEventListener(EventType.WILDCARD, EventSource.WILDCARD, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.campaign.CampaignExtension$$ExternalSyntheticLambda4
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleWildcardEvents(event);
            }
        });
        getApi().registerEventListener(EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.campaign.CampaignExtension$$ExternalSyntheticLambda5
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRuleEngineResponseEvents(event);
            }
        });
        FileUtils.deleteDatabaseFromCacheDir("ADBMobileCampaign.sqlite");
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        if (DataReader.optString(event.getEventData(), "stateowner", "").equals("com.adobe.module.identity")) {
            setCampaignState(event);
            if (this.hasToDownloadRules && this.campaignState.canDownloadRulesWithCurrentState()) {
                this.hasToDownloadRules = false;
                triggerRulesDownload();
            }
        }
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        SharedStateResult sharedState2 = getApi().getSharedState("com.adobe.module.identity", event, false, SharedStateResolution.ANY);
        return sharedState != null && sharedState.getStatus() == SharedStateStatus.SET && sharedState2 != null && sharedState2.getStatus() == SharedStateStatus.SET;
    }

    void handleWildcardEvents(Event event) {
        this.campaignRulesEngine.processEvent(event);
    }

    void handleRuleEngineResponseEvents(Event event) {
        if (Utils.isInAppMessageEvent(event)) {
            Map mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "triggeredconsequence", null);
            if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
                Log.trace("Campaign", "CampaignExtension", "handleRulesResponseEvents - null or empty consequences found. Will not handle rules response event.", new Object[0]);
                return;
            }
            String strOptString = DataReader.optString(mapOptTypedMap, "id", "");
            String strOptString2 = DataReader.optString(mapOptTypedMap, "type", "");
            Map mapOptTypedMap2 = DataReader.optTypedMap(Object.class, mapOptTypedMap, "detail", null);
            if (MapUtils.isNullOrEmpty(mapOptTypedMap2)) {
                Log.trace("Campaign", "CampaignExtension", "handleRulesResponseEvents - null or empty consequence details found. Will not handle rules response event.", new Object[0]);
                return;
            }
            try {
                CampaignMessage campaignMessageCreateMessageObject = CampaignMessage.createMessageObject(this, new RuleConsequence(strOptString, strOptString2, mapOptTypedMap2));
                if (campaignMessageCreateMessageObject == null) {
                    Log.error("Campaign", "CampaignExtension", "handleRulesResponseEvents -  Campaign message creation failed.", new Object[0]);
                } else {
                    campaignMessageCreateMessageObject.showMessage();
                }
            } catch (CampaignMessageRequiredFieldMissingException e) {
                Log.error("Campaign", "CampaignExtension", "handleRulesResponseEvents -  Error reading message definition: \n %s", e);
            }
        }
    }

    void setCampaignState(Event event) {
        this.campaignState.setState(getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.LAST_SET), getApi().getSharedState("com.adobe.module.identity", event, false, SharedStateResolution.LAST_SET));
    }

    void processConfigurationResponse(Event event) {
        CacheResult cacheResult;
        if (event == null) {
            Log.debug("Campaign", "CampaignExtension", "processConfigurationResponse - Unable to process event, event received is null.", new Object[0]);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || eventData.isEmpty()) {
            Log.debug("Campaign", "CampaignExtension", "processConfigurationResponse - Configuration response event is null", new Object[0]);
            return;
        }
        setCampaignState(event);
        if (!this.hasCachedRulesLoaded && this.cacheService.get("campaign" + File.separator + "campaignRules", "campaign_rules.zip") != null && (cacheResult = this.cacheService.get("campaign" + File.separator + "campaignRules", "rules.json")) != null) {
            this.campaignRulesDownloader.registerRules(new RulesLoadResult(StreamUtils.readAsString(cacheResult.getData()), RulesLoadResult.Reason.SUCCESS));
            this.hasCachedRulesLoaded = true;
        }
        MobilePrivacyStatus mobilePrivacyStatus = this.campaignState.getMobilePrivacyStatus();
        this.campaignPersistentHitQueue.handlePrivacyChange(mobilePrivacyStatus);
        if (mobilePrivacyStatus.equals(MobilePrivacyStatus.OPT_OUT)) {
            processPrivacyOptOut();
            return;
        }
        if (!this.hasToDownloadRules || !this.campaignState.canDownloadRulesWithCurrentState()) {
            Log.debug("Campaign", "CampaignExtension", "processConfigurationResponse -  Campaign extension is not configured to download campaign rules.", new Object[0]);
            this.hasToDownloadRules = true;
        } else {
            this.hasToDownloadRules = false;
            triggerRulesDownload();
        }
    }

    void processPrivacyOptOut() {
        Log.trace("Campaign", "CampaignExtension", "processPrivacyOptOut -  Clearing out cached data.", new Object[0]);
        this.linkageFields = "";
        this.campaignRulesEngine.replaceRules(null);
        clearRulesCacheDirectory();
        clearCampaignNamedCollection();
    }

    void processMessageInformation(Event event) {
        if (!this.campaignState.canSendTrackInfoWithCurrentState()) {
            Log.debug("Campaign", "CampaignExtension", "processMessageInformation -  Campaign extension is not configured to send message track request.", new Object[0]);
            return;
        }
        if (event == null) {
            Log.debug("Campaign", "CampaignExtension", "processMessageInformation - Unable to process event, event received is null.", new Object[0]);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || eventData.isEmpty()) {
            Log.debug("Campaign", "CampaignExtension", "processMessageInformation -  Cannot send message track request, eventData is null.", new Object[0]);
            return;
        }
        String strOptString = DataReader.optString(eventData, "broadlogId", "");
        String strOptString2 = DataReader.optString(eventData, "deliveryId", "");
        String strOptString3 = DataReader.optString(eventData, "action", "");
        if (StringUtils.isNullOrEmpty(strOptString) || StringUtils.isNullOrEmpty(strOptString2) || StringUtils.isNullOrEmpty(strOptString3)) {
            Log.debug("Campaign", "CampaignExtension", "processMessageInformation -  Cannot send message track request, %s %s %s null or empty.", StringUtils.isNullOrEmpty(strOptString) ? "broadlogId" : "", StringUtils.isNullOrEmpty(strOptString2) ? "deliveryId" : "", StringUtils.isNullOrEmpty(strOptString3) ? "action" : "");
        } else {
            dispatchMessageEvent(strOptString3, strOptString2);
            processRequest(buildTrackingUrl(this.campaignState.getCampaignServer(), strOptString, strOptString2, strOptString3, this.campaignState.getExperienceCloudId()), "", this.campaignState, event);
        }
    }

    void dispatchMessageEvent(String str, String str2) {
        String str3;
        if ("2".equals(str)) {
            str3 = "a.message.clicked";
        } else {
            str3 = "1".equals(str) ? "a.message.viewed" : null;
        }
        if (str3 == null) {
            Log.trace("Campaign", "CampaignExtension", "dispatchMessageEvent -  Action received is other than viewed or clicked, so cannot dispatch Campaign response. ", new Object[0]);
            return;
        }
        HashMap map = new HashMap(2);
        map.put("a.message.id", String.valueOf(Integer.parseInt(str2, 16)));
        map.put(str3, String.valueOf(1));
        dispatchMessageInteraction(map);
    }

    void processLifecycleUpdate(Event event) {
        if (event == null) {
            Log.debug("Campaign", "CampaignExtension", "processLifecycleUpdate - Unable to process event, event received is null.", new Object[0]);
        } else if (!this.campaignState.canRegisterWithCurrentState()) {
            Log.debug("Campaign", "CampaignExtension", "processLifecycleUpdate -  Campaign extension is not configured to send registration request.", new Object[0]);
        } else {
            processRequest(buildRegistrationUrl(this.campaignState.getCampaignServer(), this.campaignState.getCampaignPkey(), this.campaignState.getExperienceCloudId()), buildRegistrationPayload("gcm", this.campaignState.getExperienceCloudId(), new HashMap()), this.campaignState, event);
        }
    }

    void triggerRulesDownload() {
        this.campaignRulesDownloader.loadRulesFromUrl(String.format("https://%s/%s/%s/%s/rules.zip", this.campaignState.getCampaignMcias(), this.campaignState.getCampaignServer(), this.campaignState.getPropertyId(), this.campaignState.getExperienceCloudId()), getLinkageFields());
    }

    void handleLinkageFieldsEvent(Event event) {
        if (event == null) {
            Log.debug("Campaign", "CampaignExtension", "handleLinkageFieldsEvent - Unable to process event, event received is null.", new Object[0]);
            return;
        }
        if (event.getSource().equals(EventSource.REQUEST_RESET)) {
            Log.debug("Campaign", "CampaignExtension", "handleLinkageFieldsEvent - Resetting linkage fields.", new Object[0]);
            handleResetLinkageFields();
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || eventData.isEmpty()) {
            Log.debug("Campaign", "CampaignExtension", "handleLinkageFieldsEvent - Ignoring event with null or empty EventData.", new Object[0]);
            return;
        }
        Map<String, String> mapOptStringMap = DataReader.optStringMap(eventData, "linkagefields", null);
        if (mapOptStringMap == null || mapOptStringMap.isEmpty()) {
            Log.debug("Campaign", "CampaignExtension", "handleLinkageFieldsEvent - Unable to set linkage fields, received linkage fields are null or empty.", new Object[0]);
            return;
        }
        JSONObject jSONObject = new JSONObject(mapOptStringMap);
        String string = !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        if (StringUtils.isNullOrEmpty(string)) {
            Log.debug("Campaign", "CampaignExtension", "handleLinkageFieldsEvent -  Cannot set linkage fields, linkageFields JSON string is null or empty.", new Object[0]);
            return;
        }
        String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
        this.linkageFields = strEncodeToString;
        if (StringUtils.isNullOrEmpty(strEncodeToString)) {
            Log.debug("Campaign", "CampaignExtension", "handleLinkageFieldsEvent -  Cannot set linkage fields, base64 encoded linkage fields string is empty.", new Object[0]);
        } else if (!this.campaignState.canDownloadRulesWithCurrentState()) {
            Log.debug("Campaign", "CampaignExtension", "handleLinkageFieldsEvent -  Campaign extension is not configured to download campaign rules.", new Object[0]);
        } else {
            clearRulesCacheDirectory();
            triggerRulesDownload();
        }
    }

    void clearRulesCacheDirectory() {
        Utils.cleanDirectory(new File(ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir() + File.separator + "aepsdkcache" + File.separator + "campaign" + File.separator + "campaignRules"));
    }

    void dispatchMessageInteraction(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            Log.debug("Campaign", "CampaignExtension", "dispatchMessageInteraction -  Cannot dispatch Campaign response event, message interaction data is null or empty.", new Object[0]);
        } else {
            this.extensionApi.dispatch(new Event.Builder(DATA_FOR_MESSAGE_REQUEST_EVENT_NAME, EventType.CAMPAIGN, EventSource.RESPONSE_CONTENT).setEventData(map).build());
        }
    }

    void dispatchMessageInfo(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("broadlogId", str);
        map.put("deliveryId", str2);
        map.put("action", str3);
        this.extensionApi.dispatch(new Event.Builder(INTERNAL_GENERIC_DATA_EVENT_NAME, EventType.GENERIC_DATA, EventSource.OS).setEventData(map).build());
    }

    String getLinkageFields() {
        return this.linkageFields;
    }

    private void handleResetLinkageFields() {
        this.linkageFields = "";
        this.campaignRulesEngine.replaceRules(new ArrayList());
        clearRulesCacheDirectory();
        triggerRulesDownload();
    }

    private NamedCollection getNamedCollection() {
        return this.dataStoreService.getNamedCollection("CampaignCollection");
    }

    private void migrateFromACPCampaign(NamedCollection namedCollection) {
        if (namedCollection == null) {
            Log.trace("Campaign", "CampaignExtension", "migrateFromACPCampaign - Will not perform migration, provided datastore is null.", new Object[0]);
            return;
        }
        Context applicationContext = MobileCore.getApplication().getApplicationContext();
        SharedPreferences sharedPreferences = applicationContext != null ? applicationContext.getSharedPreferences("CampaignDataStore", 0) : null;
        if (sharedPreferences == null) {
            Log.trace("Campaign", "CampaignExtension", "migrateFromACPCampaign - Will not perform migration, shared preferences are null.", new Object[0]);
            return;
        }
        if (sharedPreferences.getAll().isEmpty()) {
            Log.trace("Campaign", "CampaignExtension", "migrateFromACPCampaign - Will not perform migration, existing shared preferences not found.", new Object[0]);
            return;
        }
        Log.trace("Campaign", "CampaignExtension", "migrateFromACPCampaign - Campaign preferences found, migrating existing shared preferences.", new Object[0]);
        namedCollection.setString("ExperienceCloudId", sharedPreferences.getString("ExperienceCloudId", ""));
        namedCollection.setString("CampaignRemoteUrl", sharedPreferences.getString("CampaignRemoteUrl", ""));
        namedCollection.setLong("CampaignRegistrationTimestamp", sharedPreferences.getLong("CampaignRegistrationTimestamp", -1L));
        File file = new File(ServiceProvider.getInstance().getDeviceInfoService().getApplicationBaseDir().getPath() + File.separator + "shared_prefs" + File.separator + "CampaignDataStore.xml");
        if (file.exists()) {
            Log.trace("Campaign", "CampaignExtension", "migrateFromACPCampaign - Deleting migrated shared preferences file (%s).", file.getName());
            FileUtils.deleteFile(file, false);
        }
    }

    private void updateEcidInNamedCollection(String str) {
        NamedCollection namedCollection = getNamedCollection();
        if (namedCollection == null) {
            Log.trace("Campaign", "CampaignExtension", "updateEcidInNamedCollection - Campaign Named Collection is null, cannot store ecid.", new Object[0]);
        } else if (StringUtils.isNullOrEmpty(str)) {
            Log.trace("Campaign", "CampaignExtension", "updateEcidInNamedCollection -  Removing experience cloud id key in Campaign Named Collection.", new Object[0]);
            namedCollection.remove("ExperienceCloudId");
        } else {
            Log.trace("Campaign", "CampaignExtension", "updateEcidInNamedCollection -  Persisting experience cloud id (%s) in Campaign Named Collection.", str);
            namedCollection.setString("ExperienceCloudId", str);
        }
    }

    private void processRequest(String str, String str2, CampaignState campaignState, Event event) {
        if (StringUtils.isNullOrEmpty(str2) || shouldSendRegistrationRequest(campaignState, event.getTimestamp())) {
            DataEntity dataEntity = new DataEntity(new CampaignHit(str, str2, campaignState.getCampaignTimeout()).toString());
            Log.debug("Campaign", "CampaignExtension", "processRequest - Campaign Request Queued with url (%s) and body (%s)", str, str2);
            this.campaignPersistentHitQueue.queue(dataEntity);
        }
    }

    private void clearCampaignNamedCollection() {
        NamedCollection namedCollection = getNamedCollection();
        if (namedCollection == null) {
            Log.debug("Campaign", "CampaignExtension", "clearCampaignNamedCollection -  Campaign Named Collection is not available to be cleared.", new Object[0]);
        } else {
            namedCollection.removeAll();
        }
    }

    private String buildTrackingUrl(String str, String str2, String str3, String str4, String str5) {
        return String.format("https://%s/r/?id=%s,%s,%s&mcId=%s", str, str2, str3, str4, str5);
    }

    private String buildRegistrationUrl(String str, String str2, String str3) {
        return String.format("https://%s/rest/head/mobileAppV5/%s/subscriptions/%s", str, str2, str3);
    }

    private String buildRegistrationPayload(String str, String str2, Map<String, String> map) {
        HashMap map2 = new HashMap(map);
        map2.put("pushPlatform", str);
        map2.put("marketingCloudId", str2);
        JSONObject jSONObject = new JSONObject(map2);
        return !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
    }

    private boolean shouldSendRegistrationRequest(CampaignState campaignState, long j) {
        if (campaignState.getCampaignRegistrationPaused()) {
            Log.debug("Campaign", "CampaignExtension", "shouldSendRegistrationRequest -  Registration requests are paused.", new Object[0]);
            return false;
        }
        NamedCollection namedCollection = getNamedCollection();
        String string = namedCollection.getString("ExperienceCloudId", "");
        String experienceCloudId = campaignState.getExperienceCloudId();
        long j2 = namedCollection.getLong("CampaignRegistrationTimestamp", -1L);
        int campaignRegistrationDelay = campaignState.getCampaignRegistrationDelay();
        long millis = TimeUnit.DAYS.toMillis(campaignRegistrationDelay);
        if (!string.equals(experienceCloudId)) {
            Log.debug("Campaign", "CampaignExtension", "shouldSendRegistrationRequest - The current ecid (%s) is new, sending the registration request.", experienceCloudId);
            updateEcidInNamedCollection(experienceCloudId);
            return true;
        }
        if (j - j2 >= millis) {
            Log.debug("Campaign", "CampaignExtension", "shouldSendRegistrationRequest -  Registration delay of (%d) days has elapsed. Sending the Campaign registration request.", Integer.valueOf(campaignRegistrationDelay));
            return true;
        }
        Log.debug("Campaign", "CampaignExtension", "shouldSendRegistrationRequest - The registration request will not be sent because the registration delay of (%d) days has not elapsed.", Integer.valueOf(campaignRegistrationDelay));
        return false;
    }
}
