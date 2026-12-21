package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class NetworkResponseHandler {
    private static final String LOG_SOURCE = "NetworkResponseHandler";
    private final EdgeStateCallback edgeStateCallback;
    private final NamedCollection namedCollection;
    private final Object mutex = new Object();
    private final ConcurrentMap<String, List<Event>> sentEventsWaitingResponse = new ConcurrentHashMap();
    private long lastResetDate = loadResetDateFromPersistence();

    NetworkResponseHandler(NamedCollection namedCollection, EdgeStateCallback edgeStateCallback) {
        this.edgeStateCallback = edgeStateCallback;
        this.namedCollection = namedCollection;
    }

    void setLastResetDate(long j) {
        synchronized (this.mutex) {
            try {
                this.lastResetDate = j;
                NamedCollection namedCollection = this.namedCollection;
                if (namedCollection != null) {
                    namedCollection.setLong("resetIdentitiesDate", j);
                } else {
                    Log.debug("Edge", LOG_SOURCE, "Failed to set last reset date, data store is null.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void addWaitingEvents(String str, List<Event> list) {
        if (StringUtils.isNullOrEmpty(str) || list == null || list.isEmpty() || this.sentEventsWaitingResponse.put(str, list) == null) {
            return;
        }
        Log.warning("Edge", LOG_SOURCE, "Name collision for requestId (%s), events list is overwritten.", str);
    }

    void addWaitingEvent(String str, Event event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(event);
        addWaitingEvents(str, arrayList);
    }

    List<Event> removeWaitingEvents(String str) {
        List<Event> listRemove;
        if (StringUtils.isNullOrEmpty(str)) {
            return null;
        }
        synchronized (this.mutex) {
            listRemove = this.sentEventsWaitingResponse.remove(str);
        }
        return listRemove;
    }

    List<String> getWaitingEvents(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.mutex) {
            try {
                List<Event> list = this.sentEventsWaitingResponse.get(str);
                if (list == null) {
                    return Collections.EMPTY_LIST;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<Event> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getUniqueIdentifier());
                }
                if (!list.isEmpty()) {
                    return new ArrayList(arrayList);
                }
                return Collections.EMPTY_LIST;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void processResponseOnSuccess(String str, String str2) {
        if (str == null) {
            Log.debug("Edge", LOG_SOURCE, "Received null response content for request id (%s)", str2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Log.debug("Edge", LOG_SOURCE, "Received server response:\n%s", JSONObjectInstrumentation.toString(jSONObject, 2));
            try {
                if (!JSONUtils.isNullOrEmpty(jSONObject)) {
                    processEventHandles(jSONObject.getJSONArray("handle"), str2, shouldIgnoreStorePayload(str2));
                }
            } catch (JSONException unused) {
            }
            try {
                if (!JSONUtils.isNullOrEmpty(jSONObject)) {
                    dispatchEventErrors(jSONObject.getJSONArray("errors"), true, str2);
                }
            } catch (JSONException unused2) {
            }
            try {
                if (JSONUtils.isNullOrEmpty(jSONObject)) {
                    return;
                }
                dispatchEventErrors(jSONObject.getJSONArray("warnings"), false, str2);
            } catch (JSONException unused3) {
            }
        } catch (JSONException e) {
            Log.warning("Edge", LOG_SOURCE, "The conversion to JSONObject failed for server response: (%s), request id (%s) with error: %s", str, str2, e.getLocalizedMessage());
        }
    }

    void processResponseOnError(String str, String str2) {
        if (str == null) {
            Log.debug("Edge", LOG_SOURCE, "Received null error response content, request id (%s)", str2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Log.debug("Edge", LOG_SOURCE, "Processing server error response: %s", JSONObjectInstrumentation.toString(jSONObject, 2));
            if (jSONObject.has("errors")) {
                try {
                    dispatchEventErrors(jSONObject.getJSONArray("errors"), true, str2);
                } catch (JSONException unused) {
                }
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                dispatchEventErrors(jSONArray, true, str2);
            }
        } catch (JSONException e) {
            Log.warning("Edge", LOG_SOURCE, "The conversion to JSONObject failed for server response: (%s), request id (%s) with error: %s", str, str2, e.getLocalizedMessage());
        }
    }

    void processResponseOnComplete(String str) {
        List<Event> listRemoveWaitingEvents = removeWaitingEvents(str);
        if (listRemoveWaitingEvents != null) {
            for (Event event : listRemoveWaitingEvents) {
                CompletionCallbacksManager.getInstance().unregisterCallback(event.getUniqueIdentifier());
                if (sendCompletionRequested(event)) {
                    HashMap map = new HashMap();
                    addEventAndRequestIdToData(map, str, null);
                    MobileCore.dispatchEvent(new Event.Builder("AEP Response Complete", EventType.EDGE, EventSource.CONTENT_COMPLETE).setEventData(map).inResponseToEvent(event).build());
                }
            }
        }
    }

    private boolean sendCompletionRequested(Event event) {
        return DataReader.optBoolean(DataReader.optTypedMap(Object.class, event.getEventData(), "request", (Map) null), "sendCompletion", false);
    }

    private void processEventHandles(JSONArray jSONArray, String str, boolean z) {
        JSONObject jSONObject;
        if (JSONUtils.isNullOrEmpty(jSONArray)) {
            Log.trace("Edge", LOG_SOURCE, "Received null/empty event handle array, nothing to handle", new Object[0]);
            return;
        }
        int length = jSONArray.length();
        Log.trace("Edge", LOG_SOURCE, "Processing %d event handle(s) for request id: %s", Integer.valueOf(length), str);
        for (int i = 0; i < length; i++) {
            try {
                jSONObject = jSONArray.getJSONObject(i);
            } catch (JSONException e) {
                Log.trace("Edge", LOG_SOURCE, "Event handle with index %d was not processed due to JSONException: %s", Integer.valueOf(i), e.getLocalizedMessage());
                jSONObject = null;
            }
            if (jSONObject != null) {
                EdgeEventHandle edgeEventHandle = new EdgeEventHandle(jSONObject);
                if (z) {
                    Log.debug("Edge", LOG_SOURCE, "Identities were reset recently, ignoring state:store payload for request with id: " + str, new Object[0]);
                } else if ("state:store".equals(edgeEventHandle.getType())) {
                    handleStoreEventHandle(edgeEventHandle);
                } else if ("locationHint:result".equals(edgeEventHandle.getType())) {
                    handleLocationHintEventHandle(edgeEventHandle);
                }
                String strExtractRequestEventId = extractRequestEventId(edgeEventHandle.getEventIndex(), str);
                dispatchEventResponse(edgeEventHandle.toMap(), str, strExtractRequestEventId, edgeEventHandle.getType());
                CompletionCallbacksManager.getInstance().eventHandleReceived(strExtractRequestEventId, edgeEventHandle);
            }
        }
    }

    private void dispatchResponse(Map<String, Object> map, String str, boolean z, String str2) {
        if (MapUtils.isNullOrEmpty(map)) {
            return;
        }
        String str3 = z ? EventSource.ERROR_RESPONSE_CONTENT : EventSource.RESPONSE_CONTENT;
        if (StringUtils.isNullOrEmpty(str2)) {
            str2 = str3;
        }
        Event eventBuild = new Event.Builder(z ? "AEP Error Response" : "AEP Response Event Handle", EventType.EDGE, str2).setEventData(map).setParentId(str).build();
        if (eventBuild.getParentID() == null) {
            Log.debug("Edge", LOG_SOURCE, "dispatchResponse - Parent Event is null, dispatching response event without chained parent.", new Object[0]);
        }
        MobileCore.dispatchEvent(eventBuild);
    }

    private String extractRequestEventId(int i, String str) {
        List<String> waitingEvents = getWaitingEvents(str);
        if (i < 0 || i >= waitingEvents.size()) {
            return null;
        }
        return waitingEvents.get(i);
    }

    private void dispatchEventResponse(Map<String, Object> map, String str, String str2, String str3) {
        addEventAndRequestIdToData(map, str, str2);
        dispatchResponse(map, str2, false, str3);
    }

    private void addEventAndRequestIdToData(Map<String, Object> map, String str, String str2) {
        map.put("requestId", str);
        if (StringUtils.isNullOrEmpty(str2)) {
            return;
        }
        map.put("requestEventId", str2);
    }

    private void handleStoreEventHandle(EdgeEventHandle edgeEventHandle) {
        if (edgeEventHandle == null || StringUtils.isNullOrEmpty(edgeEventHandle.getType()) || !"state:store".equals(edgeEventHandle.getType())) {
            return;
        }
        new StoreResponsePayloadManager(this.namedCollection).saveStorePayloads(edgeEventHandle.getPayload());
    }

    private void handleLocationHintEventHandle(EdgeEventHandle edgeEventHandle) {
        EdgeStateCallback edgeStateCallback;
        if (edgeEventHandle == null || StringUtils.isNullOrEmpty(edgeEventHandle.getType()) || !"locationHint:result".equals(edgeEventHandle.getType())) {
            return;
        }
        for (Map<String, Object> map : edgeEventHandle.getPayload()) {
            if ("EdgeNetwork".equals(DataReader.optString(map, "scope", (String) null))) {
                try {
                    String string = DataReader.getString(map, "hint");
                    int i = DataReader.getInt(map, "ttlSeconds");
                    if (StringUtils.isNullOrEmpty(string) || (edgeStateCallback = this.edgeStateCallback) == null) {
                        return;
                    }
                    edgeStateCallback.setLocationHint(string, i);
                    return;
                } catch (DataReaderException e) {
                    Log.warning("Edge", LOG_SOURCE, "Failed to parse 'locationHint:result' for scope 'EdgeNetwork': %s", e.getLocalizedMessage());
                    return;
                }
            }
        }
    }

    private void dispatchEventErrors(JSONArray jSONArray, boolean z, String str) {
        JSONObject jSONObject;
        Map<String, Object> map;
        if (JSONUtils.isNullOrEmpty(jSONArray)) {
            Log.trace("Edge", LOG_SOURCE, "Received null/empty errors array, nothing to handle", new Object[0]);
            return;
        }
        int length = jSONArray.length();
        Log.trace("Edge", LOG_SOURCE, "Processing %d error(s) for request id: %s", Integer.valueOf(length), str);
        for (int i = 0; i < length; i++) {
            try {
                jSONObject = jSONArray.getJSONObject(i);
                try {
                    map = JSONUtils.toMap(jSONObject);
                } catch (JSONException e) {
                    e = e;
                    Log.trace("Edge", LOG_SOURCE, "Event error with index %d was not processed due to JSONException: %s", Integer.valueOf(i), e.getLocalizedMessage());
                    map = null;
                }
            } catch (JSONException e2) {
                e = e2;
                jSONObject = null;
            }
            if (!MapUtils.isNullOrEmpty(map)) {
                String strExtractRequestEventId = extractRequestEventId(DataReader.optInt(DataReader.optTypedMap(Object.class, map, "report", (Map) null), "eventIndex", 0), str);
                logErrorMessage(jSONObject, z, str);
                removeEventIndexFromReport(map);
                addEventAndRequestIdToData(map, str, strExtractRequestEventId);
                dispatchResponse(map, strExtractRequestEventId, true, null);
            }
        }
    }

    private void removeEventIndexFromReport(Map<String, Object> map) {
        Map map2;
        try {
            map2 = (Map) map.get("report");
        } catch (ClassCastException unused) {
            Log.debug("Edge", LOG_SOURCE, "Failed to cast 'report' to Map<String, Object>", new Object[0]);
            map2 = null;
        }
        if (map2 != null) {
            map2.remove("eventIndex");
            if (map2.isEmpty()) {
                map.remove("report");
            }
        }
    }

    private void logErrorMessage(JSONObject jSONObject, boolean z, String str) {
        String string;
        try {
            string = jSONObject == null ? jSONObject.toString(2) : JSONObjectInstrumentation.toString(jSONObject, 2);
        } catch (JSONException unused) {
            string = jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        }
        if (z) {
            Log.error("Edge", LOG_SOURCE, String.format("Received event error for request id (%s), error details:\n %s", str, string), new Object[0]);
        } else {
            Log.warning("Edge", LOG_SOURCE, String.format("Received event error for request id (%s), error details:\n %s", str, string), new Object[0]);
        }
    }

    private boolean shouldIgnoreStorePayload(String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.mutex) {
            try {
                List<Event> list = this.sentEventsWaitingResponse.get(str);
                if (list != null && !list.isEmpty()) {
                    return list.get(0).getTimestamp() < this.lastResetDate;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private long loadResetDateFromPersistence() {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            return 0L;
        }
        return namedCollection.getLong("resetIdentitiesDate", 0L);
    }
}
