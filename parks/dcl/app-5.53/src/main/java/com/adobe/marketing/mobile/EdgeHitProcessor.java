package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.edge.Datastream;
import com.adobe.marketing.mobile.edge.SDKConfig;
import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.HitProcessing;
import com.adobe.marketing.mobile.services.HitProcessingResult;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.UrlUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class EdgeHitProcessor implements HitProcessing {
    private static final String LOG_SOURCE = "EdgeHitProcessor";
    static EdgeNetworkService networkService;
    private final ConcurrentHashMap<String, Integer> entityRetryIntervalMapping = new ConcurrentHashMap<>();
    private final NamedCollection namedCollection;
    private final NetworkResponseHandler networkResponseHandler;
    private final EdgeSharedStateCallback sharedStateCallback;
    private final EdgeStateCallback stateCallback;
    private static final String VALID_PATH_REGEX_PATTERN = "^\\/[/.a-zA-Z0-9-~_]+$";
    private static final Pattern pattern = Pattern.compile(VALID_PATH_REGEX_PATTERN);

    EdgeHitProcessor(NetworkResponseHandler networkResponseHandler, EdgeNetworkService edgeNetworkService, NamedCollection namedCollection, EdgeSharedStateCallback edgeSharedStateCallback, EdgeStateCallback edgeStateCallback) {
        this.networkResponseHandler = networkResponseHandler;
        networkService = edgeNetworkService;
        this.namedCollection = namedCollection;
        this.sharedStateCallback = edgeSharedStateCallback;
        this.stateCallback = edgeStateCallback;
    }

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public int retryInterval(DataEntity dataEntity) {
        Integer num = this.entityRetryIntervalMapping.get(dataEntity.getUniqueIdentifier());
        if (num != null) {
            return num.intValue();
        }
        return 5;
    }

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public void processHit(DataEntity dataEntity, HitProcessingResult hitProcessingResult) {
        EdgeDataEntity edgeDataEntityFromDataEntity = EdgeDataEntity.fromDataEntity(dataEntity);
        boolean zProcessUpdateConsentEventHit = true;
        if (edgeDataEntityFromDataEntity == null) {
            Log.debug("Edge", LOG_SOURCE, "Unable to deserialize DataEntity to EdgeDataEntity. Dropping the hit.", new Object[0]);
            hitProcessingResult.complete(true);
            return;
        }
        RequestBuilder requestBuilder = new RequestBuilder(this.namedCollection);
        requestBuilder.addXdmPayload(edgeDataEntityFromDataEntity.getIdentityMap());
        requestBuilder.enableResponseStreaming("\u0000", "\n");
        if (EventUtils.isExperienceEvent(edgeDataEntityFromDataEntity.getEvent())) {
            zProcessUpdateConsentEventHit = processExperienceEventHit(dataEntity.getUniqueIdentifier(), edgeDataEntityFromDataEntity, requestBuilder);
        } else if (EventUtils.isUpdateConsentEvent(edgeDataEntityFromDataEntity.getEvent())) {
            zProcessUpdateConsentEventHit = processUpdateConsentEventHit(dataEntity.getUniqueIdentifier(), edgeDataEntityFromDataEntity, requestBuilder);
        } else if (EventUtils.isResetComplete(edgeDataEntityFromDataEntity.getEvent())) {
            new StoreResponsePayloadManager(this.namedCollection).deleteAllStorePayloads();
        }
        hitProcessingResult.complete(zProcessUpdateConsentEventHit);
    }

    boolean sendNetworkRequest(String str, final EdgeHit edgeHit, Map<String, String> map) {
        if (edgeHit == null || edgeHit.getPayload() == null || edgeHit.getPayload().length() == 0) {
            Log.warning("Edge", LOG_SOURCE, "Request body was null/empty, dropping this request", new Object[0]);
            return true;
        }
        EdgeNetworkService.ResponseCallback responseCallback = new EdgeNetworkService.ResponseCallback() { // from class: com.adobe.marketing.mobile.EdgeHitProcessor.1
            @Override // com.adobe.marketing.mobile.EdgeNetworkService.ResponseCallback
            public void onResponse(String str2) {
                EdgeHitProcessor.this.networkResponseHandler.processResponseOnSuccess(str2, edgeHit.getRequestId());
            }

            @Override // com.adobe.marketing.mobile.EdgeNetworkService.ResponseCallback
            public void onError(String str2) {
                EdgeHitProcessor.this.networkResponseHandler.processResponseOnError(str2, edgeHit.getRequestId());
            }

            @Override // com.adobe.marketing.mobile.EdgeNetworkService.ResponseCallback
            public void onComplete() {
                EdgeHitProcessor.this.networkResponseHandler.processResponseOnComplete(edgeHit.getRequestId());
            }
        };
        String strBuildUrl = networkService.buildUrl(edgeHit.getEdgeEndpoint(), edgeHit.getDatastreamId(), edgeHit.getRequestId());
        if (!isValidUrl(strBuildUrl)) {
            Log.warning("Edge", LOG_SOURCE, "Unable to send network request for entity (%s) as URL is malformed or scheme is not 'https', '%s'.", str, strBuildUrl);
            return true;
        }
        try {
            String requestId = edgeHit.getRequestId();
            JSONObject payload = edgeHit.getPayload();
            Log.debug("Edge", LOG_SOURCE, "Sending network request with id (%s) to URL '%s' with body:\n%s", requestId, strBuildUrl, payload == null ? payload.toString(2) : JSONObjectInstrumentation.toString(payload, 2));
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Sending network request with id (%s) to URL '%s'\nError parsing JSON request: %s", edgeHit.getRequestId(), strBuildUrl, e.getLocalizedMessage());
        }
        EdgeNetworkService edgeNetworkService = networkService;
        JSONObject payload2 = edgeHit.getPayload();
        RetryResult retryResultDoRequest = edgeNetworkService.doRequest(strBuildUrl, payload2 == null ? payload2.toString() : JSONObjectInstrumentation.toString(payload2), map, responseCallback);
        if (retryResultDoRequest == null || retryResultDoRequest.getShouldRetry() == EdgeNetworkService.Retry.NO) {
            if (str != null) {
                this.entityRetryIntervalMapping.remove(str);
            }
            return true;
        }
        if (str != null && retryResultDoRequest.getRetryIntervalSeconds() != 5) {
            this.entityRetryIntervalMapping.put(str, Integer.valueOf(retryResultDoRequest.getRetryIntervalSeconds()));
        }
        return false;
    }

    private boolean isValidUrl(String str) {
        if (!UrlUtils.isValidUrl(str)) {
            Log.debug("Edge", LOG_SOURCE, "Request invalid, URL is malformed, '%s'.", str);
            return false;
        }
        if (str.startsWith("https")) {
            return true;
        }
        Log.debug("Edge", LOG_SOURCE, "Request invalid, URL scheme must be 'https', '%s'.", str);
        return false;
    }

    private String processEventConfigOverrides(Map<String, Object> map, RequestBuilder requestBuilder, String str) {
        String strOptString = DataReader.optString(map, "datastreamIdOverride", (String) null);
        if (!StringUtils.isNullOrEmpty(strOptString)) {
            requestBuilder.addSdkConfig(new SDKConfig(new Datastream(str)));
        }
        Map<String, Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, map, "datastreamConfigOverride", (Map) null);
        if (!MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            requestBuilder.addConfigOverrides(mapOptTypedMap);
        }
        return StringUtils.isNullOrEmpty(strOptString) ? str : strOptString;
    }

    private boolean processExperienceEventHit(String str, EdgeDataEntity edgeDataEntity, RequestBuilder requestBuilder) {
        EdgeStateCallback edgeStateCallback = this.stateCallback;
        if (edgeStateCallback != null) {
            requestBuilder.addXdmPayload(edgeStateCallback.getImplementationDetails());
        }
        Map<String, Object> configuration = edgeDataEntity.getConfiguration();
        String strProcessEventConfigOverrides = processEventConfigOverrides(EventUtils.getConfig(edgeDataEntity.getEvent()), requestBuilder, DataReader.optString(configuration, "edge.configId", (String) null));
        if (StringUtils.isNullOrEmpty(strProcessEventConfigOverrides)) {
            Log.debug("Edge", LOG_SOURCE, "Cannot process Experience Event hit as the Edge Network configuration ID is null or empty, dropping current event (%s).", edgeDataEntity.getEvent().getUniqueIdentifier());
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(edgeDataEntity.getEvent());
        JSONObject payloadWithExperienceEvents = requestBuilder.getPayloadWithExperienceEvents(arrayList);
        if (payloadWithExperienceEvents == null) {
            Log.warning("Edge", LOG_SOURCE, "Failed to build the request payload, dropping current event (%s).", edgeDataEntity.getEvent().getUniqueIdentifier());
            return true;
        }
        EdgeHit edgeHit = new EdgeHit(strProcessEventConfigOverrides, payloadWithExperienceEvents, getEdgeEndpoint(EdgeNetworkService.RequestType.INTERACT, configuration, getRequestProperties(edgeDataEntity.getEvent())));
        this.networkResponseHandler.addWaitingEvents(edgeHit.getRequestId(), arrayList);
        return sendNetworkRequest(str, edgeHit, getRequestHeaders());
    }

    private boolean processUpdateConsentEventHit(String str, EdgeDataEntity edgeDataEntity, RequestBuilder requestBuilder) {
        JSONObject consentPayload = requestBuilder.getConsentPayload(edgeDataEntity.getEvent());
        if (consentPayload == null) {
            Log.debug("Edge", LOG_SOURCE, "Failed to build the consent payload, dropping current event (%s).", edgeDataEntity.getEvent().getUniqueIdentifier());
            return true;
        }
        Map<String, Object> configuration = edgeDataEntity.getConfiguration();
        String strOptString = DataReader.optString(configuration, "edge.configId", (String) null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.debug("Edge", LOG_SOURCE, "Cannot process Update Consent hit as the Edge Network configuration ID is null or empty, dropping current event (%s).", edgeDataEntity.getEvent().getUniqueIdentifier());
            return true;
        }
        EdgeHit edgeHit = new EdgeHit(strOptString, consentPayload, getEdgeEndpoint(EdgeNetworkService.RequestType.CONSENT, configuration, null));
        this.networkResponseHandler.addWaitingEvent(edgeHit.getRequestId(), edgeDataEntity.getEvent());
        return sendNetworkRequest(str, edgeHit, getRequestHeaders());
    }

    private EdgeEndpoint getEdgeEndpoint(EdgeNetworkService.RequestType requestType, Map<String, Object> map, Map<String, Object> map2) {
        String strOptString = DataReader.optString(map, "edge.environment", (String) null);
        String strOptString2 = DataReader.optString(map, "edge.domain", (String) null);
        EdgeStateCallback edgeStateCallback = this.stateCallback;
        return new EdgeEndpoint(requestType, strOptString, strOptString2, DataReader.optString(map2, "path", (String) null), edgeStateCallback != null ? edgeStateCallback.getLocationHint() : null);
    }

    private Map<String, Object> getRequestProperties(Event event) {
        HashMap map = new HashMap();
        String customRequestPath = getCustomRequestPath(event);
        if (!StringUtils.isNullOrEmpty(customRequestPath)) {
            Log.trace("Edge", LOG_SOURCE, "Got custom path:(%s) for event:(%s), which will overwrite the default interaction request path.", customRequestPath, event.getUniqueIdentifier());
            map.put("path", customRequestPath);
        }
        return map;
    }

    private String getCustomRequestPath(Event event) {
        String strOptString = DataReader.optString(DataReader.optTypedMap(Object.class, event.getEventData(), "request", (Map) null), "path", (String) null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            return null;
        }
        if (isValidPath(strOptString)) {
            return strOptString;
        }
        Log.error("Edge", LOG_SOURCE, "Dropping the overwrite path value: (%s), since it contains invalid characters or is empty or null.", strOptString);
        return null;
    }

    private boolean isValidPath(String str) {
        if (str.contains("//")) {
            return false;
        }
        return pattern.matcher(str).find();
    }

    private Map<String, String> getRequestHeaders() {
        HashMap map = new HashMap();
        EdgeSharedStateCallback edgeSharedStateCallback = this.sharedStateCallback;
        if (edgeSharedStateCallback == null) {
            Log.debug("Edge", LOG_SOURCE, "Unexpected null sharedStateCallback, unable to fetch Assurance shared state.", new Object[0]);
            return map;
        }
        SharedStateResult sharedState = edgeSharedStateCallback.getSharedState("com.adobe.assurance", null);
        if (sharedState != null && sharedState.getStatus() == SharedStateStatus.SET) {
            String strOptString = DataReader.optString(sharedState.getValue(), AssuranceConstants.SharedStateKeys.ASSURANCE_STATE_INTEGRATION_ID, (String) null);
            if (!StringUtils.isNullOrEmpty(strOptString)) {
                map.put("X-Adobe-AEP-Validation-Token", strOptString);
            }
        }
        return map;
    }
}
