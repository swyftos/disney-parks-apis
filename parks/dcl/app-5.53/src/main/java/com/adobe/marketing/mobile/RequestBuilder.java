package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.edge.SDKConfig;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.CloneFailedException;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.EventDataUtils;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class RequestBuilder {
    private static final String LOG_SOURCE = "RequestBuilder";
    private static final Map<String, Object> consentQueryOptions;
    private Map<String, Object> configOverrides;
    private SDKConfig sdkConfig;
    private final StoreResponsePayloadManager storeResponsePayloadManager;
    private String streamingLineFeed;
    private String streamingRecordSeparator;
    private final Map<String, Object> xdmPayloads = new HashMap();

    static {
        HashMap map = new HashMap();
        consentQueryOptions = map;
        map.put("operation", "update");
    }

    RequestBuilder(NamedCollection namedCollection) {
        this.storeResponsePayloadManager = new StoreResponsePayloadManager(namedCollection);
    }

    void enableResponseStreaming(String str, String str2) {
        this.streamingRecordSeparator = str;
        this.streamingLineFeed = str2;
    }

    void addXdmPayload(Map<String, Object> map) {
        if (MapUtils.isNullOrEmpty(map)) {
            return;
        }
        this.xdmPayloads.putAll(map);
    }

    void addSdkConfig(SDKConfig sDKConfig) {
        this.sdkConfig = sDKConfig;
    }

    void addConfigOverrides(Map<String, Object> map) {
        if (MapUtils.isNullOrEmpty(map)) {
            return;
        }
        this.configOverrides = map;
    }

    JSONObject getPayloadWithExperienceEvents(List<Event> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        EdgeRequest edgeRequest = new EdgeRequest();
        RequestMetadata.Builder konductorConfig = new RequestMetadata.Builder().setKonductorConfig(buildKonductorConfig().toObjectMap());
        SDKConfig sDKConfig = this.sdkConfig;
        edgeRequest.setRequestMetadata(konductorConfig.setSdkConfig(sDKConfig != null ? sDKConfig.toMap() : null).setConfigOverrides(this.configOverrides).setStateMetadata(new StateMetadata(this.storeResponsePayloadManager.getActiveStores()).toObjectMap()).build());
        edgeRequest.setXdmPayloads(this.xdmPayloads);
        return edgeRequest.asJsonObject(extractExperienceEvents(list));
    }

    JSONObject getConsentPayload(Event event) {
        if (event == null || MapUtils.isNullOrEmpty(event.getEventData())) {
            Log.debug("Edge", LOG_SOURCE, "RequestBuilder - Unable to process the consent update request, event/event data is null", new Object[0]);
            return null;
        }
        if (!event.getEventData().containsKey("consents")) {
            Log.debug("Edge", LOG_SOURCE, "Unable to process the consent update request, no consents data", new Object[0]);
            return null;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "consents", (Map) null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            Log.debug("Edge", LOG_SOURCE, "Failed to read consents from event data, not a valid map", new Object[0]);
            return null;
        }
        EdgeConsentUpdate edgeConsentUpdate = new EdgeConsentUpdate(mapOptTypedMap);
        QueryOptions queryOptions = new QueryOptions();
        queryOptions.setConsentOptions(consentQueryOptions);
        edgeConsentUpdate.setQueryOptions(queryOptions);
        Map<String, Object> mapOptTypedMap2 = DataReader.optTypedMap(Object.class, this.xdmPayloads, "identityMap", (Map) null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap2)) {
            Log.debug("Edge", LOG_SOURCE, "Failed to read identityMap from request payload, not a map", new Object[0]);
        } else {
            edgeConsentUpdate.setIdentityMap(mapOptTypedMap2);
        }
        edgeConsentUpdate.setRequestMetadata(new RequestMetadata.Builder().setKonductorConfig(buildKonductorConfig().toObjectMap()).build());
        return edgeConsentUpdate.asJsonObject();
    }

    private KonductorConfig buildKonductorConfig() {
        String str;
        KonductorConfig konductorConfig = new KonductorConfig();
        String str2 = this.streamingRecordSeparator;
        if (str2 != null && !str2.isEmpty() && (str = this.streamingLineFeed) != null && !str.isEmpty()) {
            konductorConfig.enableStreaming(this.streamingRecordSeparator, this.streamingLineFeed);
        }
        return konductorConfig;
    }

    private List<Map<String, Object>> extractExperienceEvents(List<Event> list) {
        ArrayList arrayList = new ArrayList();
        for (Event event : list) {
            try {
                Map<String, Object> mapClone = EventDataUtils.clone(event.getEventData());
                if (!MapUtils.isNullOrEmpty(mapClone)) {
                    setDatasetIdToExperienceEvent(mapClone);
                    setTimestampToExperienceEvent(mapClone, event);
                    setEventIdToExperienceEvent(mapClone, event);
                    if (mapClone.containsKey("request")) {
                        mapClone.remove("request");
                    }
                    if (mapClone.containsKey(ConfigurationDownloader.CONFIG_CACHE_NAME)) {
                        mapClone.remove(ConfigurationDownloader.CONFIG_CACHE_NAME);
                    }
                    arrayList.add(mapClone);
                }
            } catch (CloneFailedException e) {
                Log.warning("Edge", LOG_SOURCE, "Failed to extract and clone data for an experience event (id: %s), skipping. Exception details: %s", event.getUniqueIdentifier(), e.getLocalizedMessage());
            }
        }
        return arrayList;
    }

    private void setTimestampToExperienceEvent(Map<String, Object> map, Event event) {
        String string;
        Map map2 = (Map) map.get("xdm");
        if (map2 == null) {
            map2 = new HashMap();
            map.put("xdm", map2);
        }
        try {
            string = DataReader.getString(map2, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        } catch (DataReaderException unused) {
            Log.debug("Edge", LOG_SOURCE, "Unable to read the timestamp from the XDM payload due to unexpected format. Expected String.", new Object[0]);
            string = null;
        }
        if (string == null || string.isEmpty()) {
            map2.put(AssuranceConstants.AssuranceEventKeys.TIMESTAMP, TimeUtils.getISO8601UTCDateWithMilliseconds(new Date(event.getTimestamp())));
        }
    }

    private void setEventIdToExperienceEvent(Map<String, Object> map, Event event) {
        Map map2 = (Map) map.get("xdm");
        if (map2 == null) {
            map2 = new HashMap();
            map.put("xdm", map2);
        }
        map2.put("_id", event.getUniqueIdentifier());
    }

    private void setDatasetIdToExperienceEvent(Map<String, Object> map) {
        String str = (String) map.remove("datasetId");
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            Map map2 = (Map) map.get("meta");
            if (map2 == null) {
                map2 = new HashMap();
                map.put("meta", map2);
            }
            HashMap map3 = new HashMap();
            map3.put("datasetId", strTrim);
            map2.put("collect", map3);
        }
    }
}
