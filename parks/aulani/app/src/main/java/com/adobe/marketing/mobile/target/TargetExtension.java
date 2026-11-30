package com.adobe.marketing.mobile.target;

import android.content.Context;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.Target;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.ui.UIService;
import com.adobe.marketing.mobile.services.uri.UriOpening;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.disney.id.android.Guest;
import com.disney.wdpro.commons.deeplink.DeepLinkEEC;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class TargetExtension extends Extension {
    private static final String CLASS_NAME = "TargetExtension";
    private static final String TARGET_EVENT_DISPATCH_MESSAGE = "Dispatching - Target response content event";
    private final Context context;
    private final DeviceInforming deviceInfoService;
    private final Networking networkService;
    private final TargetPreviewManager targetPreviewManager;
    private final TargetRequestBuilder targetRequestBuilder;
    private final TargetResponseParser targetResponseParser;
    private final TargetState targetState;
    private final UIService uiService;
    private final UriOpening uriService;

    protected TargetExtension(ExtensionApi extensionApi) {
        this(extensionApi, null, null, null, null);
    }

    protected TargetExtension(ExtensionApi extensionApi, TargetState targetState, TargetPreviewManager targetPreviewManager, TargetRequestBuilder targetRequestBuilder, TargetResponseParser targetResponseParser) {
        super(extensionApi);
        this.deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.Target.DATASTORE_NAME);
        Networking networkService = ServiceProvider.getInstance().getNetworkService();
        this.networkService = networkService;
        UIService uIService = ServiceProvider.getInstance().getUIService();
        this.uiService = uIService;
        UriOpening uriService = ServiceProvider.getInstance().getUriService();
        this.uriService = uriService;
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        this.context = applicationContext;
        this.targetState = targetState == null ? new TargetState(namedCollection) : targetState;
        this.targetPreviewManager = targetPreviewManager == null ? new TargetPreviewManager(networkService, uIService, uriService, applicationContext) : targetPreviewManager;
        this.targetRequestBuilder = targetRequestBuilder == null ? getRequestBuilder() : targetRequestBuilder;
        this.targetResponseParser = targetResponseParser == null ? new TargetResponseParser() : targetResponseParser;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return MobileIdentitiesProvider.SharedStateKeys.Target.EXTENSION_NAME;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Target";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return Target.extensionVersion();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        this.targetState.updateConfigurationSharedState(retrieveConfigurationSharedState(event));
        return this.targetState.getStoredConfigurationSharedState() != null;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        getApi().registerEventListener(EventType.TARGET, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda5
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleTargetRequestContentEvent(event);
            }
        });
        getApi().registerEventListener(EventType.TARGET, EventSource.REQUEST_RESET, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda6
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleTargetRequestResetEvent(event);
            }
        });
        getApi().registerEventListener(EventType.TARGET, EventSource.REQUEST_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda7
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleTargetRequestIdentityEvent(event);
            }
        });
        getApi().registerEventListener(EventType.GENERIC_DATA, EventSource.OS, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda8
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleGenericDataOSEvent(event);
            }
        });
        getApi().registerEventListener(EventType.CONFIGURATION, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda9
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleConfigurationResponseContentEvent(event);
            }
        });
    }

    void handleTargetRequestContentEvent(Event event) {
        if (TargetUtils.isNullOrEmpty(event.getEventData())) {
            Log.warning("Target", CLASS_NAME, "handleTargetRequestContentEvent - Failed to process Target request content event, event data is null/ empty.", new Object[0]);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        if (DataReader.optBoolean(eventData, "israwevent", false)) {
            handleRawRequest(event);
            return;
        }
        if (eventData.containsKey("prefetch")) {
            try {
                List list = (List) eventData.get("prefetch");
                if (TargetUtils.isNullOrEmpty(list)) {
                    Log.warning("Target", CLASS_NAME, "handleTargetRequestContentEvent -Failed to retrieve Target Prefetch list (%s)", "Empty or null prefetch requests list");
                    dispatchMboxPrefetchResult("Empty or null prefetch requests list", event);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    TargetPrefetch targetPrefetchFromEventData = TargetPrefetch.fromEventData((Map) it.next());
                    if (targetPrefetchFromEventData != null) {
                        arrayList.add(targetPrefetchFromEventData);
                    }
                }
                handleMboxPrefetch(arrayList, event);
                return;
            } catch (ClassCastException e) {
                Log.warning("Target", CLASS_NAME, "handleTargetRequestContentEvent -  Failed to get TargetExtension Prefetch list from event data, %s", e);
                return;
            }
        }
        if (eventData.containsKey("request")) {
            try {
                List list2 = (List) eventData.get("request");
                if (TargetUtils.isNullOrEmpty(list2)) {
                    Log.warning("Target", CLASS_NAME, "handleTargetRequestContentEvent -Failed to retrieve Target location content (%s)", "No valid Target Request found.");
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    TargetRequest targetRequestFromEventData = TargetRequest.fromEventData((Map) it2.next());
                    if (targetRequestFromEventData != null) {
                        arrayList2.add(targetRequestFromEventData);
                    }
                }
                loadRequests(arrayList2, event);
                return;
            } catch (ClassCastException e2) {
                Log.warning("Target", CLASS_NAME, "handleTargetRequestContentEvent -  Failed to get Target Request list from event data, %s", e2);
                return;
            }
        }
        if (DataReader.optBoolean(eventData, "islocationdisplayed", false)) {
            handleLocationsDisplayed(event);
            return;
        }
        if (DataReader.optBoolean(eventData, "islocationclicked", false)) {
            handleLocationClicked(event);
            return;
        }
        String strOptString = DataReader.optString(eventData, "restartdeeplink", null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            return;
        }
        setPreviewRestartDeepLink(strOptString);
    }

    void handleTargetRequestResetEvent(Event event) {
        if (TargetUtils.isNullOrEmpty(event.getEventData())) {
            Log.warning("Target", CLASS_NAME, "handleTargetRequestResetEvent - Failed to process Target request content event, event data is null/ empty.", new Object[0]);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        if (DataReader.optBoolean(eventData, "resetexperience", false)) {
            resetIdentity(event);
        } else if (DataReader.optBoolean(eventData, "clearcache", false)) {
            this.targetState.clearPrefetchedMboxes();
        }
    }

    void handleTargetRequestIdentityEvent(Event event) {
        Map<String, Object> eventData = event.getEventData();
        if (TargetUtils.isNullOrEmpty(eventData)) {
            dispatchIdentity(event);
            return;
        }
        if (eventData.containsKey(MobileIdentitiesProvider.SharedStateKeys.Target.THIRD_PARTY_ID)) {
            setThirdPartyIdInternal(DataReader.optString(eventData, MobileIdentitiesProvider.SharedStateKeys.Target.THIRD_PARTY_ID, null));
            getApi().createSharedState(this.targetState.generateSharedState(), event);
        } else if (eventData.containsKey(MobileIdentitiesProvider.SharedStateKeys.Target.TNT_ID)) {
            setTntIdInternal(DataReader.optString(eventData, MobileIdentitiesProvider.SharedStateKeys.Target.TNT_ID, null));
            getApi().createSharedState(this.targetState.generateSharedState(), event);
        } else if (eventData.containsKey("sessionid")) {
            setSessionId(DataReader.optString(eventData, "sessionid", null));
        }
    }

    void handleGenericDataOSEvent(Event event) {
        if (TargetUtils.isNullOrEmpty(event.getEventData())) {
            Log.warning("Target", CLASS_NAME, "handleGenericDataOSEvent - Failed to process Generic os event, event data is null/ empty.", new Object[0]);
            return;
        }
        String strOptString = DataReader.optString(event.getEventData(), DeepLinkEEC.DEEPLINK, null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            return;
        }
        setupPreviewMode(strOptString);
    }

    void handleConfigurationResponseContentEvent(Event event) {
        Log.trace("Target", CLASS_NAME, "handleConfigurationResponse - event %s type: %s source: %s ", event.getName(), event.getType(), event.getSource());
        if (this.targetState.getMobilePrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Target", CLASS_NAME, "handleConfigurationResponse - Clearing saved identities", new Object[0]);
            resetIdentity();
            getApi().createSharedState(this.targetState.generateSharedState(), event);
        }
    }

    void setPreviewRestartDeepLink(String str) {
        this.targetPreviewManager.setRestartDeepLink(str);
    }

    void handleRawRequest(final Event event) {
        String string;
        Log.trace("Target", CLASS_NAME, "Processing the raw Target request - event %s type: %s source: %s ", event.getName(), event.getType(), event.getSource());
        Map<String, Object> eventData = event.getEventData();
        try {
            Map<String, Object> typedMap = DataReader.getTypedMap(Object.class, eventData, "id");
            Map<String, Object> typedMap2 = DataReader.getTypedMap(Object.class, eventData, "context");
            Map<String, Object> typedMap3 = DataReader.getTypedMap(Object.class, eventData, "experienceCloud");
            Map<String, Object> typedMap4 = DataReader.getTypedMap(Object.class, eventData, "execute");
            Map<String, Object> typedMap5 = DataReader.getTypedMap(Object.class, eventData, "prefetch");
            List<Map<String, Object>> typedListOfMap = DataReader.getTypedListOfMap(Object.class, eventData, "notifications");
            boolean z = (typedMap5 == null && typedMap4 == null) ? false : true;
            if (this.networkService == null) {
                Log.error("Target", CLASS_NAME, "handleRawRequest - (%s)", "Unable to send target request, Network service is not available");
                dispatchTargetRawResponseIfNeeded(z, null, event);
                return;
            }
            if (this.targetRequestBuilder == null) {
                Log.error("Target", CLASS_NAME, "handleRawRequest - (%s)", "Couldn't initialize the target request builder for this request");
                dispatchTargetRawResponseIfNeeded(z, null, event);
                return;
            }
            String propertyToken = this.targetState.getPropertyToken();
            if (StringUtils.isNullOrEmpty(propertyToken)) {
                Map typedMap6 = DataReader.getTypedMap(Object.class, eventData, "property");
                if (!TargetUtils.isNullOrEmpty((Map<?, ?>) typedMap6)) {
                    propertyToken = DataReader.optString(typedMap6, "token", "");
                }
            }
            String str = propertyToken;
            long environmentId = this.targetState.getEnvironmentId();
            if (environmentId == 0) {
                environmentId = DataReader.optLong(eventData, "environmentId", 0L);
            }
            String strPrepareForTargetRequest = prepareForTargetRequest();
            if (strPrepareForTargetRequest != null) {
                Log.warning("Target", CLASS_NAME, "handleRawRequest - ", strPrepareForTargetRequest);
                dispatchTargetRawResponseIfNeeded(z, null, event);
                return;
            }
            final boolean z2 = z;
            JSONObject requestPayload = this.targetRequestBuilder.getRequestPayload(this.targetRequestBuilder.getDefaultJsonObject(typedMap, typedMap2, typedMap3, environmentId, retrieveIdentitySharedState(event)), typedMap5, typedMap4, typedListOfMap, str);
            if (JSONUtils.isNullOrEmpty(requestPayload)) {
                Log.warning("Target", CLASS_NAME, "handleRawRequest - Cannot send raw Target request, payload json is null or empty.", new Object[0]);
                dispatchTargetRawResponseIfNeeded(z2, null, event);
                return;
            }
            Map<String, Object> mapRetrieveEventHubSharedState = retrieveEventHubSharedState(event);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("X-EXC-SDK", getSdkInfo(mapRetrieveEventHubSharedState));
            map.put("X-EXC-SDK-Version", getSdkVersion(mapRetrieveEventHubSharedState));
            String targetRequestUrl = getTargetRequestUrl();
            if (requestPayload instanceof JSONObject) {
                JSONObject jSONObject = requestPayload;
                string = JSONObjectInstrumentation.toString(requestPayload);
            } else {
                string = requestPayload.toString();
            }
            byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
            int networkTimeout = this.targetState.getNetworkTimeout();
            NetworkRequest networkRequest = new NetworkRequest(targetRequestUrl, HttpMethod.POST, bytes, map, networkTimeout, networkTimeout);
            Log.debug("Target", "handleRawRequest - Target request was sent with url %s, body %s", targetRequestUrl, string);
            this.networkService.connectAsync(networkRequest, new NetworkCallback() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda4
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    this.f$0.m192x7f440100(z2, event, httpConnecting);
                }
            });
        } catch (DataReaderException e) {
            Log.debug("Target", CLASS_NAME, "handleRawRequest - Cannot process the raw Target request, the provided request data is invalid (%s).", e.getMessage());
        }
    }

    void handleMboxPrefetch(List<TargetPrefetch> list, Event event) {
        Log.trace("Target", CLASS_NAME, "handleMboxPrefetch - Prefetched mbox event details - event %s type: %s source: %s ", event.getName(), event.getType(), event.getSource());
        if (inPreviewMode()) {
            Log.warning("Target", CLASS_NAME, "Target prefetch can't be used while in preview mode", new Object[0]);
            dispatchMboxPrefetchResult("Target prefetch can't be used while in preview mode", event);
        } else {
            prefetchMboxContent(list, TargetParameters.fromEventData(DataReader.optTypedMap(Object.class, event.getEventData(), "targetparams", null)), retrieveLifecycleSharedState(event), retrieveIdentitySharedState(event), event);
        }
    }

    void loadRequests(List<TargetRequest> list, Event event) {
        Log.trace("Target", CLASS_NAME, "loadRequests - event %s type: %s source: %s ", event.getName(), event.getType(), event.getSource());
        batchRequests(list, TargetParameters.fromEventData(DataReader.optTypedMap(Object.class, event.getEventData(), "targetparams", null)), retrieveLifecycleSharedState(event), retrieveIdentitySharedState(event), event);
    }

    void handleLocationsDisplayed(final Event event) {
        TargetExtension targetExtension;
        Log.trace("Target", CLASS_NAME, "handleLocationsDisplayed - event %s type: %s source: %s ", event.getName(), event.getType(), event.getSource());
        String strPrepareForTargetRequest = prepareForTargetRequest();
        if (strPrepareForTargetRequest != null) {
            Log.debug("Target", CLASS_NAME, "Unable to send display notification: %s", strPrepareForTargetRequest);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        List<String> listOptStringList = DataReader.optStringList(eventData, "names", null);
        if (TargetUtils.isNullOrEmpty(listOptStringList)) {
            Log.warning("Target", CLASS_NAME, "Location displayed unsuccessful (%s) ", "MboxNames List is either null or empty");
            return;
        }
        TargetParameters targetParametersFromEventData = TargetParameters.fromEventData(DataReader.optTypedMap(Object.class, eventData, "targetparams", null));
        Map<String, Object> mapRetrieveLifecycleSharedState = retrieveLifecycleSharedState(event);
        Map<String, Object> mapRetrieveIdentitySharedState = retrieveIdentitySharedState(event);
        for (String str : listOptStringList) {
            if (!StringUtils.isNullOrEmpty(str) && !this.targetState.getLoadedMbox().containsKey(str)) {
                if (!this.targetState.getPrefetchedMbox().containsKey(str)) {
                    targetExtension = this;
                    Log.debug("Target", CLASS_NAME, "Unable to send display notification: %sNo cached mbox found for %s", str);
                } else {
                    JSONObject jSONObject = this.targetState.getPrefetchedMbox().get(str);
                    targetExtension = this;
                    if (!targetExtension.addDisplayNotification(str, jSONObject, targetParametersFromEventData, mapRetrieveLifecycleSharedState, event.getTimestamp())) {
                        Log.debug("Target", CLASS_NAME, "handleLocationsDisplayed - %s mBox not added for display notification.", str);
                    } else {
                        targetExtension.dispatchAnalyticsForTargetRequest(targetExtension.targetResponseParser.getAnalyticsForTargetPayload(jSONObject, targetExtension.targetState.getSessionId()));
                    }
                }
                this = targetExtension;
            }
        }
        final TargetExtension targetExtension2 = this;
        if (targetExtension2.targetState.getNotifications().isEmpty()) {
            Log.debug("Target", CLASS_NAME, "handleLocationsDisplayed - No display notifications are available to send", new Object[0]);
        } else {
            targetExtension2.sendTargetRequest(null, null, targetParametersFromEventData, mapRetrieveLifecycleSharedState, mapRetrieveIdentitySharedState, event, new NetworkCallback() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda1
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    this.f$0.m191x7c3ad9d(event, httpConnecting);
                }
            });
        }
    }

    void handleLocationClicked(final Event event) {
        JSONObject jSONObject;
        Log.trace("Target", CLASS_NAME, "handleLocationClicked - event %s type: %s source: %s ", event.getName(), event.getType(), event.getSource());
        String strPrepareForTargetRequest = prepareForTargetRequest();
        if (strPrepareForTargetRequest != null) {
            Log.warning("Target", CLASS_NAME, "Unable to send click notification: " + strPrepareForTargetRequest, new Object[0]);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        if (TargetUtils.isNullOrEmpty(eventData)) {
            Log.error("Target", CLASS_NAME, "Location clicked unsuccessful, event data is null or empty ", new Object[0]);
            return;
        }
        String strOptString = DataReader.optString(eventData, "name", null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.error("Target", CLASS_NAME, "Location clicked unsuccessful MboxName is either null or empty", new Object[0]);
            return;
        }
        if (this.targetState.getPrefetchedMbox().containsKey(strOptString)) {
            jSONObject = this.targetState.getPrefetchedMbox().get(strOptString);
        } else {
            if (!this.targetState.getLoadedMbox().containsKey(strOptString)) {
                Log.warning("Target", CLASS_NAME, "Unable to send click notification: No cached mbox found for %s", strOptString);
                return;
            }
            jSONObject = this.targetState.getLoadedMbox().get(strOptString);
        }
        JSONObject clickMetric = this.targetResponseParser.getClickMetric(jSONObject);
        if (clickMetric == null) {
            Log.warning("Target", "Unable to send click notification: No click metric found on mbox: %s", strOptString, new Object[0]);
            return;
        }
        TargetParameters targetParametersFromEventData = TargetParameters.fromEventData(DataReader.optTypedMap(Object.class, eventData, "targetparams", null));
        Map<String, Object> mapRetrieveLifecycleSharedState = retrieveLifecycleSharedState(event);
        Map<String, Object> mapRetrieveIdentitySharedState = retrieveIdentitySharedState(event);
        if (!addClickedNotificationToList(jSONObject, targetParametersFromEventData, mapRetrieveLifecycleSharedState, event.getTimestamp())) {
            Log.debug("Target", CLASS_NAME, "handleLocationClicked - %s mBox not added for click notification", strOptString);
            return;
        }
        Map<String, String> analyticsForTargetPayload = this.targetResponseParser.getAnalyticsForTargetPayload(clickMetric);
        if (!TargetUtils.isNullOrEmpty(analyticsForTargetPayload)) {
            dispatchAnalyticsForTargetRequest(this.targetResponseParser.preprocessAnalyticsForTargetPayload(analyticsForTargetPayload, this.targetState.getSessionId()));
        }
        sendTargetRequest(null, null, targetParametersFromEventData, mapRetrieveLifecycleSharedState, mapRetrieveIdentitySharedState, event, new NetworkCallback() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                this.f$0.m190x5d279f83(event, httpConnecting);
            }
        });
    }

    void resetIdentity(Event event) {
        resetIdentity();
        getApi().createSharedState(this.targetState.generateSharedState(), event);
    }

    private String prepareForTargetRequest() {
        if (this.targetState.getClientCode().isEmpty()) {
            Log.debug("Target", CLASS_NAME, "prepareForTargetRequest - TargetRequest preparation failed because (%s)", "Missing client code");
            return "Missing client code";
        }
        if (this.targetState.getMobilePrivacyStatus() == MobilePrivacyStatus.OPT_IN) {
            return null;
        }
        Log.debug("Target", CLASS_NAME, "prepareForTargetRequest - TargetRequest preparation failed because (%s)", "Privacy status is not opted in");
        return "Privacy status is not opted in";
    }

    private String getTargetRequestUrl() {
        if (!this.targetState.getTargetServer().isEmpty()) {
            return String.format("https://%s/rest/v1/delivery/?client=%s&sessionId=%s", this.targetState.getTargetServer(), this.targetState.getClientCode(), this.targetState.getSessionId());
        }
        String edgeHost = this.targetState.getEdgeHost();
        if (StringUtils.isNullOrEmpty(edgeHost)) {
            edgeHost = String.format("%s.tt.omtrdc.net", this.targetState.getClientCode());
        }
        return String.format("https://%s/rest/v1/delivery/?client=%s&sessionId=%s", edgeHost, this.targetState.getClientCode(), this.targetState.getSessionId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processTargetRawResponse, reason: merged with bridge method [inline-methods] */
    public void m192x7f440100(HttpConnecting httpConnecting, boolean z, Event event) {
        if (httpConnecting == null) {
            Log.debug("Target", CLASS_NAME, "processTargetRawResponse - (%s)", "Unable to open connection");
            dispatchTargetRawResponseIfNeeded(z, null, event);
            return;
        }
        try {
            JSONObject responseToJson = this.targetResponseParser.parseResponseToJson(httpConnecting);
            int responseCode = httpConnecting.getResponseCode();
            httpConnecting.close();
            if (responseToJson == null) {
                Log.debug("Target", CLASS_NAME, "processTargetRawResponse - (%s)Null response Json", new Object[0]);
                dispatchTargetRawResponseIfNeeded(z, null, event);
                return;
            }
            if (responseCode != 200) {
                Log.warning("Target", CLASS_NAME, "processTargetRawResponse - Received Target response with connection code: " + responseCode, new Object[0]);
                String errorMessage = this.targetResponseParser.getErrorMessage(responseToJson);
                if (!StringUtils.isNullOrEmpty(errorMessage)) {
                    Log.warning("Target", CLASS_NAME, "Errors returned in Target response: " + errorMessage, new Object[0]);
                }
                dispatchTargetRawResponseIfNeeded(z, null, event);
                return;
            }
            this.targetState.updateSessionTimestamp(false);
            setTntIdInternal(this.targetResponseParser.getTntId(responseToJson));
            this.targetState.updateEdgeHost(this.targetResponseParser.getEdgeHost(responseToJson));
            getApi().createSharedState(this.targetState.generateSharedState(), event);
            dispatchTargetRawResponseIfNeeded(z, JSONUtils.toMap(responseToJson), event);
        } catch (JSONException unused) {
            Log.debug("Target", CLASS_NAME, "processTargetRawResponse - (%s)Null response Json", new Object[0]);
            dispatchTargetRawResponseIfNeeded(z, null, event);
        }
    }

    private void prefetchMboxContent(List<TargetPrefetch> list, TargetParameters targetParameters, Map<String, Object> map, Map<String, Object> map2, final Event event) {
        if (TargetUtils.isNullOrEmpty(list)) {
            Log.warning("Target", CLASS_NAME, "prefetchMboxContent - Unable to prefetch mbox content, Error %s", "Empty or null prefetch requests list");
            dispatchMboxPrefetchResult("Empty or null prefetch requests list", event);
            return;
        }
        String strPrepareForTargetRequest = prepareForTargetRequest();
        if (strPrepareForTargetRequest != null) {
            Log.warning("Target", CLASS_NAME, "prefetchMboxContent - Unable to prefetch mbox content, Error %s", strPrepareForTargetRequest);
            dispatchMboxPrefetchResult(strPrepareForTargetRequest, event);
        } else {
            String strSendTargetRequest = sendTargetRequest(null, list, targetParameters, map, map2, event, new NetworkCallback() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda3
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    this.f$0.m193x81faf7e(event, httpConnecting);
                }
            });
            if (StringUtils.isNullOrEmpty(strSendTargetRequest)) {
                return;
            }
            dispatchMboxPrefetchResult(strSendTargetRequest, event);
        }
    }

    /* JADX INFO: renamed from: lambda$prefetchMboxContent$3$com-adobe-marketing-mobile-target-TargetExtension, reason: not valid java name */
    /* synthetic */ void m193x81faf7e(Event event, HttpConnecting httpConnecting) {
        if (httpConnecting == null) {
            Log.warning("Target", CLASS_NAME, "prefetchMboxContent - Unable to prefetch mbox content, Error %s", "Unable to open connection");
            dispatchMboxPrefetchResult("Unable to open connection", event);
            return;
        }
        JSONObject responseToJson = this.targetResponseParser.parseResponseToJson(httpConnecting);
        String errorMessage = this.targetResponseParser.getErrorMessage(responseToJson);
        int responseCode = httpConnecting.getResponseCode();
        httpConnecting.close();
        if (responseToJson == null) {
            Log.debug("Target", CLASS_NAME, "prefetchMboxContent - (%s)Null response Json", new Object[0]);
            dispatchMboxPrefetchResult(String.format("%s %s", "Null response Json", errorMessage), event);
            return;
        }
        if (!StringUtils.isNullOrEmpty(errorMessage)) {
            if (errorMessage.contains("Notification")) {
                this.targetState.clearNotifications();
            }
            Log.error("Target", CLASS_NAME, "Errors returned in Target response: " + errorMessage, new Object[0]);
            dispatchMboxPrefetchResult("Errors returned in Target response: " + errorMessage, event);
            return;
        }
        if (responseCode != 200) {
            Log.warning("Target", CLASS_NAME, "prefetchMboxContent - Unable to prefetch mbox content, Error %s", "Errors returned in Target response: " + responseCode);
            dispatchMboxPrefetchResult("Errors returned in Target response: ", event);
            return;
        }
        this.targetState.clearNotifications();
        this.targetState.updateSessionTimestamp(false);
        setTntIdInternal(this.targetResponseParser.getTntId(responseToJson));
        this.targetState.updateEdgeHost(this.targetResponseParser.getEdgeHost(responseToJson));
        getApi().createSharedState(this.targetState.generateSharedState(), event);
        Map<String, JSONObject> mapExtractPrefetchedMboxes = this.targetResponseParser.extractPrefetchedMboxes(responseToJson);
        if (TargetUtils.isNullOrEmpty(mapExtractPrefetchedMboxes)) {
            Log.debug("Target", CLASS_NAME, "No prefetch mbox content in Target response", new Object[0]);
            dispatchMboxPrefetchResult("No prefetch mbox content in Target response", event);
        } else {
            this.targetState.mergePrefetchedMboxJson(mapExtractPrefetchedMboxes);
            this.targetState.removeDuplicateLoadedMboxes();
            Log.debug("Target", CLASS_NAME, "prefetchMboxContent - Current cached mboxes : %s, size: %d", Arrays.toString(this.targetState.getPrefetchedMbox().keySet().toArray()), Integer.valueOf(this.targetState.getPrefetchedMbox().size()));
            dispatchMboxPrefetchResult(null, event);
        }
    }

    private String sendTargetRequest(List<TargetRequest> list, List<TargetPrefetch> list2, TargetParameters targetParameters, Map<String, Object> map, Map<String, Object> map2, Event event, NetworkCallback networkCallback) {
        String strOptString;
        if (this.networkService == null) {
            Log.error("Target", CLASS_NAME, "Unable to send target request, Network service is not available", new Object[0]);
            return "Unable to send target request, Network service is not available";
        }
        if (this.targetRequestBuilder == null) {
            Log.error("Target", CLASS_NAME, "Couldn't initialize the target request builder for this request", new Object[0]);
            return "Couldn't initialize the target request builder for this request";
        }
        Map<String, String> lifecycleDataForTarget = getLifecycleDataForTarget(map);
        if (!StringUtils.isNullOrEmpty(this.targetState.getPropertyToken())) {
            strOptString = this.targetState.getPropertyToken();
        } else {
            strOptString = DataReader.optString(event.getEventData(), "at_property", "");
        }
        JSONObject requestPayload = this.targetRequestBuilder.getRequestPayload(list2, list, targetParameters, this.targetState.getNotifications(), strOptString, map2, lifecycleDataForTarget);
        if (JSONUtils.isNullOrEmpty(requestPayload)) {
            Log.error("Target", CLASS_NAME, "sendTargetRequest - Unable to send target request, Payload json is (%s)", requestPayload == null ? NewRelicUtils.NULL_STRING : "empty");
            return "Failed to generate the Target request payload";
        }
        Map<String, Object> mapRetrieveEventHubSharedState = retrieveEventHubSharedState(event);
        HashMap map3 = new HashMap();
        map3.put("Content-Type", "application/json");
        map3.put("X-EXC-SDK", getSdkInfo(mapRetrieveEventHubSharedState));
        map3.put("X-EXC-SDK-Version", getSdkVersion(mapRetrieveEventHubSharedState));
        int networkTimeout = this.targetState.getNetworkTimeout();
        String targetRequestUrl = getTargetRequestUrl();
        String string = !(requestPayload instanceof JSONObject) ? requestPayload.toString() : JSONObjectInstrumentation.toString(requestPayload);
        NetworkRequest networkRequest = new NetworkRequest(targetRequestUrl, HttpMethod.POST, string.getBytes(StandardCharsets.UTF_8), map3, networkTimeout, networkTimeout);
        Log.debug("Target", CLASS_NAME, "sendTargetRequest - Target request was sent with url %s, body %s", targetRequestUrl, string);
        this.networkService.connectAsync(networkRequest, networkCallback);
        return null;
    }

    private void batchRequests(List<TargetRequest> list, TargetParameters targetParameters, Map<String, Object> map, Map<String, Object> map2, final Event event) {
        if (TargetUtils.isNullOrEmpty(list)) {
            Log.warning("Target", CLASS_NAME, "batchRequests - Unable to process the batch requests, Target Batch Requests are %s.", list == null ? NewRelicUtils.NULL_STRING : "empty");
            runDefaultCallbacks(list, event);
            return;
        }
        String strPrepareForTargetRequest = prepareForTargetRequest();
        if (strPrepareForTargetRequest != null) {
            Log.warning("Target", CLASS_NAME, "batchRequests - Unable to process the batch requests, Error - %s", strPrepareForTargetRequest);
            runDefaultCallbacks(list, event);
            return;
        }
        if (!inPreviewMode()) {
            Log.warning("Target", CLASS_NAME, "Current cached mboxes : %s, size: %d", Arrays.toString(this.targetState.getPrefetchedMbox().keySet().toArray()), Integer.valueOf(this.targetState.getPrefetchedMbox().size()));
            list = processCachedTargetRequest(list, event);
        }
        final List<TargetRequest> list2 = list;
        if (TargetUtils.isNullOrEmpty(list2) && this.targetState.getNotifications().isEmpty()) {
            Log.warning("Target", CLASS_NAME, "Unable to process the batch requests, requests and notifications are empty", new Object[0]);
        } else {
            if (StringUtils.isNullOrEmpty(sendTargetRequest(list2, null, targetParameters, map, map2, event, new NetworkCallback() { // from class: com.adobe.marketing.mobile.target.TargetExtension$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    this.f$0.m189xdae165b9(list2, event, httpConnecting);
                }
            }))) {
                return;
            }
            Log.debug("Target", CLASS_NAME, "batchRequests - Unable to open connection", new Object[0]);
            runDefaultCallbacks(list2, event);
        }
    }

    List<TargetRequest> processCachedTargetRequest(List<TargetRequest> list, Event event) {
        ArrayList arrayList = new ArrayList();
        for (TargetRequest targetRequest : list) {
            if (!this.targetState.getPrefetchedMbox().containsKey(targetRequest.getMboxName())) {
                Log.debug("Target", CLASS_NAME, "processCachedTargetRequest - (%s) (%s) ", "No cached mbox found for %s", targetRequest.getMboxName());
                arrayList.add(targetRequest);
            } else {
                JSONObject jSONObject = this.targetState.getPrefetchedMbox().get(targetRequest.getMboxName());
                Log.debug("Target", CLASS_NAME, "processCachedTargetRequest - Cached mbox found for %s with data %s", targetRequest.getMboxName(), jSONObject);
                String strExtractMboxContent = this.targetResponseParser.extractMboxContent(jSONObject);
                Map<String, String> analyticsForTargetPayload = this.targetResponseParser.getAnalyticsForTargetPayload(jSONObject);
                Map<String, Object> responseTokens = this.targetResponseParser.getResponseTokens(jSONObject);
                Map<String, String> mapExtractClickMetricAnalyticsPayload = this.targetResponseParser.extractClickMetricAnalyticsPayload(jSONObject);
                if (StringUtils.isNullOrEmpty(strExtractMboxContent)) {
                    strExtractMboxContent = targetRequest.getDefaultContent();
                }
                dispatchMboxContent(strExtractMboxContent, analyticsForTargetPayload, mapExtractClickMetricAnalyticsPayload, responseTokens, targetRequest.getResponsePairId(), event);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processTargetRequestResponse, reason: merged with bridge method [inline-methods] */
    public void m189xdae165b9(List<TargetRequest> list, HttpConnecting httpConnecting, Event event) {
        if (httpConnecting == null) {
            Log.debug("Target", CLASS_NAME, "processTargetRequestResponse - (%s)", "Unable to open connection");
            runDefaultCallbacks(list, event);
            return;
        }
        JSONObject responseToJson = this.targetResponseParser.parseResponseToJson(httpConnecting);
        String errorMessage = this.targetResponseParser.getErrorMessage(responseToJson);
        int responseCode = httpConnecting.getResponseCode();
        httpConnecting.close();
        if (responseToJson == null) {
            Log.debug("Target", CLASS_NAME, "processTargetRequestResponse - (%s)", "Null response Json");
            runDefaultCallbacks(list, event);
            return;
        }
        if (!StringUtils.isNullOrEmpty(errorMessage)) {
            if (errorMessage.contains("Notification")) {
                this.targetState.clearNotifications();
            }
            Log.error("Target", CLASS_NAME, "Errors returned in Target response: " + errorMessage, new Object[0]);
            runDefaultCallbacks(list, event);
            return;
        }
        if (responseCode != 200) {
            Log.error("Target", CLASS_NAME, "processTargetRequestResponse - (%) Error (%s), Error code (%s)", "Errors returned in Target response: ", errorMessage, Integer.valueOf(responseCode));
            runDefaultCallbacks(list, event);
            return;
        }
        this.targetState.clearNotifications();
        this.targetState.updateSessionTimestamp(false);
        setTntIdInternal(this.targetResponseParser.getTntId(responseToJson));
        this.targetState.updateEdgeHost(this.targetResponseParser.getEdgeHost(responseToJson));
        getApi().createSharedState(this.targetState.generateSharedState(), event);
        Map<String, JSONObject> mapExtractBatchedMBoxes = this.targetResponseParser.extractBatchedMBoxes(responseToJson);
        if (TargetUtils.isNullOrEmpty(mapExtractBatchedMBoxes)) {
            runDefaultCallbacks(list, event);
            return;
        }
        this.targetState.saveLoadedMbox(mapExtractBatchedMBoxes);
        for (TargetRequest targetRequest : list) {
            if (!mapExtractBatchedMBoxes.containsKey(targetRequest.getMboxName())) {
                dispatchMboxContent(targetRequest.getDefaultContent(), null, null, null, targetRequest.getResponsePairId(), event);
            } else {
                JSONObject jSONObject = mapExtractBatchedMBoxes.get(targetRequest.getMboxName());
                String strExtractMboxContent = this.targetResponseParser.extractMboxContent(jSONObject);
                Map<String, Object> responseTokens = this.targetResponseParser.getResponseTokens(jSONObject);
                Map<String, String> mapExtractClickMetricAnalyticsPayload = this.targetResponseParser.extractClickMetricAnalyticsPayload(jSONObject);
                Map<String, String> analyticsForTargetPayload = this.targetResponseParser.getAnalyticsForTargetPayload(jSONObject);
                if (!TargetUtils.isNullOrEmpty(analyticsForTargetPayload)) {
                    dispatchAnalyticsForTargetRequest(this.targetResponseParser.getAnalyticsForTargetPayload(jSONObject, this.targetState.getSessionId()));
                }
                if (StringUtils.isNullOrEmpty(strExtractMboxContent)) {
                    strExtractMboxContent = targetRequest.getDefaultContent();
                }
                dispatchMboxContent(strExtractMboxContent, analyticsForTargetPayload, mapExtractClickMetricAnalyticsPayload, responseTokens, targetRequest.getResponsePairId(), event);
            }
        }
    }

    private boolean addDisplayNotification(String str, JSONObject jSONObject, TargetParameters targetParameters, Map<String, Object> map, long j) {
        if (this.targetRequestBuilder == null) {
            Log.error("Target", CLASS_NAME, "Couldn't initialize the target request builder for this request", new Object[0]);
            return false;
        }
        JSONObject displayNotificationJsonObject = this.targetRequestBuilder.getDisplayNotificationJsonObject(str, jSONObject, targetParameters, j, getLifecycleDataForTarget(map));
        if (displayNotificationJsonObject == null) {
            Log.debug("Target", "addDisplayNotification - No display notifications are available to send for mbox %s", str, new Object[0]);
            return false;
        }
        this.targetState.addNotification(displayNotificationJsonObject);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processNotificationResponse, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m191x7c3ad9d(HttpConnecting httpConnecting, Event event) {
        if (httpConnecting == null) {
            Log.debug("Target", CLASS_NAME, "processNotificationResponse - %s", "Unable to open connection");
            return;
        }
        JSONObject responseToJson = this.targetResponseParser.parseResponseToJson(httpConnecting);
        String errorMessage = this.targetResponseParser.getErrorMessage(responseToJson);
        int responseCode = httpConnecting.getResponseCode();
        httpConnecting.close();
        if (responseToJson == null) {
            Log.debug("Target", CLASS_NAME, "processNotificationResponse (%s)Null response Json", new Object[0]);
            return;
        }
        if (!StringUtils.isNullOrEmpty(errorMessage)) {
            if (errorMessage.contains("Notification")) {
                this.targetState.clearNotifications();
            }
            Log.error("Target", CLASS_NAME, "Errors returned in Target response: " + errorMessage, new Object[0]);
        } else {
            if (responseCode != 200) {
                Log.debug("Target", CLASS_NAME, "processNotificationResponseErrors returned in Target response: ", Integer.valueOf(responseCode));
                return;
            }
            this.targetState.clearNotifications();
            this.targetState.updateSessionTimestamp(false);
            setTntIdInternal(this.targetResponseParser.getTntId(responseToJson));
            this.targetState.updateEdgeHost(this.targetResponseParser.getEdgeHost(responseToJson));
            getApi().createSharedState(this.targetState.generateSharedState(), event);
        }
    }

    private boolean addClickedNotificationToList(JSONObject jSONObject, TargetParameters targetParameters, Map<String, Object> map, long j) {
        if (this.targetRequestBuilder == null) {
            Log.error("Target", CLASS_NAME, "Couldn't initialize the target request builder for this request", new Object[0]);
            return false;
        }
        JSONObject clickNotificationJsonObject = this.targetRequestBuilder.getClickNotificationJsonObject(jSONObject, targetParameters, j, getLifecycleDataForTarget(map));
        if (clickNotificationJsonObject == null) {
            Log.debug("Target", "addClickedNotificationToList - %s", "No click notifications are available to send", new Object[0]);
            return false;
        }
        this.targetState.addNotification(clickNotificationJsonObject);
        return true;
    }

    private void setupPreviewMode(String str) {
        String strPrepareForTargetRequest = prepareForTargetRequest();
        if (strPrepareForTargetRequest != null) {
            Log.debug("Target", "setupPreviewMode - Target is not enabled, cannot enter in preview mode: %s", strPrepareForTargetRequest, new Object[0]);
        } else if (!this.targetState.isPreviewEnabled()) {
            Log.debug("Target", CLASS_NAME, "setupPreviewMode - Target Preview is disabled, please change the configuration and try again", new Object[0]);
        } else {
            this.targetPreviewManager.enterPreviewModeWithDeepLinkParams(this.targetState.getClientCode(), str);
        }
    }

    private void dispatchTargetRawResponseIfNeeded(boolean z, Map<String, Object> map, Event event) {
        if (z) {
            dispatchTargetRawResponse(map, event);
        }
    }

    void dispatchTargetRawResponse(Map<String, Object> map, Event event) {
        HashMap map2 = new HashMap();
        map2.put("responsedata", map);
        Log.trace("Target", CLASS_NAME, "dispatchTargetRawResponse - (%s) ", TARGET_EVENT_DISPATCH_MESSAGE);
        getApi().dispatch(new Event.Builder("TargetRawResponse", EventType.TARGET, EventSource.RESPONSE_CONTENT).setEventData(map2).inResponseToEvent(event).build());
    }

    private void dispatchMboxPrefetchResult(String str, Event event) {
        HashMap map = new HashMap();
        map.put("prefetcherror", str);
        map.put("prefetchresult", Boolean.valueOf(str == null));
        Log.trace("Target", CLASS_NAME, "dispatchMboxContent - Dispatching - Target response content event", new Object[0]);
        getApi().dispatch(new Event.Builder("TargetPrefetchResponse", EventType.TARGET, EventSource.RESPONSE_CONTENT).setEventData(map).inResponseToEvent(event).build());
    }

    void dispatchMboxContent(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3, String str2, Event event) {
        HashMap map4 = new HashMap();
        map4.put("content", str);
        HashMap map5 = new HashMap();
        if (map != null) {
            map5.put("analytics.payload", map);
        }
        if (map3 != null) {
            map5.put("responseTokens", map3);
        }
        if (map2 != null) {
            map5.put("clickmetric.analytics.payload", map2);
        }
        map4.put(Guest.DATA, map5);
        if (!StringUtils.isNullOrEmpty(str2)) {
            map4.put("responsePairId", str2);
        }
        map4.put("responseEventId", event.getUniqueIdentifier());
        Log.trace("Target", CLASS_NAME, "dispatchMboxContent - Dispatching - Target response content event", new Object[0]);
        getApi().dispatch(new Event.Builder("TargetRequestResponse", EventType.TARGET, EventSource.RESPONSE_CONTENT).setEventData(map4).build());
    }

    void dispatchAnalyticsForTargetRequest(Map<String, String> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            Log.debug("Target", CLASS_NAME, "dispatchAnalyticsForTargetRequest - Failed to dispatch analytics. Payload is either null or empty", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("contextdata", map);
        map2.put("action", "AnalyticsForTarget");
        map2.put(AnalyticsConstants.EventDataKeys.Analytics.TRACK_INTERNAL, true);
        getApi().dispatch(new Event.Builder("AnalyticsForTargetRequest", EventType.ANALYTICS, EventSource.REQUEST_CONTENT).setEventData(map2).build());
    }

    void dispatchIdentity(Event event) {
        HashMap map = new HashMap();
        if (!StringUtils.isNullOrEmpty(this.targetState.getThirdPartyId())) {
            map.put(MobileIdentitiesProvider.SharedStateKeys.Target.THIRD_PARTY_ID, this.targetState.getThirdPartyId());
        }
        if (!StringUtils.isNullOrEmpty(this.targetState.getTntId())) {
            map.put(MobileIdentitiesProvider.SharedStateKeys.Target.TNT_ID, this.targetState.getTntId());
        }
        map.put("sessionid", this.targetState.getSessionId());
        getApi().dispatch(new Event.Builder("TargetResponseIdentity", EventType.TARGET, EventSource.RESPONSE_IDENTITY).setEventData(map).inResponseToEvent(event).build());
    }

    private TargetRequestBuilder getRequestBuilder() {
        if (this.deviceInfoService == null) {
            Log.error("Target", CLASS_NAME, "Couldn't initialize the target request builder for this request Device Info services are not available", new Object[0]);
            return null;
        }
        return new TargetRequestBuilder(this.deviceInfoService, this.targetPreviewManager, this.targetState);
    }

    private boolean inPreviewMode() {
        return !StringUtils.isNullOrEmpty(this.targetPreviewManager.getPreviewParameters());
    }

    void setTntIdInternal(String str) {
        if (this.targetState.getMobilePrivacyStatus() == MobilePrivacyStatus.OPT_OUT && !StringUtils.isNullOrEmpty(str)) {
            Log.debug("Target", CLASS_NAME, "updateTntId - Cannot update Target tntId due to opt out privacy status.", new Object[0]);
            return;
        }
        if (tntIdValuesAreEqual(this.targetState.getTntId(), str)) {
            Log.debug("Target", CLASS_NAME, "updateTntId - Won't update Target tntId as provided value is same as the existing tntId value (%s).", str);
            return;
        }
        String strExtractEdgeHost = extractEdgeHost(str);
        if (!StringUtils.isNullOrEmpty(strExtractEdgeHost)) {
            Log.debug("Target", CLASS_NAME, "updateTntId - The edge host value derived from the given tntId (%s) is (%s).", str, strExtractEdgeHost);
            this.targetState.updateEdgeHost(strExtractEdgeHost);
        } else {
            Log.debug("Target", CLASS_NAME, "updateTntId - The edge host value cannot be derived from the given tntId (%s) and it is removed from the data store.", str);
            this.targetState.updateEdgeHost(null);
        }
        Log.trace("Target", CLASS_NAME, "setTntIdInternal - Updating tntId with value (%s).", str);
        this.targetState.updateTntId(str);
    }

    void setThirdPartyIdInternal(String str) {
        if (this.targetState.getMobilePrivacyStatus() == MobilePrivacyStatus.OPT_OUT && !StringUtils.isNullOrEmpty(str)) {
            Log.debug("Target", CLASS_NAME, "setThirdPartyIdInternal - Cannot update Target thirdPartyId due to opt out privacy status.", new Object[0]);
        } else if (this.targetState.getThirdPartyId() != null && this.targetState.getThirdPartyId().equals(str)) {
            Log.debug("Target", CLASS_NAME, "setThirdPartyIdInternal - New thirdPartyId value is same as the existing thirdPartyId (%s).", this.targetState.getThirdPartyId());
        } else {
            Log.trace("Target", CLASS_NAME, "setThirdPartyIdInternal - Updating thirdPartyId with value (%s).", str);
            this.targetState.updateThirdPartyId(str);
        }
    }

    private String extractEdgeHost(String str) {
        String strGroup;
        if (StringUtils.isNullOrEmpty(str)) {
            Log.debug("Target", CLASS_NAME, "extractEdgeHost - Cannot extract Edge host from the provided tntId as it is null or empty.", new Object[0]);
            return null;
        }
        Matcher matcher = Pattern.compile("(?<=[0-9A-Fa-f-]\\.)([\\d][^\\D]*)(?=_)").matcher(str);
        if (matcher.find()) {
            strGroup = matcher.group();
            Log.debug("Target", CLASS_NAME, "extractEdgeHost - Provided tntId (%s) contains location hint (%s).", str, strGroup);
        } else {
            strGroup = null;
        }
        if (StringUtils.isNullOrEmpty(strGroup)) {
            return null;
        }
        String str2 = String.format("%s.tt.omtrdc.net", String.format("mboxedge%s", strGroup));
        Log.debug("Target", CLASS_NAME, "extractEdgeHost - Edge host (%s) is derived from the provided tntId (%s).", str2, strGroup);
        return str2;
    }

    private boolean tntIdValuesAreEqual(String str, String str2) {
        if (str == null && str2 == null) {
            Log.debug("Target", CLASS_NAME, "tntIdValuesAreEqual - old and new tntId is null.", new Object[0]);
            return true;
        }
        if (str == null || str2 == null) {
            Log.debug("Target", CLASS_NAME, "tntIdValuesAreEqual - %s is null.", str == null ? "oldId" : "newId");
            return false;
        }
        if (str.equals(str2)) {
            Log.debug("Target", CLASS_NAME, "tntIdValuesAreEqual - old tntId is equal to new tntId.", new Object[0]);
            return true;
        }
        Log.debug("Target", CLASS_NAME, "tntIdValuesAreEqual - old tntId is not equal to new tntId.", new Object[0]);
        return false;
    }

    void setSessionId(String str) {
        if (this.targetState.getMobilePrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Target", CLASS_NAME, "setSessionId - Cannot update Target session id due to opted out privacy status.", new Object[0]);
            return;
        }
        if (StringUtils.isNullOrEmpty(str)) {
            Log.debug("Target", CLASS_NAME, "setSessionId - Removing session information from the Data store, new session id value is null or empty.", new Object[0]);
            this.targetState.resetSession();
        } else {
            if (!str.equals(this.targetState.getSessionId())) {
                this.targetState.updateSessionId(str);
            }
            this.targetState.updateSessionTimestamp(false);
        }
    }

    private void resetIdentity() {
        setTntIdInternal(null);
        setThirdPartyIdInternal(null);
        this.targetState.updateEdgeHost(null);
        this.targetState.resetSession();
    }

    private Map<String, String> getLifecycleDataForTarget(Map<String, Object> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            Log.debug("Target", CLASS_NAME, "getLifecycleDataForTarget - lifecycleData is (%s)", map == null ? NewRelicUtils.NULL_STRING : "empty");
            return null;
        }
        HashMap map2 = new HashMap(DataReader.optStringMap(map, AnalyticsConstants.EventDataKeys.Lifecycle.LIFECYCLE_CONTEXT_DATA, null));
        HashMap map3 = new HashMap();
        for (Map.Entry<String, String> entry : TargetConstants.MAP_TO_CONTEXT_DATA_KEYS.entrySet()) {
            String str = (String) map2.get(entry.getKey());
            if (!StringUtils.isNullOrEmpty(str)) {
                map3.put(entry.getValue(), str);
                map2.remove(entry.getKey());
            }
        }
        map3.putAll(map2);
        return map3;
    }

    private void runDefaultCallbacks(List<TargetRequest> list, Event event) {
        if (TargetUtils.isNullOrEmpty(list)) {
            Log.debug("Target", CLASS_NAME, "runDefaultCallbacks - Batch requests are (%s)", list == null ? NewRelicUtils.NULL_STRING : "empty");
            return;
        }
        for (TargetRequest targetRequest : list) {
            dispatchMboxContent(targetRequest.getDefaultContent(), null, null, null, targetRequest.getResponsePairId(), event);
        }
    }

    private String getSdkVersion(Map<String, Object> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            return "";
        }
        return String.format("%s+%s", DataReader.optString(map, "version", AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN), Target.extensionVersion());
    }

    private String getSdkInfo(Map<String, Object> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            return "AdobeTargetMobile-Android";
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, EventHubConstants.EventDataKeys.WRAPPER, null);
        if (TargetUtils.isNullOrEmpty((Map<?, ?>) mapOptTypedMap)) {
            return "AdobeTargetMobile-Android";
        }
        String strOptString = DataReader.optString(mapOptTypedMap, "friendlyName", CoreConstants.Wrapper.Name.NONE);
        return strOptString.equals(CoreConstants.Wrapper.Name.NONE) ? "AdobeTargetMobile-Android" : String.format("%s-%s", "AdobeTargetMobile-Android", strOptString);
    }

    private Map<String, Object> retrieveLifecycleSharedState(Event event) {
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.lifecycle", event, false, SharedStateResolution.ANY);
        if (sharedState != null) {
            return sharedState.getValue();
        }
        return null;
    }

    private Map<String, Object> retrieveIdentitySharedState(Event event) {
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.identity", event, false, SharedStateResolution.ANY);
        if (sharedState != null) {
            return sharedState.getValue();
        }
        return null;
    }

    private Map<String, Object> retrieveConfigurationSharedState(Event event) {
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedState != null) {
            return sharedState.getValue();
        }
        return null;
    }

    private Map<String, Object> retrieveEventHubSharedState(Event event) {
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.eventhub", event, false, SharedStateResolution.ANY);
        if (sharedState != null) {
            return sharedState.getValue();
        }
        return null;
    }
}
