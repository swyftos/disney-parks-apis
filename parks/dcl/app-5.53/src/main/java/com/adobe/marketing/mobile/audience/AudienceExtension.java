package com.adobe.marketing.mobile.audience;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.StreamSearcher;
import com.adobe.marketing.mobile.Audience;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import com.adobe.marketing.mobile.services.DataQueue;
import com.adobe.marketing.mobile.services.DataQueuing;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.PersistentHitQueue;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.SQLiteUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.URLBuilder;
import com.adobe.marketing.mobile.util.UrlUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class AudienceExtension extends Extension {
    private static final String LOG_SOURCE = "AudienceExtension";
    private PersistentHitQueue hitQueue;
    private final AudienceState internalState;
    final AudienceNetworkResponseHandler networkResponseHandler;
    private ConcurrentMap<String, SharedStateResolver> pendingSharedStates;

    private class NetworkResponseHandler implements AudienceNetworkResponseHandler {
        private AudienceState state;

        NetworkResponseHandler(AudienceState audienceState) {
            this.state = audienceState;
        }

        @Override // com.adobe.marketing.mobile.audience.AudienceNetworkResponseHandler
        public void complete(String str, Event event) {
            if (event == null) {
                Log.warning("Audience", "AudienceNetworkResponseHandler", "Unable to process network response, invalid request event.", new Object[0]);
                return;
            }
            if (event.getTimestamp() < this.state.getLastResetTimestampMillis()) {
                Log.debug("Audience", "AudienceNetworkResponseHandler", "Not dispatching Audience hit response since resetIdentities API was called after queuing this hit.", new Object[0]);
                AudienceExtension.this.resolveSharedStateForEvent(event);
                return;
            }
            HashMap map = new HashMap();
            if (!StringUtils.isNullOrEmpty(str)) {
                Map mapProcessResponse = AudienceExtension.this.processResponse(str, event);
                AudienceExtension.this.resolveSharedStateForEvent(event);
                if (mapProcessResponse != null && !mapProcessResponse.isEmpty()) {
                    AudienceExtension.this.dispatchAudienceResponseContent(mapProcessResponse, null);
                }
                AudienceExtension.this.dispatchAudienceResponseContent(mapProcessResponse, event);
                return;
            }
            Log.debug("Audience", "AudienceNetworkResponseHandler", "Null/empty response from server, nothing to process.", new Object[0]);
            AudienceExtension.this.resolveSharedStateForEvent(event);
            AudienceExtension.this.dispatchAudienceResponseContent(map, event);
        }
    }

    AudienceExtension(ExtensionApi extensionApi) {
        this(extensionApi, null, null);
    }

    AudienceExtension(ExtensionApi extensionApi, AudienceState audienceState, PersistentHitQueue persistentHitQueue) {
        DataQueue dataQueue;
        super(extensionApi);
        this.pendingSharedStates = new ConcurrentHashMap();
        audienceState = audienceState == null ? new AudienceState() : audienceState;
        this.internalState = audienceState;
        NetworkResponseHandler networkResponseHandler = new NetworkResponseHandler(audienceState);
        this.networkResponseHandler = networkResponseHandler;
        if (persistentHitQueue == null) {
            DataQueuing dataQueueService = ServiceProvider.getInstance().getDataQueueService();
            if (dataQueueService == null || (dataQueue = dataQueueService.getDataQueue(getName())) == null) {
                return;
            }
            this.hitQueue = new PersistentHitQueue(dataQueue, new AudienceHitProcessor(networkResponseHandler));
            return;
        }
        this.hitQueue = persistentHitQueue;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return MobileIdentitiesProvider.SharedStateKeys.Audience.EXTENSION_NAME;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Audience";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return Audience.extensionVersion();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        getApi().registerEventListener(EventType.ANALYTICS, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.audience.AudienceExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleAnalyticsResponse(event);
            }
        });
        getApi().registerEventListener(EventType.AUDIENCEMANAGER, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.audience.AudienceExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleAudienceRequestContent(event);
            }
        });
        getApi().registerEventListener(EventType.AUDIENCEMANAGER, EventSource.REQUEST_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.audience.AudienceExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleAudienceRequestIdentity(event);
            }
        });
        getApi().registerEventListener(EventType.AUDIENCEMANAGER, EventSource.REQUEST_RESET, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.audience.AudienceExtension$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleResetIdentities(event);
            }
        });
        getApi().registerEventListener(EventType.CONFIGURATION, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.audience.AudienceExtension$$ExternalSyntheticLambda4
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleConfigurationResponse(event);
            }
        });
        getApi().registerEventListener(EventType.GENERIC_IDENTITY, EventSource.REQUEST_RESET, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.audience.AudienceExtension$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleResetIdentities(event);
            }
        });
        getApi().registerEventListener(EventType.LIFECYCLE, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.audience.AudienceExtension$$ExternalSyntheticLambda5
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleLifecycleResponse(event);
            }
        });
        Log.trace("Audience", LOG_SOURCE, "Setting bootup Audience shared state.", new Object[0]);
        shareStateForEvent(null);
        deleteDeprecatedV1HitDatabase();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        SharedStateResult sharedStateForExtension = getSharedStateForExtension("com.adobe.module.configuration", event);
        if ((!event.getType().equals(EventType.AUDIENCEMANAGER) || !event.getSource().equals(EventSource.REQUEST_CONTENT)) && (!event.getType().equals(EventType.LIFECYCLE) || !event.getSource().equals(EventSource.RESPONSE_CONTENT))) {
            return sharedStateForExtension.getStatus() == SharedStateStatus.SET;
        }
        SharedStateResult sharedStateForExtension2 = getSharedStateForExtension("com.adobe.module.identity", event);
        SharedStateStatus status = sharedStateForExtension.getStatus();
        SharedStateStatus sharedStateStatus = SharedStateStatus.PENDING;
        return (status == sharedStateStatus || sharedStateForExtension2.getStatus() == sharedStateStatus) ? false : true;
    }

    void handleConfigurationResponse(Event event) {
        Map<String, Object> eventData = event.getEventData();
        MobilePrivacyStatus mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(DataReader.optString(eventData, "global.privacy", ""));
        if (mobilePrivacyStatusFromString.equals(MobilePrivacyStatus.OPT_OUT)) {
            sendOptOutHit(eventData);
        }
        this.internalState.setMobilePrivacyStatus(mobilePrivacyStatusFromString);
        PersistentHitQueue persistentHitQueue = this.hitQueue;
        if (persistentHitQueue != null) {
            persistentHitQueue.handlePrivacyChange(mobilePrivacyStatusFromString);
        }
        shareStateForEvent(event);
    }

    void handleResetIdentities(Event event) {
        PersistentHitQueue persistentHitQueue;
        Log.debug("Audience", LOG_SOURCE, "Resetting stored Audience Manager identities and visitor profile.", new Object[0]);
        if (EventType.GENERIC_IDENTITY.equals(event.getType()) && (persistentHitQueue = this.hitQueue) != null) {
            persistentHitQueue.clear();
        }
        this.internalState.clearIdentifiers();
        this.internalState.setLastResetTimestamp(event.getTimestamp());
        shareStateForEvent(event);
    }

    void handleAnalyticsResponse(Event event) {
        if (!serverSideForwardingToAam(event)) {
            Log.trace("Audience", LOG_SOURCE, "Not processing Analytics response event - AAM forwarding is disabled in configuration.", new Object[0]);
            return;
        }
        String strOptString = DataReader.optString(event.getEventData(), AnalyticsConstants.EventDataKeys.Analytics.ANALYTICS_SERVER_RESPONSE, "");
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.trace("Audience", LOG_SOURCE, "Ignoring Analytics response event - the response is null or empty.", new Object[0]);
            return;
        }
        Log.trace("Audience", LOG_SOURCE, "AAM forwarding is enabled, handling Analytics response: %s", strOptString);
        processResponse(strOptString, event);
        shareStateForEvent(event);
    }

    void handleAudienceRequestContent(Event event) {
        submitSignal(event);
    }

    void handleAudienceRequestIdentity(Event event) {
        HashMap map = new HashMap();
        map.put("aamprofile", this.internalState.getVisitorProfile());
        getApi().dispatch(new Event.Builder("Audience Manager Identities", EventType.AUDIENCEMANAGER, EventSource.RESPONSE_IDENTITY).setEventData(map).inResponseToEvent(event).build());
    }

    void handleLifecycleResponse(Event event) {
        if (serverSideForwardingToAam(event)) {
            Log.trace("Audience", LOG_SOURCE, "Ignoring Lifecycle response event because AAM forwarding is enabled in configuration.", new Object[0]);
        } else if (MapUtils.isNullOrEmpty(event.getEventData())) {
            Log.trace("Audience", LOG_SOURCE, "Ignoring Lifecycle response event with absent or empty event data.", new Object[0]);
        } else {
            submitSignal(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> processResponse(String str, Event event) {
        if (StringUtils.isNullOrEmpty(str)) {
            Log.trace("Audience", LOG_SOURCE, "Unable to process Audience Manager server response - response was null or empty.", new Object[0]);
            return null;
        }
        SharedStateResult sharedStateForExtension = getSharedStateForExtension("com.adobe.module.configuration", event);
        if (sharedStateForExtension == null || sharedStateForExtension.getStatus() == SharedStateStatus.PENDING) {
            Log.trace("Audience", LOG_SOURCE, "Unable to process Audience Manager server response - configuration shared state is pending.", new Object[0]);
            return null;
        }
        int iOptInt = DataReader.optInt(sharedStateForExtension.getValue(), "audience.timeout", 2);
        try {
            JSONObject jSONObject = new JSONObject(str);
            processDestsArray(jSONObject, iOptInt);
            try {
                this.internalState.setUuid(jSONObject.getString(MobileIdentitiesProvider.SharedStateKeys.Audience.UUID));
            } catch (JSONException e) {
                Log.debug("Audience", LOG_SOURCE, "Unable to retrieve UUID from Audience Manager response - %s", e.getLocalizedMessage());
            }
            Map<String, String> mapProcessStuffArray = processStuffArray(jSONObject);
            if (mapProcessStuffArray.size() > 0) {
                Log.trace("Audience", LOG_SOURCE, "Response received from server: %s", mapProcessStuffArray);
            } else {
                Log.trace("Audience", LOG_SOURCE, "Response received from server was empty.", new Object[0]);
            }
            this.internalState.setVisitorProfile(mapProcessStuffArray);
            return mapProcessStuffArray;
        } catch (JSONException e2) {
            Log.warning("Audience", LOG_SOURCE, "Failed to parse response from Audience Manager server - %s", e2.getLocalizedMessage());
            return null;
        }
    }

    private SharedStateResult getSharedStateForExtension(String str, Event event) {
        return getApi().getSharedState(str, event, false, SharedStateResolution.LAST_SET);
    }

    private void shareStateForEvent(Event event) {
        getApi().createSharedState(this.internalState.getStateData(), event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resolveSharedStateForEvent(Event event) {
        SharedStateResolver sharedStateResolver;
        if (event == null || (sharedStateResolver = this.pendingSharedStates.get(event.getUniqueIdentifier())) == null) {
            return;
        }
        sharedStateResolver.resolve(this.internalState.getStateData());
        this.pendingSharedStates.remove(event.getUniqueIdentifier());
    }

    private boolean serverSideForwardingToAam(Event event) {
        SharedStateResult sharedStateForExtension = getSharedStateForExtension("com.adobe.module.configuration", event);
        if (sharedStateForExtension == null || sharedStateForExtension.getStatus() != SharedStateStatus.SET) {
            Log.trace("Audience", LOG_SOURCE, "Attempted to retrieve AAM configuration for server-side forwarding but shared state was not set.", new Object[0]);
            return false;
        }
        return DataReader.optBoolean(sharedStateForExtension.getValue(), AnalyticsConstants.EventDataKeys.Configuration.ANALYTICS_CONFIG_AAMFORWARDING, false);
    }

    private void submitSignal(Event event) {
        Map<String, String> mapOptStringMap;
        Map<String, Object> value = getSharedStateForExtension("com.adobe.module.configuration", event).getValue();
        String strOptString = DataReader.optString(value, "audience.server", (String) null);
        int iOptInt = DataReader.optInt(value, "audience.timeout", 2);
        MobilePrivacyStatus mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(DataReader.optString(value, "global.privacy", AudienceConstants.DEFAULT_PRIVACY_STATUS.getValue()));
        if (StringUtils.isNullOrEmpty(strOptString) || mobilePrivacyStatusFromString == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Audience", LOG_SOURCE, "Dropping Audience hit, AAM server configuration is unavailable or privacy status is opted-out. Dispatching an empty profile.", new Object[0]);
            dispatchAudienceResponseContent(null, event);
            return;
        }
        if (event.getTimestamp() < this.internalState.getLastResetTimestampMillis()) {
            Log.debug("Audience", LOG_SOURCE, "Dropping Audience hit, resetIdentities API was called after this request.", new Object[0]);
            dispatchAudienceResponseContent(null, event);
            return;
        }
        if (mobilePrivacyStatusFromString == MobilePrivacyStatus.UNKNOWN) {
            Log.debug("Audience", LOG_SOURCE, "Dispatching an empty profile - privacy status is unknown.", new Object[0]);
            dispatchAudienceResponseContent(null, event);
        }
        if (this.hitQueue == null) {
            Log.warning("Audience", LOG_SOURCE, "Unable to queue AAM request as Audience Database not initialized.", new Object[0]);
            return;
        }
        SharedStateResolver sharedStateResolverCreatePendingSharedState = getApi().createPendingSharedState(event);
        if (sharedStateResolverCreatePendingSharedState != null) {
            this.pendingSharedStates.put(event.getUniqueIdentifier(), sharedStateResolverCreatePendingSharedState);
        }
        if (EventType.LIFECYCLE.equals(event.getType())) {
            Log.debug("Audience", LOG_SOURCE, "Lifecycle response event found, processing context data.", new Object[0]);
            mapOptStringMap = getLifecycleDataForAudience(DataReader.optStringMap(event.getEventData(), AnalyticsConstants.EventDataKeys.Lifecycle.LIFECYCLE_CONTEXT_DATA, (Map) null));
        } else {
            Map<String, Object> eventData = event.getEventData();
            mapOptStringMap = eventData != null ? DataReader.optStringMap(eventData, "aamtraits", (Map) null) : null;
        }
        String strBuildSignalUrl = buildSignalUrl(strOptString, mapOptStringMap, event);
        Log.debug("Audience", LOG_SOURCE, "Queuing hit for url: %s", strBuildSignalUrl);
        if (strBuildSignalUrl != null) {
            this.hitQueue.queue(new AudienceDataEntity(event, strBuildSignalUrl, iOptInt).toDataEntity());
        } else {
            Log.warning("Audience", LOG_SOURCE, "submitSignal - Dropping request with event id '%s' because URL is invalid.", event.getUniqueIdentifier());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchAudienceResponseContent(Map<String, String> map, Event event) {
        Event eventBuild;
        HashMap<String, Object> map2 = new HashMap<String, Object>(map) { // from class: com.adobe.marketing.mobile.audience.AudienceExtension.1
            final /* synthetic */ Map val$profile;

            {
                this.val$profile = map;
                put("aamprofile", map);
            }
        };
        if (event != null) {
            eventBuild = new Event.Builder("Audience Manager Profile", EventType.AUDIENCEMANAGER, EventSource.RESPONSE_CONTENT).setEventData(map2).inResponseToEvent(event).build();
        } else {
            eventBuild = new Event.Builder("Audience Manager Profile", EventType.AUDIENCEMANAGER, EventSource.RESPONSE_CONTENT).setEventData(map2).build();
        }
        getApi().dispatch(eventBuild);
    }

    private void sendOptOutHit(Map<String, Object> map) {
        String strOptString = DataReader.optString(map, "audience.server", (String) null);
        String uuid = this.internalState.getUuid();
        boolean z = (StringUtils.isNullOrEmpty(strOptString) || StringUtils.isNullOrEmpty(uuid)) ? false : true;
        if (z) {
            String str = getOptOutUrlPrefix(strOptString) + getOptOutUrlSuffix(uuid);
            int iOptInt = DataReader.optInt(map, "audience.timeout", 2);
            ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(str, HttpMethod.GET, null, null, iOptInt, iOptInt), new NetworkCallback() { // from class: com.adobe.marketing.mobile.audience.AudienceExtension$$ExternalSyntheticLambda7
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    AudienceExtension.m333$r8$lambda$rBv34rqojFqLygd2107KpC9Qz0(httpConnecting);
                }
            });
        }
        getApi().dispatch(new Event.Builder("Audience Manager Opt Out Event", EventType.AUDIENCEMANAGER, EventSource.RESPONSE_CONTENT).setEventData(new HashMap<String, Object>(z) { // from class: com.adobe.marketing.mobile.audience.AudienceExtension.2
            final /* synthetic */ boolean val$canSendOptOutHit;

            {
                this.val$canSendOptOutHit = z;
                put("optedouthitsent", Boolean.valueOf(z));
            }
        }).build());
    }

    /* JADX INFO: renamed from: $r8$lambda$rBv34rqoj-FqLygd2107KpC9Qz0, reason: not valid java name */
    public static /* synthetic */ void m333$r8$lambda$rBv34rqojFqLygd2107KpC9Qz0(HttpConnecting httpConnecting) {
        if (httpConnecting == null) {
            Log.trace("Audience", LOG_SOURCE, "sendOptOutHit - Failed to send the opt-out hit because the connection is null (network is offline).", new Object[0]);
            return;
        }
        if (httpConnecting.getResponseCode() == 200) {
            Log.trace("Audience", LOG_SOURCE, "Successfully sent the optOut hit.", new Object[0]);
        } else {
            Log.trace("Audience", LOG_SOURCE, "Failed to send the optOut hit with connection status (%s).", Integer.valueOf(httpConnecting.getResponseCode()));
        }
        httpConnecting.close();
    }

    private String getOptOutUrlPrefix(String str) {
        return String.format("https://%s/demoptout.jpg?", str);
    }

    private String getOptOutUrlSuffix(String str) {
        return String.format("d_uuid=%s", str);
    }

    private HashMap<String, String> getLifecycleDataForAudience(Map<String, String> map) {
        HashMap<String, String> map2 = new HashMap<>();
        if (MapUtils.isNullOrEmpty(map)) {
            return map2;
        }
        HashMap map3 = new HashMap(map);
        for (Map.Entry<String, String> entry : AudienceConstants.MAP_TO_CONTEXT_DATA_KEYS.entrySet()) {
            String str = map3.get(entry.getKey());
            if (!StringUtils.isNullOrEmpty(str)) {
                map2.put(entry.getValue(), str);
                map3.remove(entry.getKey());
            }
        }
        map2.putAll(map3);
        return map2;
    }

    private String buildSignalUrl(String str, Map<String, String> map, Event event) {
        URLBuilder uRLBuilderAddPath = new URLBuilder().enableSSL(true).setServer(str).addPath(TextModalViewModel.CODE_POINT_EVENT);
        String customUrlVariables = getCustomUrlVariables(map);
        URLBuilder.EncodeType encodeType = URLBuilder.EncodeType.NONE;
        return uRLBuilderAddPath.addQuery(customUrlVariables, encodeType).addQuery(getDataProviderUrlVariables(event), encodeType).addQuery(getPlatformSuffix(), encodeType).addQuery("d_dst=1", encodeType).addQuery("d_rtbd=json", encodeType).build();
    }

    private String getCustomUrlVariables(Map<String, String> map) {
        if (MapUtils.isNullOrEmpty(map)) {
            Log.debug("Audience", LOG_SOURCE, "No data found converting customer data for URL parameters.", new Object[0]);
            return "";
        }
        StringBuilder sb = new StringBuilder(StreamSearcher.MAX_PATTERN_LENGTH);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!StringUtils.isNullOrEmpty(key) && !StringUtils.isNullOrEmpty(value)) {
                if (sb.length() != 0) {
                    sb.append("&");
                }
                sb.append("c_");
                sb.append(UrlUtils.urlEncode(key.replace(".", "_")));
                sb.append("=");
                sb.append(UrlUtils.urlEncode(value));
            }
        }
        return sb.toString();
    }

    private String getDataProviderUrlVariables(Event event) {
        SharedStateResult sharedStateForExtension = getSharedStateForExtension("com.adobe.module.identity", event);
        Map<String, Object> value = sharedStateForExtension != null ? sharedStateForExtension.getValue() : null;
        SharedStateResult sharedStateForExtension2 = getSharedStateForExtension("com.adobe.module.configuration", event);
        Map<String, Object> value2 = sharedStateForExtension2 != null ? sharedStateForExtension2.getValue() : null;
        StringBuilder sb = new StringBuilder(StreamSearcher.MAX_PATTERN_LENGTH);
        if (value != null) {
            String strOptString = DataReader.optString(value, "mid", (String) null);
            String strOptString2 = DataReader.optString(value, "blob", (String) null);
            String strOptString3 = DataReader.optString(value, AnalyticsConstants.EventDataKeys.Identity.VISITOR_ID_LOCATION_HINT, (String) null);
            if (!StringUtils.isNullOrEmpty(strOptString)) {
                sb.append(serializeKeyValuePair("d_mid", strOptString));
            }
            if (!StringUtils.isNullOrEmpty(strOptString2)) {
                sb.append(serializeKeyValuePair("d_blob", strOptString2));
            }
            if (!StringUtils.isNullOrEmpty(strOptString3)) {
                sb.append(serializeKeyValuePair("dcs_region", strOptString3));
            }
            String strGenerateCustomerVisitorIdString = generateCustomerVisitorIdString(DataReader.optTypedListOfMap(Object.class, value, "visitoridslist", (List) null));
            if (!StringUtils.isNullOrEmpty(strGenerateCustomerVisitorIdString)) {
                sb.append(strGenerateCustomerVisitorIdString);
            }
        }
        if (value2 != null) {
            String strOptString4 = DataReader.optString(value2, "experienceCloud.org", (String) null);
            if (!StringUtils.isNullOrEmpty(strOptString4)) {
                sb.append(serializeKeyValuePair("d_orgid", strOptString4));
            }
        }
        AudienceState audienceState = this.internalState;
        if (audienceState != null) {
            String uuid = audienceState.getUuid();
            if (!StringUtils.isNullOrEmpty(uuid)) {
                sb.append(serializeKeyValuePair("d_uuid", uuid));
            }
        }
        return sb.length() > 0 ? sb.substring(1) : "";
    }

    private String generateCustomerVisitorIdString(List<Map<String, Object>> list) {
        if (list == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map<String, Object> map : list) {
            if (map != null) {
                sb.append(serializeKeyValuePair("d_cid_ic", DataReader.optString(map, AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID_TYPE, (String) null)));
                String strUrlEncode = UrlUtils.urlEncode(DataReader.optString(map, AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID, (String) null));
                if (!StringUtils.isNullOrEmpty(strUrlEncode)) {
                    sb.append("%01");
                    sb.append(strUrlEncode);
                }
                sb.append("%01");
                sb.append(DataReader.optInt(map, AnalyticsConstants.EventDataKeys.Identity.VisitorID.STATE, 0));
            }
        }
        return sb.toString();
    }

    private String getPlatformSuffix() {
        DeviceInforming deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
        if (deviceInfoService == null) {
            return "d_ptfm=java";
        }
        String canonicalPlatformName = deviceInfoService.getCanonicalPlatformName();
        return "d_ptfm=" + (StringUtils.isNullOrEmpty(canonicalPlatformName) ? "java" : canonicalPlatformName);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    private void processDestsArray(JSONObject jSONObject, int i) {
        int i2;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("dests");
            int i3 = 0;
            while (i3 < jSONArray.length()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                if (jSONObject2.length() == 0) {
                    i2 = i;
                } else {
                    String strOptString = jSONObject2.optString(AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, "");
                    if (StringUtils.isNullOrEmpty(strOptString)) {
                        i2 = i;
                    } else {
                        i2 = i;
                        ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(strOptString, HttpMethod.GET, null, null, i2, i), new NetworkCallback() { // from class: com.adobe.marketing.mobile.audience.AudienceExtension$$ExternalSyntheticLambda6
                            @Override // com.adobe.marketing.mobile.services.NetworkCallback
                            public final void call(HttpConnecting httpConnecting) {
                                AudienceExtension.$r8$lambda$ZOeslLYk_Kh8kkHWvdM7iupy12g(httpConnecting);
                            }
                        });
                    }
                }
                i3++;
                i = i2;
            }
        } catch (JSONException unused) {
            Log.trace("Audience", LOG_SOURCE, "No destinations ('dests') in response.", new Object[0]);
        }
    }

    public static /* synthetic */ void $r8$lambda$ZOeslLYk_Kh8kkHWvdM7iupy12g(HttpConnecting httpConnecting) {
        if (httpConnecting == null) {
            Log.trace("Audience", LOG_SOURCE, "processDestsArray - Failed to forward destinations because the connection is null (network is offline).", new Object[0]);
            return;
        }
        if (httpConnecting.getResponseCode() == 200) {
            Log.trace("Audience", LOG_SOURCE, "Successfully forwarded 'dest'.", new Object[0]);
        } else {
            Log.trace("Audience", LOG_SOURCE, "Failed to process dest - connection status \"%s\".", Integer.valueOf(httpConnecting.getResponseCode()));
        }
        httpConnecting.close();
    }

    private Map<String, String> processStuffArray(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("stuff");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2 != null && jSONObject2.length() != 0) {
                    String strOptString = jSONObject2.optString("cn", "");
                    String strOptString2 = jSONObject2.optString("cv", "");
                    if (strOptString.isEmpty()) {
                        continue;
                    } else {
                        map.put(strOptString, strOptString2);
                    }
                }
            }
            return map;
        } catch (JSONException unused) {
            Log.trace("Audience", LOG_SOURCE, "No 'stuff' array in response.", new Object[0]);
            return map;
        }
    }

    private String serializeKeyValuePair(String str, String str2) {
        if (StringUtils.isNullOrEmpty(str) || str2 == null) {
            return null;
        }
        return "&" + str + "=" + str2;
    }

    private void deleteDeprecatedV1HitDatabase() {
        SQLiteUtils.deleteDBFromCacheDir("ADBMobileAAM.sqlite");
    }
}
