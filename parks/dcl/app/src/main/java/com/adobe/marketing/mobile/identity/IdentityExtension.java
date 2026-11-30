package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.Identity;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.VisitorID;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.adobe.marketing.mobile.internal.util.VisitorIDSerializer;
import com.adobe.marketing.mobile.services.HitQueuing;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.PersistentHitQueue;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.SQLiteUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import com.adobe.marketing.mobile.util.URLBuilder;
import com.adobe.marketing.mobile.util.UrlUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.jivesoftware.smackx.json.packet.JsonPacketExtension;

/* JADX INFO: loaded from: classes2.dex */
public final class IdentityExtension extends Extension {
    private static final String LOG_SOURCE = "IdentityExtension";
    private static final Object pushEnabledMutex = new Object();
    private String advertisingIdentifier;
    private String blob;
    private List<VisitorID> customerIds;
    private boolean didCreateInitialSharedState;
    private boolean hasSynced;
    private HitQueuing hitQueue;
    private long lastSync;
    ConfigurationSharedStateIdentity latestValidConfig;
    private String locationHint;
    private String mid;
    private final NamedCollection namedCollection;
    private MobilePrivacyStatus privacyStatus;
    private String pushIdentifier;
    private long ttl;

    IdentityExtension(ExtensionApi extensionApi) {
        this(extensionApi, ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.Identity.DATASTORE_NAME), null);
    }

    IdentityExtension(ExtensionApi extensionApi, NamedCollection namedCollection, HitQueuing hitQueuing) {
        super(extensionApi);
        this.privacyStatus = IdentityConstants.Defaults.DEFAULT_MOBILE_PRIVACY;
        this.hasSynced = false;
        this.didCreateInitialSharedState = false;
        this.namedCollection = namedCollection;
        this.hitQueue = hitQueuing;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.module.identity";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Identity";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return Identity.extensionVersion();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        getApi().registerEventListener(EventType.IDENTITY, EventSource.REQUEST_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.IdentityExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processIdentityRequest(event);
            }
        });
        getApi().registerEventListener(EventType.GENERIC_IDENTITY, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.IdentityExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processIdentityRequest(event);
            }
        });
        getApi().registerEventListener(EventType.GENERIC_IDENTITY, EventSource.REQUEST_RESET, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.IdentityExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleIdentityRequestReset(event);
            }
        });
        getApi().registerEventListener(EventType.IDENTITY, EventSource.RESPONSE_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.IdentityExtension$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleIdentityResponseIdentityForSharedState(event);
            }
        });
        getApi().registerEventListener(EventType.ANALYTICS, EventSource.RESPONSE_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.IdentityExtension$$ExternalSyntheticLambda4
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleAnalyticsResponseIdentity(event);
            }
        });
        getApi().registerEventListener(EventType.AUDIENCEMANAGER, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.IdentityExtension$$ExternalSyntheticLambda5
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processAudienceResponse(event);
            }
        });
        getApi().registerEventListener(EventType.CONFIGURATION, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.IdentityExtension$$ExternalSyntheticLambda6
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleConfiguration(event);
            }
        });
        boot();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onUnregistered() {
        this.hitQueue.close();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        SharedStateResult sharedState;
        if (!forceSyncIdentifiers(event)) {
            return false;
        }
        if (event.getType().equals(EventType.IDENTITY) && event.getSource().equals(EventSource.REQUEST_IDENTITY) && (event.getEventData() == null || event.getEventData().isEmpty())) {
            return true;
        }
        if (isSyncEvent(event) || EventType.GENERIC_IDENTITY.equals(event.getType())) {
            SharedStateResult sharedState2 = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.LAST_SET);
            if (sharedState2 == null || sharedState2.getStatus() != SharedStateStatus.SET) {
                Log.trace("Identity", LOG_SOURCE, "Waiting for the Configuration shared state to be set before processing [event: %s].", event.getName());
                return false;
            }
            return readyForSyncIdentifiers(sharedState2.getValue());
        }
        if ((isAppendUrlEvent(event) || isGetUrlVarsEvent(event)) && (sharedState = getApi().getSharedState("com.adobe.module.analytics", event, false, SharedStateResolution.LAST_SET)) != null && sharedState.getStatus() != SharedStateStatus.SET) {
            Log.trace("Identity", LOG_SOURCE, "Waiting for the Analytics shared state to be set before processing [event: %s].", event.getName());
            return false;
        }
        if (hasValidSharedState("com.adobe.module.configuration", event)) {
            return true;
        }
        Log.trace("Identity", LOG_SOURCE, "Waiting for the Configuration shared state to get required configuration fields before processing [event: %s].", event.getName());
        return false;
    }

    boolean readyForSyncIdentifiers(Map<String, Object> map) {
        updateLatestValidConfiguration(map);
        ConfigurationSharedStateIdentity configurationSharedStateIdentity = this.latestValidConfig;
        if (configurationSharedStateIdentity != null && !StringUtils.isNullOrEmpty(configurationSharedStateIdentity.getOrgID())) {
            return true;
        }
        Log.debug("Identity", LOG_SOURCE, "Cannot sync identifiers, waiting for configuration with valid 'experienceCloud.org' value.", new Object[0]);
        return false;
    }

    boolean forceSyncIdentifiers(Event event) {
        if (this.hasSynced) {
            return true;
        }
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", null, false, SharedStateResolution.LAST_SET);
        if (sharedState == null || sharedState.getStatus() != SharedStateStatus.SET) {
            Log.trace("Identity", LOG_SOURCE, "Waiting for Configuration shared state before processing event [name: %s, id: %s]", event.getName(), event.getUniqueIdentifier());
            return false;
        }
        if (!readyForSyncIdentifiers(sharedState.getValue())) {
            return false;
        }
        loadPrivacyStatusFromConfigurationState(sharedState.getValue());
        this.hitQueue.handlePrivacyChange(this.privacyStatus);
        boolean z = handleSyncIdentifiers(event, true) || MobilePrivacyStatus.OPT_OUT.equals(this.privacyStatus);
        this.hasSynced = z;
        if (z && !this.didCreateInitialSharedState) {
            getApi().createSharedState(packageEventData(), event);
            this.didCreateInitialSharedState = true;
        }
        return this.hasSynced;
    }

    private boolean hasValidSharedState(String str, Event event) {
        SharedStateResult sharedState = getApi().getSharedState(str, event, false, SharedStateResolution.LAST_SET);
        if (sharedState == null || sharedState.getStatus() != SharedStateStatus.SET) {
            return false;
        }
        return !MapUtils.isNullOrEmpty(sharedState.getValue());
    }

    private void boot() {
        loadVariablesFromPersistentData();
        deleteDeprecatedV5HitDatabase();
        initializeHitQueueDatabase();
        if (StringUtils.isNullOrEmpty(this.mid)) {
            return;
        }
        getApi().createSharedState(packageEventData(), null);
        this.didCreateInitialSharedState = true;
    }

    private void deleteDeprecatedV5HitDatabase() {
        SQLiteUtils.deleteDBFromCacheDir("ADBMobileIdentity.sqlite");
    }

    private void initializeHitQueueDatabase() {
        if (this.hitQueue == null) {
            this.hitQueue = new PersistentHitQueue(ServiceProvider.getInstance().getDataQueueService().getDataQueue("com.adobe.module.identity"), new IdentityHitsProcessing(this));
        }
    }

    void handleConfiguration(Event event) {
        Map<String, Object> eventData;
        if (event == null || (eventData = event.getEventData()) == null) {
            return;
        }
        updateLatestValidConfiguration(eventData);
        MobilePrivacyStatus mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(DataReader.optString(eventData, "global.privacy", IdentityConstants.Defaults.DEFAULT_MOBILE_PRIVACY.getValue()));
        this.hitQueue.handlePrivacyChange(mobilePrivacyStatusFromString);
        if (mobilePrivacyStatusFromString.equals(MobilePrivacyStatus.OPT_OUT)) {
            handleOptOut(eventData);
        }
        processPrivacyChange(event, eventData);
    }

    void handleAnalyticsResponseIdentity(Event event) {
        Map<String, Object> eventData;
        NamedCollection namedCollection;
        if (event == null || (eventData = event.getEventData()) == null) {
            return;
        }
        String strOptString = DataReader.optString(eventData, "aid", null);
        if (StringUtils.isNullOrEmpty(strOptString) || (namedCollection = this.namedCollection) == null || namedCollection.contains("ADOBEMOBILE_AID_SYNCED")) {
            return;
        }
        this.namedCollection.setBoolean("ADOBEMOBILE_AID_SYNCED", true);
        HashMap map = new HashMap();
        map.put("AVID", strOptString);
        HashMap map2 = new HashMap();
        map2.put("visitoridentifiers", map);
        map2.put("authenticationstate", Integer.valueOf(VisitorID.AuthenticationState.UNKNOWN.getValue()));
        map2.put("forcesync", Boolean.FALSE);
        map2.put("issyncevent", Boolean.TRUE);
        getApi().dispatch(new Event.Builder("AVID Sync", EventType.IDENTITY, EventSource.REQUEST_IDENTITY).setEventData(map2).build());
    }

    void handleIdentityResponseIdentityForSharedState(Event event) {
        Map<String, Object> eventData;
        if (event == null || (eventData = event.getEventData()) == null || !DataReader.optBoolean(eventData, "updatesharedstate", false)) {
            return;
        }
        getApi().createSharedState(packageEventData(), event);
    }

    void updateLatestValidConfiguration(Map<String, Object> map) {
        if (StringUtils.isNullOrEmpty(DataReader.optString(map, "experienceCloud.org", null))) {
            return;
        }
        this.latestValidConfig = new ConfigurationSharedStateIdentity(map);
    }

    void handleIdentityRequestReset(Event event) {
        if (this.privacyStatus == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Identity", LOG_SOURCE, "handleIdentityRequestReset: Privacy is opt-out, ignoring event.", new Object[0]);
            return;
        }
        clearIdentifiers();
        savePersistently();
        if (handleSyncIdentifiers(event, false)) {
            getApi().createSharedState(packageEventData(), event);
        }
    }

    void processAudienceResponse(Event event) {
        Map<String, Object> eventData;
        if (event == null || (eventData = event.getEventData()) == null || !eventData.containsKey("optedouthitsent") || DataReader.optBoolean(eventData, "optedouthitsent", false)) {
            return;
        }
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedState == null || sharedState.getStatus() != SharedStateStatus.SET) {
            Log.trace("Identity", LOG_SOURCE, "processAudienceResponse : Unable to process the Identity events in the event queue because the configuration shared state is pending.", new Object[0]);
            return;
        }
        ConfigurationSharedStateIdentity configurationSharedStateIdentity = new ConfigurationSharedStateIdentity(sharedState.getValue());
        if (configurationSharedStateIdentity.getPrivacyStatus().equals(MobilePrivacyStatus.OPT_OUT)) {
            sendOptOutHit(configurationSharedStateIdentity);
        }
    }

    void sendOptOutHit(ConfigurationSharedStateIdentity configurationSharedStateIdentity) {
        String strBuildOptOutURLString = buildOptOutURLString(configurationSharedStateIdentity);
        if (StringUtils.isNullOrEmpty(strBuildOptOutURLString)) {
            Log.debug("Identity", LOG_SOURCE, "sendOptOutHit : Unable to send network hit because the opt-out URL was null.", new Object[0]);
            return;
        }
        Networking networkService = ServiceProvider.getInstance().getNetworkService();
        if (networkService == null) {
            Log.debug("Identity", LOG_SOURCE, "sendOptOutHit : Unable to send network request to the opt-out URL (%s) because NetworkService is unavailable.", strBuildOptOutURLString);
        } else {
            Log.debug("Identity", LOG_SOURCE, "sendOptOutHit : Sending network request to the opt-out URL: (%s).", strBuildOptOutURLString);
            networkService.connectAsync(new NetworkRequest(strBuildOptOutURLString, HttpMethod.GET, null, null, 2, 2), new NetworkCallback() { // from class: com.adobe.marketing.mobile.identity.IdentityExtension$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    IdentityExtension.$r8$lambda$guEOLdMgE5q2O_aC_rRKbAWnxeE(httpConnecting);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$guEOLdMgE5q2O_aC_rRKbAWnxeE(HttpConnecting httpConnecting) {
        if (httpConnecting == null) {
            Log.trace("Identity", LOG_SOURCE, "sendOptOutHit - Failed to send the opt-out hit because the connection  is null(device is offline).", new Object[0]);
            return;
        }
        if (httpConnecting.getResponseCode() == 200) {
            Log.trace("Identity", LOG_SOURCE, "sendOptOutHit - Successfully sent the opt-out hit.", new Object[0]);
        } else {
            Log.trace("Identity", LOG_SOURCE, "sendOptOutHit - Failed to send the opt-out hit with connection status (%s).", Integer.valueOf(httpConnecting.getResponseCode()));
        }
        httpConnecting.close();
    }

    void loadVariablesFromPersistentData() {
        NamedCollection namedCollection = this.namedCollection;
        int size = 0;
        if (namedCollection == null) {
            Log.debug("Identity", LOG_SOURCE, "loadVariablesFromPersistentData : Unable to load the Identity data from persistence because the LocalStorageService was null.", new Object[0]);
            return;
        }
        this.mid = namedCollection.getString(MigrationConstants.V5.Identity.MID, null);
        List<VisitorID> listConvertVisitorIdsStringToVisitorIDObjects = convertVisitorIdsStringToVisitorIDObjects(this.namedCollection.getString(MigrationConstants.V5.Identity.VISITOR_IDS, null));
        this.customerIds = (listConvertVisitorIdsStringToVisitorIDObjects == null || listConvertVisitorIdsStringToVisitorIDObjects.isEmpty()) ? null : listConvertVisitorIdsStringToVisitorIDObjects;
        if (listConvertVisitorIdsStringToVisitorIDObjects != null && !listConvertVisitorIdsStringToVisitorIDObjects.isEmpty()) {
            size = this.customerIds.size();
        }
        this.locationHint = this.namedCollection.getString(MigrationConstants.V5.Identity.HINT, null);
        this.blob = this.namedCollection.getString(MigrationConstants.V5.Identity.BLOB, null);
        this.ttl = this.namedCollection.getLong("ADOBEMOBILE_VISITORID_TTL", 600L);
        this.lastSync = this.namedCollection.getLong("ADOBEMOBILE_VISITORID_SYNC", 0L);
        this.advertisingIdentifier = this.namedCollection.getString("ADOBEMOBILE_ADVERTISING_IDENTIFIER", null);
        this.pushIdentifier = this.namedCollection.getString("ADOBEMOBILE_PUSH_IDENTIFIER", null);
        Log.trace("Identity", LOG_SOURCE, "loadVariablesFromPersistentData : Successfully loaded the Identity data from persistence. Loaded %d VisitorIds. ECID is set to %s. ", Integer.valueOf(size), this.mid);
    }

    boolean isSyncEvent(Event event) {
        return DataReader.optBoolean(event.getEventData(), "issyncevent", false) || event.getType().equals(EventType.GENERIC_IDENTITY);
    }

    private boolean isResetIdentityEvent(Event event) {
        return event.getType().equals(EventType.GENERIC_IDENTITY) && event.getSource().equals(EventSource.REQUEST_RESET);
    }

    boolean isAppendUrlEvent(Event event) {
        return event.getEventData() != null && event.getEventData().containsKey("baseurl");
    }

    boolean isGetUrlVarsEvent(Event event) {
        return DataReader.optBoolean(event.getEventData(), "urlvariables", false);
    }

    void processIdentityRequest(Event event) {
        if (event.getType().equals(EventType.IDENTITY) && event.getSource().equals(EventSource.REQUEST_IDENTITY) && (event.getEventData() == null || event.getEventData().isEmpty())) {
            handleIdentityResponseEvent("IDENTITY_RESPONSE_CONTENT_ONE_TIME", packageEventData(), event);
            return;
        }
        ExtensionApi api = getApi();
        SharedStateResolution sharedStateResolution = SharedStateResolution.LAST_SET;
        SharedStateResult sharedState = api.getSharedState("com.adobe.module.configuration", event, false, sharedStateResolution);
        if (sharedState == null) {
            return;
        }
        ConfigurationSharedStateIdentity configurationSharedStateIdentity = new ConfigurationSharedStateIdentity(sharedState.getValue());
        Log.trace("Identity", LOG_SOURCE, "processEvent : Processing the Identity event: %s", event);
        if (isSyncEvent(event) || EventType.GENERIC_IDENTITY.equals(event.getType())) {
            if (handleSyncIdentifiers(event, false)) {
                getApi().createSharedState(packageEventData(), event);
                return;
            }
            return;
        }
        if (isAppendUrlEvent(event)) {
            SharedStateResult sharedState2 = getApi().getSharedState("com.adobe.module.analytics", event, false, sharedStateResolution);
            handleAppendURL(event, configurationSharedStateIdentity, sharedState2 != null ? sharedState2.getValue() : null);
        } else if (isGetUrlVarsEvent(event)) {
            SharedStateResult sharedState3 = getApi().getSharedState("com.adobe.module.analytics", event, false, sharedStateResolution);
            handleGetUrlVariables(event, configurationSharedStateIdentity, sharedState3 != null ? sharedState3.getValue() : null);
        }
    }

    void handleOptOut(Map<String, Object> map) {
        if (map.containsKey("audience.server")) {
            return;
        }
        ConfigurationSharedStateIdentity configurationSharedStateIdentity = new ConfigurationSharedStateIdentity(map);
        if (configurationSharedStateIdentity.getPrivacyStatus().equals(MobilePrivacyStatus.OPT_OUT)) {
            sendOptOutHit(configurationSharedStateIdentity);
        }
    }

    boolean handleSyncIdentifiers(Event event, boolean z) {
        ConfigurationSharedStateIdentity configurationSharedStateIdentity = this.latestValidConfig;
        if (configurationSharedStateIdentity == null) {
            Log.debug("Identity", LOG_SOURCE, "handleSyncIdentifiers : Unable to process sync identifiers request as the configuration did not contain a valid Experience Cloud organization ID.", new Object[0]);
            return false;
        }
        if (configurationSharedStateIdentity.getPrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Identity", LOG_SOURCE, "handleSyncIdentifiers : Ignored the Sync Identifiers call because the privacy status was opt-out.", new Object[0]);
            return false;
        }
        if (event == null) {
            Log.debug("Identity", LOG_SOURCE, "handleSyncIdentifiers : Ignoring the Sync Identifiers call because the event sent was null.", new Object[0]);
            return false;
        }
        Map<String, Object> eventData = event.getEventData();
        Map<String, String> mapExtractDPID = extractDPID(eventData);
        Map<String, String> mapExtractIdentifiers = extractIdentifiers(eventData);
        VisitorID.AuthenticationState authenticationStateFromInteger = VisitorID.AuthenticationState.fromInteger(DataReader.optInt(eventData, "authenticationstate", 0));
        boolean z2 = z || DataReader.optBoolean(eventData, "forcesync", false);
        List<VisitorID> listGenerateCustomerIds = generateCustomerIds(mapExtractIdentifiers, authenticationStateFromInteger);
        IdentityGenericPair<VisitorID, Boolean> identityGenericPairExtractAndUpdateAdid = extractAndUpdateAdid(eventData);
        boolean zBooleanValue = identityGenericPairExtractAndUpdateAdid.getSecond().booleanValue();
        VisitorID first = identityGenericPairExtractAndUpdateAdid.getFirst();
        if (first != null) {
            listGenerateCustomerIds.add(first);
        }
        List<VisitorID> listMergeCustomerIds = mergeCustomerIds(listGenerateCustomerIds);
        this.customerIds = listMergeCustomerIds;
        this.customerIds = cleanupVisitorIdentifiers(listMergeCustomerIds);
        List<VisitorID> listCleanupVisitorIdentifiers = cleanupVisitorIdentifiers(listGenerateCustomerIds);
        if (shouldSync(listCleanupVisitorIdentifiers, mapExtractDPID, z2 || zBooleanValue, this.latestValidConfig)) {
            String strBuildURLString = buildURLString(listCleanupVisitorIdentifiers, mapExtractDPID, this.latestValidConfig, zBooleanValue);
            if (strBuildURLString != null) {
                this.hitQueue.queue(new IdentityHit(strBuildURLString, event).toDataEntity());
            } else {
                Log.warning("Identity", LOG_SOURCE, "handleSyncIdentifiers : Ignoring ID sync because the URL is invalid.", new Object[0]);
            }
        } else {
            Log.debug("Identity", LOG_SOURCE, "handleSyncIdentifiers : Ignoring ID sync because nothing new to sync after the last sync.", new Object[0]);
        }
        savePersistently();
        return true;
    }

    Map<String, String> extractIdentifiers(Map<String, Object> map) {
        Map<String, String> mapOptTypedMap;
        return (map == null || !map.containsKey("visitoridentifiers") || (mapOptTypedMap = DataReader.optTypedMap(String.class, map, "visitoridentifiers", null)) == null) ? new HashMap() : mapOptTypedMap;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:8:0x0016, B:12:0x0022, B:14:0x0028, B:23:0x0041, B:25:0x0047, B:27:0x004f, B:30:0x0058, B:19:0x0033, B:21:0x0039), top: B:42:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    IdentityGenericPair<VisitorID, Boolean> extractAndUpdateAdid(Map<String, Object> map) {
        VisitorID visitorID;
        String str = "";
        VisitorID visitorID2 = null;
        if (map == null || !map.containsKey("advertisingidentifier")) {
            return new IdentityGenericPair<>(null, Boolean.FALSE);
        }
        boolean z = false;
        try {
            String strOptString = DataReader.optString(map, "advertisingidentifier", "");
            if (!"00000000-0000-0000-0000-000000000000".equals(strOptString)) {
                str = strOptString;
            }
            if (str.isEmpty() || str.equals(this.advertisingIdentifier)) {
                if (str.isEmpty() && !StringUtils.isNullOrEmpty(this.advertisingIdentifier)) {
                    z = !str.isEmpty() || StringUtils.isNullOrEmpty(this.advertisingIdentifier) || "00000000-0000-0000-0000-000000000000".equals(this.advertisingIdentifier);
                    visitorID = new VisitorID("d_cid_ic", "DSID_20914", str, VisitorID.AuthenticationState.AUTHENTICATED);
                    try {
                        updateAdvertisingIdentifier(str);
                        Log.trace("Identity", LOG_SOURCE, "extractAndUpdateAdid : The advertising identifier was set to: (%s).", str);
                        visitorID2 = visitorID;
                    } catch (Exception e) {
                        e = e;
                        visitorID2 = visitorID;
                        Log.error("Identity", LOG_SOURCE, "extractAndUpdateAdid : Unable to update the advertising identifier due to: (%s)", e);
                    }
                }
            } else {
                if (str.isEmpty()) {
                }
                visitorID = new VisitorID("d_cid_ic", "DSID_20914", str, VisitorID.AuthenticationState.AUTHENTICATED);
                updateAdvertisingIdentifier(str);
                Log.trace("Identity", LOG_SOURCE, "extractAndUpdateAdid : The advertising identifier was set to: (%s).", str);
                visitorID2 = visitorID;
            }
        } catch (Exception e2) {
            e = e2;
        }
        return new IdentityGenericPair<>(visitorID2, Boolean.valueOf(z));
    }

    void handleAppendURL(Event event, ConfigurationSharedStateIdentity configurationSharedStateIdentity, Map<String, Object> map) {
        appendVisitorInfoForURL(DataReader.optString(event.getEventData(), "baseurl", null), event, configurationSharedStateIdentity, map, null);
    }

    void handleGetUrlVariables(Event event, ConfigurationSharedStateIdentity configurationSharedStateIdentity, Map<String, Object> map) {
        StringBuilder sbGenerateVisitorIDURLPayload = generateVisitorIDURLPayload(configurationSharedStateIdentity, map);
        HashMap map2 = new HashMap();
        map2.put("urlvariables", sbGenerateVisitorIDURLPayload.toString());
        handleIdentityResponseEvent("IDENTITY_URL_VARIABLES", map2, event);
    }

    void updatePushIdentifier(String str) {
        this.pushIdentifier = str;
        if (!processNewPushToken(str)) {
            Log.debug("Identity", LOG_SOURCE, "updatePushIdentifier : Ignored a push token (%s) as it matches with an existing token, and the push notification status will not be re-sent to Analytics.", str);
            return;
        }
        boolean zIsPushEnabled = isPushEnabled();
        if (str == null && !zIsPushEnabled) {
            changePushStatusAndHitAnalytics(false);
            Log.debug("Identity", LOG_SOURCE, "updatePushIdentifier : First time sending a.push.optin false", new Object[0]);
        } else if (str == null) {
            changePushStatusAndHitAnalytics(false);
        } else {
            if (zIsPushEnabled) {
                return;
            }
            changePushStatusAndHitAnalytics(true);
        }
    }

    boolean processNewPushToken(String str) {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.trace("Identity", LOG_SOURCE, "processNewPushToken : Unable to update push settings because the LocalStorageService was not available.", new Object[0]);
            return false;
        }
        String string = namedCollection.getString("ADOBEMOBILE_PUSH_IDENTIFIER", null);
        boolean z = this.namedCollection.getBoolean("ADOBEMOBILE_ANALYTICS_PUSH_SYNC", false);
        boolean z2 = (StringUtils.isNullOrEmpty(str) && string == null) || (string != null && string.equals(str));
        if ((z2 && !StringUtils.isNullOrEmpty(str)) || (z2 && z)) {
            return false;
        }
        if (!z) {
            this.namedCollection.setBoolean("ADOBEMOBILE_ANALYTICS_PUSH_SYNC", true);
        }
        if (!StringUtils.isNullOrEmpty(str)) {
            this.namedCollection.setString("ADOBEMOBILE_PUSH_IDENTIFIER", str);
        } else {
            this.namedCollection.remove("ADOBEMOBILE_PUSH_IDENTIFIER");
        }
        return true;
    }

    void appendVisitorInfoForURL(String str, Event event, ConfigurationSharedStateIdentity configurationSharedStateIdentity, Map<String, Object> map, StringBuilder sb) {
        if (StringUtils.isNullOrEmpty(str)) {
            HashMap map2 = new HashMap();
            map2.put("updatedurl", str);
            handleIdentityResponseEvent("IDENTITY_APPENDED_URL", map2, event);
            return;
        }
        StringBuilder sb2 = new StringBuilder(str);
        if (sb == null) {
            sb = generateVisitorIDURLPayload(configurationSharedStateIdentity, map);
        }
        if (!StringUtils.isNullOrEmpty(sb.toString())) {
            int iIndexOf = sb2.indexOf("?");
            int iIndexOf2 = sb2.indexOf(Constants.NUMERAL);
            int length = iIndexOf2 > 0 ? iIndexOf2 : sb2.length();
            boolean z = iIndexOf2 > 0 && iIndexOf2 < iIndexOf;
            if (iIndexOf > 0 && iIndexOf != sb2.length() - 1 && !z) {
                sb.insert(0, "&");
            } else if (iIndexOf < 0 || z) {
                sb.insert(0, "?");
            }
            sb2.insert(length, sb.toString());
        }
        HashMap map3 = new HashMap();
        map3.put("updatedurl", sb2.toString());
        handleIdentityResponseEvent("IDENTITY_APPENDED_URL", map3, event);
    }

    String generateMID() {
        UUID uuidRandomUUID = UUID.randomUUID();
        long mostSignificantBits = uuidRandomUUID.getMostSignificantBits();
        long leastSignificantBits = uuidRandomUUID.getLeastSignificantBits();
        Locale locale = Locale.US;
        if (mostSignificantBits < 0) {
            mostSignificantBits = -mostSignificantBits;
        }
        Long lValueOf = Long.valueOf(mostSignificantBits);
        if (leastSignificantBits < 0) {
            leastSignificantBits = -leastSignificantBits;
        }
        String str = String.format(locale, "%019d%019d", lValueOf, Long.valueOf(leastSignificantBits));
        Log.trace("Identity", LOG_SOURCE, "generateMID : Generating new ECID %s", str);
        return str;
    }

    String generateURLEncodedValuesCustomerIdString(List<VisitorID> list) {
        if (list == null || list.isEmpty()) {
            Log.debug("Identity", LOG_SOURCE, "generateURLEncodedValuesCustomerIdString : No Visitor ID exists in the provided list to generate for URL.", new Object[0]);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (VisitorID visitorID : list) {
            sb.append("&");
            sb.append("d_cid_ic");
            sb.append("=");
            sb.append(UrlUtils.urlEncode(visitorID.getIdType()));
            sb.append("%01");
            String strUrlEncode = UrlUtils.urlEncode(visitorID.getId());
            if (strUrlEncode != null) {
                sb.append(strUrlEncode);
            }
            sb.append("%01");
            sb.append(visitorID.getAuthenticationState().getValue());
        }
        if (sb.charAt(0) == '&') {
            sb.deleteCharAt(0);
        }
        return sb.toString();
    }

    List<VisitorID> generateCustomerIds(Map<String, String> map, VisitorID.AuthenticationState authenticationState) {
        if (map == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                arrayList.add(new VisitorID("d_cid_ic", entry.getKey(), entry.getValue(), authenticationState));
            } catch (IllegalStateException e) {
                Log.debug("Identity", LOG_SOURCE, "generateCustomerIds : Unable to create Visitor IDs after encoding the provided list due to: (%s).", e);
            }
        }
        return arrayList;
    }

    Map<String, Object> packageEventData() {
        HashMap map = new HashMap();
        if (!StringUtils.isNullOrEmpty(this.mid)) {
            map.put("mid", this.mid);
        }
        if (!StringUtils.isNullOrEmpty(this.advertisingIdentifier)) {
            map.put("advertisingidentifier", this.advertisingIdentifier);
        }
        if (!StringUtils.isNullOrEmpty(this.pushIdentifier)) {
            map.put("pushidentifier", this.pushIdentifier);
        }
        if (!StringUtils.isNullOrEmpty(this.blob)) {
            map.put("blob", this.blob);
        }
        if (!StringUtils.isNullOrEmpty(this.locationHint)) {
            map.put(AnalyticsConstants.EventDataKeys.Identity.VISITOR_ID_LOCATION_HINT, this.locationHint);
        }
        List<VisitorID> list = this.customerIds;
        if (list != null && !list.isEmpty()) {
            map.put("visitoridslist", convertVisitorIds(this.customerIds));
        }
        map.put("lastsync", Long.valueOf(this.lastSync));
        return map;
    }

    private List<Map<String, Object>> convertVisitorIds(List<VisitorID> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<VisitorID> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(VisitorIDSerializer.convertVisitorId(it.next()));
        }
        return arrayList;
    }

    static List<VisitorID> convertVisitorIdsStringToVisitorIDObjects(String str) {
        VisitorID visitorID;
        if (StringUtils.isNullOrEmpty(str)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split("&")) {
            if (!StringUtils.isNullOrEmpty(str2)) {
                VisitorID customerIDStringToVisitorIDObject = parseCustomerIDStringToVisitorIDObject(str2);
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        visitorID = null;
                        break;
                    }
                    visitorID = (VisitorID) it.next();
                } while (!sameIdType(visitorID, customerIDStringToVisitorIDObject));
                if (visitorID != null) {
                    arrayList.remove(visitorID);
                }
                if (customerIDStringToVisitorIDObject != null) {
                    arrayList.add(customerIDStringToVisitorIDObject);
                }
            }
        }
        return arrayList;
    }

    StringBuilder generateVisitorIDURLPayload(ConfigurationSharedStateIdentity configurationSharedStateIdentity, Map<String, Object> map) {
        String strOptString;
        StringBuilder sb = new StringBuilder();
        String strAppendKVPToVisitorIdString = appendKVPToVisitorIdString(appendKVPToVisitorIdString(null, "TS", String.valueOf(TimeUtils.getUnixTimeInSeconds())), "MCMID", this.mid);
        if (map != null) {
            String strOptString2 = DataReader.optString(map, "aid", null);
            if (!StringUtils.isNullOrEmpty(strOptString2)) {
                strAppendKVPToVisitorIdString = appendKVPToVisitorIdString(strAppendKVPToVisitorIdString, "MCAID", strOptString2);
            }
            strOptString = DataReader.optString(map, "vid", null);
        } else {
            strOptString = null;
        }
        String orgID = configurationSharedStateIdentity != null ? configurationSharedStateIdentity.getOrgID() : null;
        if (!StringUtils.isNullOrEmpty(orgID)) {
            strAppendKVPToVisitorIdString = appendKVPToVisitorIdString(strAppendKVPToVisitorIdString, "MCORGID", orgID);
        }
        sb.append("adobe_mc");
        sb.append("=");
        sb.append(UrlUtils.urlEncode(strAppendKVPToVisitorIdString));
        if (!StringUtils.isNullOrEmpty(strOptString)) {
            sb.append("&");
            sb.append("adobe_aa_vid");
            sb.append("=");
            sb.append(UrlUtils.urlEncode(strOptString));
        }
        return sb;
    }

    String appendKVPToVisitorIdString(String str, String str2, String str3) {
        if (StringUtils.isNullOrEmpty(str2) || StringUtils.isNullOrEmpty(str3)) {
            return str;
        }
        String str4 = String.format("%s=%s", str2, str3);
        return StringUtils.isNullOrEmpty(str) ? str4 : String.format("%s|%s", str, str4);
    }

    List<VisitorID> mergeCustomerIds(List<VisitorID> list) {
        ArrayList arrayList;
        VisitorID next;
        VisitorID visitorID;
        if (list == null || list.isEmpty()) {
            return this.customerIds;
        }
        if (this.customerIds != null) {
            arrayList = new ArrayList(this.customerIds);
        } else {
            arrayList = new ArrayList();
        }
        for (VisitorID visitorID2 : list) {
            Iterator<VisitorID> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    visitorID = null;
                    break;
                }
                next = it.next();
                if (sameIdType(next, visitorID2)) {
                    visitorID = new VisitorID(next.getIdOrigin(), next.getIdType(), visitorID2.getId(), visitorID2.getAuthenticationState());
                    break;
                }
            }
            if (visitorID != null) {
                arrayList.remove(next);
                arrayList.add(visitorID);
            } else {
                arrayList.add(visitorID2);
            }
        }
        return arrayList;
    }

    void networkResponseLoaded(IdentityResponseObject identityResponseObject, Event event) {
        boolean zHandleNetworkResponseMap;
        this.lastSync = TimeUtils.getUnixTimeInSeconds();
        if (this.privacyStatus != MobilePrivacyStatus.OPT_OUT) {
            zHandleNetworkResponseMap = handleNetworkResponseMap(identityResponseObject);
            savePersistently();
        } else {
            zHandleNetworkResponseMap = false;
        }
        Map<String, Object> mapPackageEventData = packageEventData();
        if (zHandleNetworkResponseMap) {
            mapPackageEventData.put("updatesharedstate", Boolean.TRUE);
        }
        handleIdentityResponseEvent("UPDATED_IDENTITY_RESPONSE", mapPackageEventData, null);
        if (event != null) {
            handleIdentityResponseEvent("UPDATED_IDENTITY_RESPONSE", mapPackageEventData, event);
        }
    }

    private Map<String, String> extractDPID(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        if (map.containsKey("pushidentifier")) {
            try {
                String strOptString = DataReader.optString(map, "pushidentifier", null);
                updatePushIdentifier(strOptString);
                map2.put("20919", strOptString);
            } catch (Exception e) {
                Log.error("Identity", LOG_SOURCE, "extractDPID : Unable to update the push identifier due to: (%s).", e);
            }
        }
        if (map2.size() == 0) {
            return null;
        }
        return map2;
    }

    private void updateAdvertisingIdentifier(String str) {
        this.advertisingIdentifier = str;
        savePersistently();
    }

    private void changePushStatusAndHitAnalytics(boolean z) {
        setPushStatus(z);
        HashMap map = new HashMap();
        map.put("a.push.optin", String.valueOf(z));
        HashMap map2 = new HashMap();
        map2.put("action", "Push");
        map2.put("contextdata", map);
        map2.put(AnalyticsConstants.EventDataKeys.Analytics.TRACK_INTERNAL, Boolean.TRUE);
        Event eventBuild = new Event.Builder("AnalyticsForIdentityRequest", EventType.ANALYTICS, EventSource.REQUEST_CONTENT).setEventData(map2).build();
        getApi().dispatch(eventBuild);
        Log.trace("Identity", LOG_SOURCE, "dispatchAnalyticsHit : Analytics event has been added to event hub : (%s)", eventBuild);
    }

    private boolean isPushEnabled() {
        synchronized (pushEnabledMutex) {
            try {
                NamedCollection namedCollection = this.namedCollection;
                if (namedCollection == null) {
                    Log.trace("Identity", LOG_SOURCE, "isPushEnabled : Unable to update push flag because the LocalStorageService was not available.", new Object[0]);
                    return false;
                }
                return namedCollection.getBoolean(MigrationConstants.V5.Identity.PUSH_ENABLED, false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void setPushStatus(boolean z) {
        synchronized (pushEnabledMutex) {
            try {
                NamedCollection namedCollection = this.namedCollection;
                if (namedCollection != null) {
                    namedCollection.setBoolean(MigrationConstants.V5.Identity.PUSH_ENABLED, z);
                    StringBuilder sb = new StringBuilder();
                    sb.append("setPushStatus : Push notifications status is now: ");
                    sb.append(z ? com.go.disney.disneycruise.athome.utils.AnalyticsConstants.LOW_BATTERY_ENABLED : "Disabled");
                    Log.trace("Identity", LOG_SOURCE, sb.toString(), new Object[0]);
                } else {
                    Log.trace("Identity", LOG_SOURCE, "setPushStatus : Unable to update push flag because the LocalStorageService was not available.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void handleIdentityResponseEvent(String str, Map<String, Object> map, Event event) {
        Event eventBuild;
        if (event == null) {
            eventBuild = new Event.Builder(str, EventType.IDENTITY, EventSource.RESPONSE_IDENTITY).setEventData(map).build();
        } else {
            eventBuild = new Event.Builder(str, EventType.IDENTITY, EventSource.RESPONSE_IDENTITY).setEventData(map).inResponseToEvent(event).build();
        }
        getApi().dispatch(eventBuild);
        Log.trace("Identity", LOG_SOURCE, "dispatchResponse : Identity Response event has been added to event hub : %s", eventBuild.toString());
    }

    void handleIdentityConfigurationUpdateEvent(Map<String, Object> map) {
        Event eventBuild = new Event.Builder("Configuration Update From IdentityExtension", EventType.CONFIGURATION, EventSource.REQUEST_CONTENT).setEventData(map).build();
        getApi().dispatch(eventBuild);
        Log.trace("Identity", LOG_SOURCE, "dispatchConfigUpdateRequest : Configuration Update event has been added to event hub : %s", eventBuild.toString());
    }

    void processPrivacyChange(Event event, Map<String, Object> map) {
        MobilePrivacyStatus mobilePrivacyStatusFromString;
        if (map == null || this.privacyStatus == (mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(DataReader.optString(map, "global.privacy", IdentityConstants.Defaults.DEFAULT_MOBILE_PRIVACY.getValue())))) {
            return;
        }
        this.privacyStatus = mobilePrivacyStatusFromString;
        Log.trace("Identity", LOG_SOURCE, "processPrivacyChange : Processed privacy change request. New privacy status is: (%s).", mobilePrivacyStatusFromString.getValue());
        if (this.privacyStatus == MobilePrivacyStatus.OPT_OUT) {
            clearIdentifiers();
            savePersistently();
            getApi().createSharedState(packageEventData(), event);
        } else if (StringUtils.isNullOrEmpty(this.mid) && handleSyncIdentifiers(event, false)) {
            getApi().createSharedState(packageEventData(), event);
        }
        initializeHitQueueDatabase();
    }

    void savePersistently() {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.trace("Identity", LOG_SOURCE, "savePersistently : Unable to save the IdentityExtension fields into persistence because the data store was null.", new Object[0]);
            return;
        }
        storeOrRemovePersistentString(namedCollection, MigrationConstants.V5.Identity.VISITOR_IDS, stringFromVisitorIdList(this.customerIds));
        storeOrRemovePersistentString(this.namedCollection, MigrationConstants.V5.Identity.MID, this.mid);
        storeOrRemovePersistentString(this.namedCollection, "ADOBEMOBILE_PUSH_IDENTIFIER", this.pushIdentifier);
        storeOrRemovePersistentString(this.namedCollection, "ADOBEMOBILE_ADVERTISING_IDENTIFIER", this.advertisingIdentifier);
        storeOrRemovePersistentString(this.namedCollection, MigrationConstants.V5.Identity.HINT, this.locationHint);
        storeOrRemovePersistentString(this.namedCollection, MigrationConstants.V5.Identity.BLOB, this.blob);
        this.namedCollection.setLong("ADOBEMOBILE_VISITORID_TTL", this.ttl);
        this.namedCollection.setLong("ADOBEMOBILE_VISITORID_SYNC", this.lastSync);
        Log.trace("Identity", LOG_SOURCE, "savePersistently : Successfully saved the Identity data into persistence.", new Object[0]);
    }

    private static void storeOrRemovePersistentString(NamedCollection namedCollection, String str, String str2) {
        if (StringUtils.isNullOrEmpty(str2)) {
            namedCollection.remove(str);
        } else {
            namedCollection.setString(str, str2);
        }
    }

    private String buildURLString(List<VisitorID> list, Map<String, String> map, ConfigurationSharedStateIdentity configurationSharedStateIdentity, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("d_ver", "2");
        linkedHashMap.put("d_rtbd", JsonPacketExtension.ELEMENT);
        if (z) {
            if (StringUtils.isNullOrEmpty(this.advertisingIdentifier)) {
                linkedHashMap.put("device_consent", "0");
                linkedHashMap.put("d_consent_ic", "DSID_20914");
            } else {
                linkedHashMap.put("device_consent", "1");
            }
        }
        linkedHashMap.put("d_orgid", configurationSharedStateIdentity.getOrgID());
        String str = this.mid;
        if (str != null) {
            linkedHashMap.put("d_mid", str);
        }
        String str2 = this.blob;
        if (str2 != null) {
            linkedHashMap.put("d_blob", str2);
        }
        String str3 = this.locationHint;
        if (str3 != null) {
            linkedHashMap.put("dcs_region", str3);
        }
        URLBuilder uRLBuilder = new URLBuilder();
        uRLBuilder.addPath("id").setServer(configurationSharedStateIdentity.getExperienceCloudServer()).addQueryParameters(linkedHashMap);
        String strGenerateURLEncodedValuesCustomerIdString = generateURLEncodedValuesCustomerIdString(list);
        if (!StringUtils.isNullOrEmpty(strGenerateURLEncodedValuesCustomerIdString)) {
            uRLBuilder.addQuery(strGenerateURLEncodedValuesCustomerIdString, URLBuilder.EncodeType.NONE);
        }
        String strGenerateInternalIdString = generateInternalIdString(map);
        if (!StringUtils.isNullOrEmpty(strGenerateInternalIdString)) {
            uRLBuilder.addQuery(strGenerateInternalIdString, URLBuilder.EncodeType.NONE);
        }
        return uRLBuilder.build();
    }

    private String buildOptOutURLString(ConfigurationSharedStateIdentity configurationSharedStateIdentity) {
        if (configurationSharedStateIdentity == null || configurationSharedStateIdentity.getOrgID() == null || this.mid == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("d_orgid", configurationSharedStateIdentity.getOrgID());
        map.put("d_mid", this.mid);
        URLBuilder uRLBuilder = new URLBuilder();
        uRLBuilder.addPath("demoptout.jpg").setServer(configurationSharedStateIdentity.getExperienceCloudServer()).addQueryParameters(map);
        return uRLBuilder.build();
    }

    private boolean shouldSync(List<VisitorID> list, Map<String, String> map, boolean z, ConfigurationSharedStateIdentity configurationSharedStateIdentity) {
        boolean z2;
        if (configurationSharedStateIdentity.canSyncIdentifiersWithCurrentConfiguration()) {
            z2 = true;
        } else {
            Log.debug("Identity", LOG_SOURCE, "shouldSync : Ignoring ID Sync due to privacy status opt-out or missing experienceCloud.org.", new Object[0]);
            z2 = false;
        }
        boolean z3 = TimeUtils.getUnixTimeInSeconds() - this.lastSync > this.ttl || z;
        boolean z4 = (list == null || list.isEmpty()) ? false : true;
        boolean z5 = map != null;
        if (StringUtils.isNullOrEmpty(this.mid) || z4 || z5 || z3) {
            if (StringUtils.isNullOrEmpty(this.mid)) {
                Log.trace("Identity", LOG_SOURCE, "shouldSync : ECID is null when sync identifiers event received. Generate new ECID value.", new Object[0]);
                this.mid = generateMID();
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    String generateInternalIdString(Map<String, String> map) {
        if (MapUtils.isNullOrEmpty(map)) {
            return "";
        }
        HashMap map2 = new HashMap(map);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map2.entrySet()) {
            sb.append("&d_cid=");
            sb.append(UrlUtils.urlEncode((String) entry.getKey()));
            sb.append("%01");
            sb.append(UrlUtils.urlEncode((String) entry.getValue()));
        }
        if (sb.charAt(0) == '&') {
            sb.deleteCharAt(0);
        }
        return sb.toString();
    }

    List<VisitorID> cleanupVisitorIdentifiers(List<VisitorID> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list);
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (StringUtils.isNullOrEmpty(((VisitorID) it.next()).getId())) {
                    it.remove();
                    Log.trace("Identity", LOG_SOURCE, "cleanupVisitorIdentifiers : VisitorID was discarded due to an empty/null identifier value.", new Object[0]);
                }
            }
        } catch (ClassCastException e) {
            Log.error("Identity", LOG_SOURCE, "cleanupVisitorIdentifiers : Caught ClassCastException while iterating through visitor identifiers: %s", e.getLocalizedMessage());
        } catch (NullPointerException e2) {
            Log.error("Identity", LOG_SOURCE, "cleanupVisitorIdentifiers : Caught NullPointerException while iterating through visitor identifiers: %s", e2.getLocalizedMessage());
        }
        return arrayList;
    }

    private static VisitorID parseCustomerIDStringToVisitorIDObject(String str) {
        int iIndexOf = str.indexOf(61);
        if (iIndexOf == -1) {
            Log.debug("Identity", LOG_SOURCE, "parseCustomerIDStringToVisitorIDObject : Unable to load Visitor ID from Shared Preferences: (%s).", str);
            return null;
        }
        try {
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + 1);
            List listAsList = Arrays.asList(strSubstring2.split("%01"));
            if (listAsList.size() != 3) {
                Log.debug("Identity", LOG_SOURCE, "parseCustomerIDStringToVisitorIDObject : Unable to load Visitor ID from Shared Preferences because the value was malformed: (%s).", strSubstring2);
                return null;
            }
            if (StringUtils.isNullOrEmpty((String) listAsList.get(1))) {
                Log.debug("Identity", LOG_SOURCE, "parseCustomerIDStringToVisitorIDObject : Unable to load Visitor ID from Shared Preferences because the ECID had null or empty id: (%s).", strSubstring2);
                return null;
            }
            try {
                return new VisitorID(strSubstring, (String) listAsList.get(0), (String) listAsList.get(1), VisitorID.AuthenticationState.fromInteger(Integer.parseInt((String) listAsList.get(2))));
            } catch (IllegalStateException | NumberFormatException e) {
                Log.debug("Identity", LOG_SOURCE, "parseCustomerIDStringToVisitorIDObject : Unable to parse the ECID: (%s) due to an exception: (%s).", str, e.getLocalizedMessage());
                return null;
            }
        } catch (IndexOutOfBoundsException e2) {
            Log.debug("Identity", LOG_SOURCE, "parseCustomerIDStringToVisitorIDObject : Unable to load Visitor ID: (%s) from Shared Preference because the name or value was malformed as in the exception: (%s).", str, e2);
            return null;
        }
    }

    private String stringFromVisitorIdList(List<VisitorID> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (VisitorID visitorID : list) {
            sb.append("&");
            sb.append("d_cid_ic");
            sb.append("=");
            sb.append(visitorID.getIdType());
            sb.append("%01");
            if (visitorID.getId() != null) {
                sb.append(visitorID.getId());
            }
            sb.append("%01");
            sb.append(visitorID.getAuthenticationState().getValue());
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    boolean handleNetworkResponseMap(IdentityResponseObject identityResponseObject) {
        boolean z = false;
        if (identityResponseObject == null) {
            Log.debug("Identity", LOG_SOURCE, "handleNetworkResponseMap : Received an empty JSON in response from ECID Service, so there is nothing to handle.", new Object[0]);
            return false;
        }
        List<String> list = identityResponseObject.optOutList;
        if (list != null && !list.isEmpty()) {
            Log.debug("Identity", LOG_SOURCE, "handleNetworkResponseMap : Received opt-out response from ECID Service, so updating the privacy status in the configuration to opt-out.", new Object[0]);
            HashMap map = new HashMap();
            map.put("global.privacy", MobilePrivacyStatus.OPT_OUT.getValue());
            Map<String, Object> map2 = new HashMap<>();
            map2.put("config.update", map);
            handleIdentityConfigurationUpdateEvent(map2);
        }
        if (!StringUtils.isNullOrEmpty(identityResponseObject.error)) {
            Log.warning("Identity", LOG_SOURCE, "handleNetworkResponseMap : ECID Service returned an error: (%s).", identityResponseObject.error);
            if (this.mid == null) {
                Log.trace("Identity", LOG_SOURCE, "handleNetworkResponseMap : ECID is null when network response error received. Generate new ECID value.", new Object[0]);
                this.mid = generateMID();
                return true;
            }
        } else if (!StringUtils.isNullOrEmpty(identityResponseObject.mid) && identityResponseObject.mid.equals(this.mid)) {
            try {
                String str = identityResponseObject.blob;
                if (str != null && !str.equals(this.blob)) {
                    z = true;
                } else if (StringUtils.isNullOrEmpty(identityResponseObject.blob) && !StringUtils.isNullOrEmpty(this.blob)) {
                    z = true;
                }
                String str2 = identityResponseObject.hint;
                if ((str2 != null && !str2.equals(this.locationHint)) || (StringUtils.isNullOrEmpty(identityResponseObject.hint) && !StringUtils.isNullOrEmpty(this.locationHint))) {
                    z = true;
                }
                String str3 = identityResponseObject.blob;
                this.blob = str3;
                String str4 = identityResponseObject.hint;
                this.locationHint = str4;
                long j = identityResponseObject.ttl;
                this.ttl = j;
                Log.debug("Identity", LOG_SOURCE, "handleNetworkResponseMap : ECID Service returned (mid: %s, blob: %s, hint: %s, ttl: %d).", this.mid, str3, str4, Long.valueOf(j));
                return z;
            } catch (Exception e) {
                Log.warning("Identity", LOG_SOURCE, "handleNetworkResponseMap : Error parsing the response from ECID Service : (%s).", e);
            }
        }
        return z;
    }

    private static boolean sameIdType(VisitorID visitorID, VisitorID visitorID2) {
        if (visitorID != null && visitorID2 != null) {
            if (visitorID.getIdType() != null) {
                return visitorID.getIdType().equals(visitorID2.getIdType());
            }
            if (visitorID2.getIdType() == null) {
                return true;
            }
        }
        return false;
    }

    private void loadPrivacyStatusFromConfigurationState(Map<String, Object> map) {
        this.privacyStatus = MobilePrivacyStatus.fromString(DataReader.optString(map, "global.privacy", IdentityConstants.Defaults.DEFAULT_MOBILE_PRIVACY.getValue()));
    }

    private void clearIdentifiers() {
        this.mid = null;
        this.advertisingIdentifier = null;
        this.blob = null;
        this.locationHint = null;
        this.customerIds = null;
        this.pushIdentifier = null;
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection != null) {
            namedCollection.remove("ADOBEMOBILE_AID_SYNCED");
            this.namedCollection.remove("ADOBEMOBILE_ANALYTICS_PUSH_SYNC");
            synchronized (pushEnabledMutex) {
                this.namedCollection.remove(MigrationConstants.V5.Identity.PUSH_ENABLED);
            }
        }
    }

    String getMid() {
        return this.mid;
    }

    void setLastSync(long j) {
        this.lastSync = j;
    }

    long getLastSync() {
        return this.lastSync;
    }

    void setMid(String str) {
        this.mid = str;
    }

    void setHasSynced(boolean z) {
        this.hasSynced = z;
    }

    void setPrivacyStatus(MobilePrivacyStatus mobilePrivacyStatus) {
        this.privacyStatus = mobilePrivacyStatus;
    }

    void setBlob(String str) {
        this.blob = str;
    }

    void setLocationHint(String str) {
        this.locationHint = str;
    }
}
