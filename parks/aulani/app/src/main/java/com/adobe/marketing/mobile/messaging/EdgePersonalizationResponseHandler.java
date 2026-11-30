package com.adobe.marketing.mobile.messaging;

import android.content.Context;
import android.net.ConnectivityManager;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.util.NetworkUtils;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngine;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.UrlUtils;
import com.disney.id.android.Guest;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class EdgePersonalizationResponseHandler {
    private static final String SELF_TAG = "EdgePersonalizationResponseHandler";
    private static final List<String> SUPPORTED_SCHEMAS = new ArrayList<String>() { // from class: com.adobe.marketing.mobile.messaging.EdgePersonalizationResponseHandler.1
        {
            add("https://ns.adobe.com/personalization/html-content-item");
            add("https://ns.adobe.com/personalization/json-content-item");
            add("https://ns.adobe.com/personalization/ruleset-item");
        }
    };
    static Boolean internetAvailableOverrideForTesting = null;
    private final Map<Surface, List<LaunchRule>> contentCardRulesBySurface;
    private final ContentCardRulesEngine contentCardRulesEngine;
    private Map<Surface, List<Proposition>> contentCardsBySurface;
    private final Map<Surface, List<LaunchRule>> eventHistoryRulesBySurface;
    private final ExtensionApi extensionApi;
    private final Map<Surface, List<LaunchRule>> inAppRulesBySurface;
    private Map<Surface, List<Proposition>> inMemoryPropositions;
    private Map<Surface, List<Proposition>> inProgressPropositions;
    private final LaunchRulesEngine launchRulesEngine;
    private final MessagingCacheUtilities messagingCacheUtilities;
    private final Set<Surface> networkRefreshedSurfaces;
    private final Set<String> nonRecoverableErrorEventIds;
    final MessagingExtension parent;
    private Map<String, PropositionInfo> propositionInfo;
    private final Map<String, List<Surface>> requestedSurfacesForEventId;
    private SerialWorkDispatcher<Event> serialWorkDispatcher;

    EdgePersonalizationResponseHandler(MessagingExtension messagingExtension, ExtensionApi extensionApi, LaunchRulesEngine launchRulesEngine, ContentCardRulesEngine contentCardRulesEngine) {
        this(messagingExtension, extensionApi, launchRulesEngine, contentCardRulesEngine, null);
    }

    EdgePersonalizationResponseHandler(MessagingExtension messagingExtension, ExtensionApi extensionApi, LaunchRulesEngine launchRulesEngine, ContentCardRulesEngine contentCardRulesEngine, MessagingCacheUtilities messagingCacheUtilities) {
        Map<Surface, List<Proposition>> cachedPropositions;
        this.inMemoryPropositions = new HashMap();
        this.propositionInfo = new HashMap();
        this.requestedSurfacesForEventId = new HashMap();
        this.inProgressPropositions = new HashMap();
        this.inAppRulesBySurface = new HashMap();
        this.contentCardRulesBySurface = new HashMap();
        this.eventHistoryRulesBySurface = new HashMap();
        this.contentCardsBySurface = new HashMap();
        this.networkRefreshedSurfaces = new HashSet();
        this.nonRecoverableErrorEventIds = new HashSet();
        this.parent = messagingExtension;
        this.extensionApi = extensionApi;
        this.launchRulesEngine = launchRulesEngine;
        this.contentCardRulesEngine = contentCardRulesEngine;
        messagingCacheUtilities = messagingCacheUtilities == null ? new MessagingCacheUtilities() : messagingCacheUtilities;
        this.messagingCacheUtilities = messagingCacheUtilities;
        if (!messagingCacheUtilities.arePropositionsCached() || (cachedPropositions = messagingCacheUtilities.getCachedPropositions()) == null || cachedPropositions.isEmpty()) {
            return;
        }
        Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Retrieved cached propositions, attempting to load the propositions into the rules engine.", new Object[0]);
        this.inMemoryPropositions = cachedPropositions;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Surface, List<Proposition>>> it = cachedPropositions.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        Map<Surface, List<LaunchRule>> map = new ParsedPropositions(cachedPropositions, arrayList, extensionApi, false).surfaceRulesBySchemaType.get(SchemaType.INAPP);
        if (map != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<Map.Entry<Surface, List<LaunchRule>>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList2.addAll(it2.next().getValue());
            }
            if (MessagingUtils.isNullOrEmpty(arrayList2)) {
                return;
            }
            this.launchRulesEngine.replaceRules(arrayList2);
        }
    }

    boolean isContentCardOfflineAvailable() {
        try {
            SharedStateResult sharedState = this.extensionApi.getSharedState("com.adobe.module.configuration", null, false, SharedStateResolution.LAST_SET);
            if (sharedState != null && sharedState.getValue() != null) {
                return DataReader.optBoolean(sharedState.getValue(), "messaging.contentCardOfflineAvailable", false);
            }
        } catch (Exception unused) {
        }
        return false;
    }

    boolean isInternetAvailable() {
        ConnectivityManager connectivityManager;
        Boolean bool = internetAvailableOverrideForTesting;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
            if (applicationContext == null || (connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity")) == null) {
                return true;
            }
            return NetworkUtils.isInternetAvailable(connectivityManager);
        } catch (Exception unused) {
            return true;
        }
    }

    void fetchPropositions(Event event, List<Surface> list) {
        fetchPropositions(event, list, null, null);
    }

    void fetchPropositions(Event event, List<Surface> list, Map<String, Object> map, Map<String, Object> map2) {
        CompletionHandler completionHandlerCompletionHandlerForOriginatingEventId = this.parent.completionHandlerForOriginatingEventId(event.getUniqueIdentifier());
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (Surface surface : list) {
                if (surface.isValid()) {
                    arrayList.add(surface);
                }
            }
            if (arrayList.isEmpty()) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to update messages, no valid surfaces found.", new Object[0]);
                if (completionHandlerCompletionHandlerForOriginatingEventId != null) {
                    completionHandlerCompletionHandlerForOriginatingEventId.handle.call(false);
                    return;
                }
                return;
            }
        } else {
            Surface surface2 = new Surface();
            if (surface2.getUri().equals(AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN)) {
                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to update messages, couldn't create a valid app surface.", new Object[0]);
                if (completionHandlerCompletionHandlerForOriginatingEventId != null) {
                    completionHandlerCompletionHandlerForOriginatingEventId.handle.call(false);
                    return;
                }
                return;
            }
            arrayList.add(surface2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<Surface> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getUri());
        }
        final Event eventBuild = new Event.Builder("Retrieve message definitions", EventType.EDGE, EventSource.REQUEST_CONTENT).setEventData(createPersonalizationRequestEventData(arrayList2, map, map2)).chainToParentEvent(event).build();
        beginRequestForSurfaces(eventBuild, arrayList);
        if (completionHandlerCompletionHandlerForOriginatingEventId != null) {
            completionHandlerCompletionHandlerForOriginatingEventId.edgeRequestEventId = eventBuild.getUniqueIdentifier();
            MessagingExtension.addCompletionHandler(completionHandlerCompletionHandlerForOriginatingEventId);
        }
        MobileCore.dispatchEventWithResponseCallback(eventBuild, 10000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.messaging.EdgePersonalizationResponseHandler.2
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                String uniqueIdentifier = eventBuild.getUniqueIdentifier();
                EdgePersonalizationResponseHandler.this.requestedSurfacesForEventId.remove(uniqueIdentifier);
                CompletionHandler completionHandlerCompletionHandlerForEdgeRequestEventId = EdgePersonalizationResponseHandler.this.parent.completionHandlerForEdgeRequestEventId(uniqueIdentifier);
                if (completionHandlerCompletionHandlerForEdgeRequestEventId != null) {
                    completionHandlerCompletionHandlerForEdgeRequestEventId.handle.call(false);
                }
                EdgePersonalizationResponseHandler.this.serialWorkDispatcher.resume();
                Log.warning(MessagingConstants.LOG_TAG, EdgePersonalizationResponseHandler.SELF_TAG, "Unable to run completion logic for a personalization request event - error occurred: %s", adobeError.getErrorName());
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event2) {
                String requestEventId = InternalMessagingUtils.getRequestEventId(event2);
                HashMap map3 = new HashMap();
                map3.put("endingEventId", requestEventId);
                EdgePersonalizationResponseHandler.this.extensionApi.dispatch(new Event.Builder("Finalize propositions response", EventType.MESSAGING, EventSource.CONTENT_COMPLETE).setEventData(map3).chainToParentEvent(event2).build());
            }
        });
    }

    Map<String, Object> createPersonalizationRequestEventData(List<String> list, Map<String, Object> map, Map<String, Object> map2) {
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        map5.put("schemas", SUPPORTED_SCHEMAS);
        map5.put("surfaces", list);
        map4.put("personalization", map5);
        map3.put("query", map4);
        HashMap map6 = new HashMap();
        if (map != null && !map.isEmpty()) {
            map6.putAll(map);
        }
        map6.put("eventType", "decisioning.propositionFetch");
        map3.put("xdm", map6);
        HashMap map7 = new HashMap();
        if (map2 != null && !map2.isEmpty()) {
            map7.putAll(map2);
        }
        HashMap map8 = new HashMap();
        HashMap map9 = new HashMap();
        map9.put("in-app-response-format", 2);
        map8.put("ajo", map9);
        map7.put("__adobe", map8);
        map3.put(Guest.DATA, map7);
        HashMap map10 = new HashMap();
        map10.put("sendCompletion", true);
        map3.put("request", map10);
        return map3;
    }

    void handleProcessCompletedEvent(Event event) {
        String endingEventId = InternalMessagingUtils.getEndingEventId(event);
        List<Surface> list = this.requestedSurfacesForEventId.get(endingEventId);
        if (StringUtils.isNullOrEmpty(endingEventId) || MessagingUtils.isNullOrEmpty(list)) {
            return;
        }
        Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "End of streaming response events for requesting event %s", endingEventId);
        endRequestForEventId(endingEventId);
        dispatchNotificationEventForSurfaces(list);
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "handleProcessCompletedEvent - Starting serial work dispatcher.", new Object[0]);
        this.serialWorkDispatcher.resume();
    }

    void handleEventHistoryRuleConsequence(PropositionItem propositionItem) {
        if (propositionItem == null) {
            return;
        }
        EventHistoryOperationSchemaData eventHistoryOperationSchemaData = propositionItem.getEventHistoryOperationSchemaData();
        if (eventHistoryOperationSchemaData == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Ignoring event history rule consequence with id %s, not in expected format.", propositionItem.getItemId());
            return;
        }
        String activityId = eventHistoryOperationSchemaData.getActivityId();
        String eventType = eventHistoryOperationSchemaData.getEventType();
        if (StringUtils.isNullOrEmpty(activityId) || StringUtils.isNullOrEmpty(eventType)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Ignoring event history rule consequence with id %s, activity id or event type is empty.", propositionItem.getItemId());
            return;
        }
        if (eventType.equals("unqualify") || eventType.equals("disqualify")) {
            for (Map.Entry<Surface, List<Proposition>> entry : this.contentCardsBySurface.entrySet()) {
                Surface key = entry.getKey();
                List<Proposition> value = entry.getValue();
                List<Proposition> arrayList = new ArrayList<>(value);
                for (Proposition proposition : value) {
                    if (activityId.equals(proposition.getActivityId())) {
                        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Removing content card proposition with activity id %s for surface %s from in-memory cache.", activityId, key.getUri());
                        arrayList.remove(proposition);
                        ContentCardMapper.getInstance().removeContentCardSchemaData(proposition.getActivityId());
                    }
                }
                this.contentCardsBySurface.put(key, arrayList);
            }
        }
    }

    private void dispatchNotificationEventForSurfaces(List<Surface> list) {
        Map<Surface, List<Proposition>> mapRetrieveCachedPropositions = retrieveCachedPropositions(list);
        if (MapUtils.isNullOrEmpty(mapRetrieveCachedPropositions)) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Not dispatching a notification event, personalization:decisions response does not contain propositions.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Surface, List<Proposition>>> it = mapRetrieveCachedPropositions.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<Proposition> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().toEventData());
            }
        }
        map.put("propositions", arrayList);
        this.extensionApi.dispatch(new Event.Builder("Message propositions notification", EventType.MESSAGING, "com.adobe.eventSource.notification").setEventData(map).build());
    }

    void retrieveInMemoryPropositions(List<Surface> list, Event event) {
        ArrayList arrayList = new ArrayList();
        if (MessagingUtils.isNullOrEmpty(list)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to retrieve messages, no surfaces were requested.", new Object[0]);
            this.extensionApi.dispatch(InternalMessagingUtils.createErrorResponseEvent(event, AdobeErrorExt.INVALID_REQUEST));
            return;
        }
        for (Surface surface : list) {
            if (surface.isValid()) {
                arrayList.add(surface);
            }
        }
        if (arrayList.isEmpty()) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to retrieve messages, no valid surfaces found.", new Object[0]);
            this.extensionApi.dispatch(InternalMessagingUtils.createErrorResponseEvent(event, AdobeErrorExt.INVALID_REQUEST));
            return;
        }
        boolean zIsContentCardOfflineAvailable = isContentCardOfflineAvailable();
        if (!zIsContentCardOfflineAvailable && !MapUtils.isNullOrEmpty(this.messagingCacheUtilities.getCachedContentCardPropositions())) {
            this.messagingCacheUtilities.clearPersistedContentCardCache();
        }
        HashMap map = new HashMap(this.contentCardsBySurface);
        map.keySet().retainAll(arrayList);
        if (!zIsContentCardOfflineAvailable) {
            map.keySet().retainAll(this.networkRefreshedSurfaces);
        }
        Map<Surface, List<Proposition>> mapRetrieveCachedPropositions = retrieveCachedPropositions(arrayList);
        for (Map.Entry entry : map.entrySet()) {
            mapRetrieveCachedPropositions = MessagingUtils.updatePropositionMapForSurface((Surface) entry.getKey(), (List<Proposition>) entry.getValue(), mapRetrieveCachedPropositions);
        }
        HashMap map2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Map.Entry<Surface, List<Proposition>>> it = mapRetrieveCachedPropositions.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<Proposition> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().toEventData());
            }
        }
        map2.put("propositions", arrayList2);
        this.extensionApi.dispatch(new Event.Builder("Message propositions response", EventType.MESSAGING, EventSource.RESPONSE_CONTENT).setEventData(map2).inResponseToEvent(event).build());
    }

    void handleEdgePersonalizationNotification(Event event) {
        String requestEventId = InternalMessagingUtils.getRequestEventId(event);
        if (StringUtils.isNullOrEmpty(requestEventId)) {
            return;
        }
        if (this.requestedSurfacesForEventId.containsKey(requestEventId) || "TESTING_ID".equals(requestEventId)) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Processing propositions from personalization:decisions network response for event %s.", requestEventId);
            List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, event.getEventData(), AssuranceConstants.AssuranceEventKeys.PAYLOAD, null);
            if (MessagingUtils.isNullOrEmpty(listOptTypedListOfMap)) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Ignoring personalization:decisions response with no propositions.", new Object[0]);
                return;
            }
            List<Proposition> propositionsFromPayloads = InternalMessagingUtils.getPropositionsFromPayloads(listOptTypedListOfMap);
            if (MessagingUtils.isNullOrEmpty(propositionsFromPayloads)) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Ignoring personalization:decisions response with no propositions.", new Object[0]);
                return;
            }
            for (Proposition proposition : propositionsFromPayloads) {
                this.inProgressPropositions = MessagingUtils.updatePropositionMapForSurface(Surface.fromUriString(proposition.getScope()), proposition, this.inProgressPropositions);
            }
        }
    }

    private void beginRequestForSurfaces(Event event, List<Surface> list) {
        this.requestedSurfacesForEventId.put(event.getUniqueIdentifier(), list);
        this.serialWorkDispatcher.offer(event);
    }

    private void endRequestForEventId(String str) throws Throwable {
        boolean z;
        if (this.nonRecoverableErrorEventIds.remove(str)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Non-recoverable edge error received for event %s, preserving last-known-good content card state.", str);
            z = true;
        } else {
            applyPropositionChangeForEventId(str);
            z = false;
        }
        this.requestedSurfacesForEventId.remove(str);
        this.inProgressPropositions.clear();
        CompletionHandler completionHandlerCompletionHandlerForEdgeRequestEventId = this.parent.completionHandlerForEdgeRequestEventId(str);
        if (completionHandlerCompletionHandlerForEdgeRequestEventId != null) {
            completionHandlerCompletionHandlerForEdgeRequestEventId.handle.call(Boolean.valueOf(!z));
        }
    }

    private void applyPropositionChangeForEventId(String str) throws Throwable {
        List<Surface> list = this.requestedSurfacesForEventId.get(str);
        if (MessagingUtils.isNullOrEmpty(list)) {
            return;
        }
        boolean zIsContentCardOfflineAvailable = isContentCardOfflineAvailable();
        ParsedPropositions parsedPropositions = new ParsedPropositions(this.inProgressPropositions, list, this.extensionApi, zIsContentCardOfflineAvailable);
        Set<Surface> setKeySet = this.inProgressPropositions.keySet();
        ArrayList arrayList = new ArrayList(list);
        arrayList.removeAll(setKeySet);
        updatePropositions(parsedPropositions.propositionsToCache, arrayList);
        updatePropositionInfo(parsedPropositions.propositionInfoToCache, arrayList);
        this.messagingCacheUtilities.cachePropositions(parsedPropositions.propositionsToPersist, arrayList);
        if (zIsContentCardOfflineAvailable) {
            this.messagingCacheUtilities.cacheContentCardPropositions(parsedPropositions.contentCardPropositionsToPersist, arrayList);
        } else {
            this.messagingCacheUtilities.clearPersistedContentCardCache();
        }
        updateRulesEngines(parsedPropositions.surfaceRulesBySchemaType, list);
    }

    private void updateRulesEngines(Map<SchemaType, Map<Surface, List<LaunchRule>>> map, List<Surface> list) {
        processRulesForSchemaType(SchemaType.INAPP, map, list, this.inAppRulesBySurface);
        processRulesForSchemaType(SchemaType.CONTENT_CARD, map, list, this.contentCardRulesBySurface);
        processRulesForSchemaType(SchemaType.EVENT_HISTORY_OPERATION, map, list, this.eventHistoryRulesBySurface);
        this.contentCardRulesEngine.replaceRules(collectRulesFrom(this.contentCardRulesBySurface));
        removeOrReplaceContentCards(new Event.Builder("Seed content cards", EventType.MESSAGING, EventSource.REQUEST_CONTENT).build(), list);
        List<LaunchRule> listCollectRulesFrom = collectRulesFrom(this.inAppRulesBySurface);
        if (map.get(SchemaType.INAPP) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<LaunchRule> it = listCollectRulesFrom.iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().getConsequenceList());
            }
            cacheImageAssetsFromPayload(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(listCollectRulesFrom);
        arrayList2.addAll(collectRulesFrom(this.eventHistoryRulesBySurface));
        this.launchRulesEngine.replaceRules(arrayList2);
    }

    private void processRulesForSchemaType(SchemaType schemaType, Map<SchemaType, Map<Surface, List<LaunchRule>>> map, List<Surface> list, Map<Surface, List<LaunchRule>> map2) {
        Map<Surface, List<LaunchRule>> map3 = map.get(schemaType);
        if (map3 != null) {
            Set<Surface> setKeySet = map3.keySet();
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Updating definitions for surfaces %s with schema type %s.", setKeySet.toString(), schemaType.toString());
            map2.putAll(map3);
            ArrayList<Surface> arrayList = new ArrayList(list);
            arrayList.removeAll(setKeySet);
            for (Surface surface : arrayList) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Removing definitions for surface %s with schema type %s.", surface.getUri(), schemaType.toString());
                map2.remove(surface);
            }
            return;
        }
        for (Surface surface2 : list) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Removing definitions for surface %s with schema type %s.", surface2.getUri(), schemaType.toString());
            map2.remove(surface2);
        }
    }

    private List<LaunchRule> collectRulesFrom(Map<Surface, List<LaunchRule>> map) {
        Collection<List<LaunchRule>> collectionValues = map.values();
        ArrayList arrayList = new ArrayList();
        Iterator<List<LaunchRule>> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next());
        }
        return arrayList;
    }

    void addOrReplaceContentCards(Event event) {
        for (Map.Entry<Surface, List<Proposition>> entry : getPropositionsFromContentCardRulesEngine(event).entrySet()) {
            List<Proposition> value = entry.getValue();
            Surface key = entry.getKey();
            List<Proposition> arrayList = this.contentCardsBySurface.get(key);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            for (Proposition proposition : value) {
                if (arrayList.contains(proposition)) {
                    arrayList.remove(proposition);
                } else {
                    List<PropositionItem> items = proposition.getItems();
                    if (!items.isEmpty()) {
                        arrayList2.add(items.get(0));
                    }
                }
                arrayList.add(proposition);
                storeContentCardInMapper(proposition);
            }
            this.contentCardsBySurface.put(key, arrayList);
            sendTriggersForNewPropositions(arrayList2);
            logContentCardCountChange(key, size, arrayList.size());
        }
    }

    void removeOrReplaceContentCards(Event event, List<Surface> list) {
        Map<Surface, List<Proposition>> propositionsFromContentCardRulesEngine = getPropositionsFromContentCardRulesEngine(event);
        for (Surface surface : list) {
            List<LaunchRule> list2 = this.contentCardRulesBySurface.get(surface);
            List<Proposition> list3 = propositionsFromContentCardRulesEngine.get(surface);
            if ((list2 != null && !list2.isEmpty()) || list3 != null) {
                this.networkRefreshedSurfaces.add(surface);
            } else {
                this.networkRefreshedSurfaces.remove(surface);
            }
            if (list3 == null) {
                List<Proposition> listRemove = this.contentCardsBySurface.remove(surface);
                if (listRemove != null) {
                    Iterator<Proposition> it = listRemove.iterator();
                    while (it.hasNext()) {
                        ContentCardMapper.getInstance().removeContentCardSchemaData(it.next().getActivityId());
                    }
                }
            } else {
                List<Proposition> arrayList = this.contentCardsBySurface.get(surface);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                int size = arrayList.size();
                List<Proposition> arrayList2 = new ArrayList<>();
                ArrayList arrayList3 = new ArrayList();
                for (Proposition proposition : list3) {
                    if (!arrayList.contains(proposition)) {
                        List<PropositionItem> items = proposition.getItems();
                        if (!items.isEmpty()) {
                            arrayList3.add(items.get(0));
                        }
                    }
                    arrayList2.add(proposition);
                    storeContentCardInMapper(proposition);
                }
                for (Proposition proposition2 : arrayList) {
                    if (!arrayList2.contains(proposition2)) {
                        ContentCardMapper.getInstance().removeContentCardSchemaData(proposition2.getActivityId());
                    }
                }
                this.contentCardsBySurface.put(surface, arrayList2);
                sendTriggersForNewPropositions(arrayList3);
                logContentCardCountChange(surface, size, arrayList2.size());
            }
        }
    }

    private void storeContentCardInMapper(Proposition proposition) {
        List<PropositionItem> items = proposition.getItems();
        if (items.isEmpty()) {
            return;
        }
        ContentCardMapper.getInstance().storeContentCardSchemaData(items.get(0).getContentCardSchemaData());
    }

    private void sendTriggersForNewPropositions(List<PropositionItem> list) {
        if (list.isEmpty()) {
            return;
        }
        sendBatchedPropositionInteraction(list, null, MessagingEdgeEventType.TRIGGER);
    }

    private void logContentCardCountChange(Surface surface, int i, int i2) {
        String str;
        if (i != i2) {
            Locale activeLocale = ServiceProvider.getInstance().getDeviceInfoService().getActiveLocale();
            if (i2 > 0) {
                str = String.format(activeLocale, "User has qualified for %d content card(s) for surface %s", Integer.valueOf(i2), surface.getUri());
            } else {
                str = String.format(activeLocale, "User has not qualified for any content card(s) for surface %s", surface.getUri());
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, str, new Object[0]);
        }
    }

    private void sendBatchedPropositionInteraction(List<PropositionItem> list, String str, MessagingEdgeEventType messagingEdgeEventType) {
        Map<String, Object> mapGenerateBatchedXdmMap = new PropositionInteractionBatcher(messagingEdgeEventType, str, list).generateBatchedXdmMap();
        if (mapGenerateBatchedXdmMap == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot send batched proposition interaction, could not generate XDM data.", new Object[0]);
            return;
        }
        for (PropositionItem propositionItem : list) {
            if (propositionItem.propositionReference != null && propositionItem.propositionReference.get() != null) {
                PropositionHistory.record(propositionItem.getProposition().getActivityId(), messagingEdgeEventType, str);
            }
        }
        this.parent.sendPropositionInteraction(mapGenerateBatchedXdmMap);
    }

    private void updatePropositionInfo(Map<String, PropositionInfo> map, List<Surface> list) {
        this.propositionInfo.putAll(map);
        if (MessagingUtils.isNullOrEmpty(list)) {
            return;
        }
        for (Map.Entry entry : new HashMap(this.propositionInfo).entrySet()) {
            if (list.contains(Surface.fromUriString(((PropositionInfo) entry.getValue()).scope))) {
                this.propositionInfo.remove(entry.getKey());
            }
        }
    }

    private Map<Surface, List<Proposition>> getPropositionsFromContentCardRulesEngine(Event event) {
        Proposition proposition;
        Map<Surface, List<Proposition>> map = new HashMap<>();
        Map<Surface, List<PropositionItem>> mapEvaluate = this.contentCardRulesEngine.evaluate(event);
        if (!MapUtils.isNullOrEmpty(mapEvaluate)) {
            for (Map.Entry<Surface, List<PropositionItem>> entry : mapEvaluate.entrySet()) {
                ArrayList arrayList = new ArrayList();
                for (PropositionItem propositionItem : entry.getValue()) {
                    PropositionInfo propositionInfo = this.propositionInfo.get(propositionItem.getItemId());
                    if (propositionInfo != null) {
                        try {
                            Proposition proposition2 = new Proposition(propositionInfo.id, propositionInfo.scope, propositionInfo.scopeDetails, new ArrayList<PropositionItem>(propositionItem) { // from class: com.adobe.marketing.mobile.messaging.EdgePersonalizationResponseHandler.3
                                final /* synthetic */ PropositionItem val$propositionItem;

                                {
                                    this.val$propositionItem = propositionItem;
                                    add(propositionItem);
                                }
                            });
                            Iterator it = arrayList.iterator();
                            do {
                                if (!it.hasNext()) {
                                    proposition = null;
                                    break;
                                }
                                proposition = (Proposition) it.next();
                            } while (!proposition.getUniqueId().equals(proposition2.getUniqueId()));
                            if (proposition != null) {
                                propositionItem.propositionReference = new SoftReference<>(proposition);
                                proposition.getItems().add(propositionItem);
                            } else {
                                propositionItem.propositionReference = new SoftReference<>(proposition2);
                                arrayList.add(proposition2);
                            }
                        } catch (MessageRequiredFieldMissingException unused) {
                        }
                    }
                }
                map = MessagingUtils.updatePropositionMapForSurface(entry.getKey(), arrayList, map);
            }
        }
        return map;
    }

    private void updatePropositions(Map<Surface, List<Proposition>> map, List<Surface> list) {
        HashMap map2 = new HashMap(this.inMemoryPropositions);
        map2.putAll(map);
        Iterator<Surface> it = list.iterator();
        while (it.hasNext()) {
            map2.remove(it.next());
        }
        this.inMemoryPropositions = map2;
    }

    private Map<Surface, List<Proposition>> retrieveCachedPropositions(List<Surface> list) {
        HashMap map = new HashMap();
        for (Surface surface : list) {
            List<Proposition> list2 = this.inMemoryPropositions.get(surface);
            if (!MessagingUtils.isNullOrEmpty(list2)) {
                map.put(surface, new ArrayList(list2));
            }
        }
        return map;
    }

    void createInAppMessage(PropositionItem propositionItem) {
        if (propositionItem == null) {
            return;
        }
        try {
            PresentableMessageMapper.InternalMessage internalMessage = (PresentableMessageMapper.InternalMessage) PresentableMessageMapper.getInstance().createMessage(this.parent, propositionItem, this.messagingCacheUtilities.getAssetsMap(), this.propositionInfo.get(propositionItem.getItemId()));
            internalMessage.trigger();
            internalMessage.show();
        } catch (MessageRequiredFieldMissingException | IllegalStateException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create an in-app message, an exception occurred during creation: %s", e.getLocalizedMessage());
        }
    }

    void handleEdgeErrorResponse(Event event) {
        String requestEventId = InternalMessagingUtils.getRequestEventId(event);
        if (StringUtils.isNullOrEmpty(requestEventId) || !this.requestedSurfacesForEventId.containsKey(requestEventId)) {
            return;
        }
        int iOptInt = DataReader.optInt(event.getEventData(), AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, 0);
        if (MessagingConstants.RECOVERABLE_EDGE_ERROR_STATUS_CODES.contains(Integer.valueOf(iOptInt))) {
            return;
        }
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Received non-recoverable edge error (status %d) for event %s. Content card state will be preserved.", Integer.valueOf(iOptInt), requestEventId);
        this.nonRecoverableErrorEventIds.add(requestEventId);
    }

    void hydrateContentCardRulesEngineFromDisk() {
        Map<Surface, List<Proposition>> cachedContentCardPropositions = this.messagingCacheUtilities.getCachedContentCardPropositions();
        if (MapUtils.isNullOrEmpty(cachedContentCardPropositions)) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "No persisted content card propositions found for hydration.", new Object[0]);
            return;
        }
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Hydrating content card rules engine from %d persisted surface(s).", Integer.valueOf(cachedContentCardPropositions.size()));
        ParsedPropositions parsedPropositions = new ParsedPropositions(cachedContentCardPropositions, new ArrayList(cachedContentCardPropositions.keySet()), this.extensionApi, true);
        this.propositionInfo.putAll(parsedPropositions.propositionInfoToCache);
        Map<Surface, List<LaunchRule>> map = parsedPropositions.surfaceRulesBySchemaType.get(SchemaType.CONTENT_CARD);
        if (map != null) {
            this.contentCardRulesBySurface.putAll(map);
            this.contentCardRulesEngine.replaceRules(collectRulesFrom(this.contentCardRulesBySurface));
        }
        Map<Surface, List<LaunchRule>> map2 = parsedPropositions.surfaceRulesBySchemaType.get(SchemaType.EVENT_HISTORY_OPERATION);
        if (map2 != null) {
            this.eventHistoryRulesBySurface.putAll(map2);
        }
        Map<Surface, List<LaunchRule>> map3 = parsedPropositions.surfaceRulesBySchemaType.get(SchemaType.INAPP);
        if (map3 != null) {
            this.inAppRulesBySurface.putAll(map3);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(collectRulesFrom(this.inAppRulesBySurface));
        arrayList.addAll(collectRulesFrom(this.eventHistoryRulesBySurface));
        this.launchRulesEngine.replaceRules(arrayList);
    }

    Map<String, Object> enrichWithContentCardOrigin(Map<String, Object> map) {
        Map map2;
        Map map3;
        List<Map> list;
        Surface surface;
        if (MapUtils.isNullOrEmpty(map)) {
            return map;
        }
        Map<String, Object> map4 = (Map) deepMutableCopy(map);
        try {
            Map map5 = (Map) map4.get("_experience");
            if (map5 != null && (map2 = (Map) map5.get("decisioning")) != null && (map3 = (Map) map2.get("propositionEventType")) != null && map3.containsKey("display") && (list = (List) map2.get("propositions")) != null && !list.isEmpty()) {
                HashMap map6 = new HashMap();
                for (Map.Entry<Surface, List<Proposition>> entry : this.contentCardsBySurface.entrySet()) {
                    for (Proposition proposition : entry.getValue()) {
                        if (!map6.containsKey(proposition.getUniqueId())) {
                            map6.put(proposition.getUniqueId(), entry.getKey());
                        }
                    }
                }
                for (Map map7 : list) {
                    String strOptString = DataReader.optString(map7, "id", null);
                    if (strOptString != null && (surface = (Surface) map6.get(strOptString)) != null) {
                        boolean z = !this.networkRefreshedSurfaces.contains(surface);
                        List<Map> list2 = (List) map7.get("items");
                        if (list2 != null) {
                            for (Map map8 : list2) {
                                Map map9 = (Map) map8.get(Guest.DATA);
                                if (map9 == null) {
                                    map9 = new HashMap();
                                    map8.put(Guest.DATA, map9);
                                }
                                Map map10 = (Map) map9.get("characteristics");
                                if (map10 == null) {
                                    map10 = new HashMap();
                                    map9.put("characteristics", map10);
                                }
                                map10.put("servedFromPersistentCache", Boolean.valueOf(z));
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return map4;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.HashMap, java.util.Map] */
    private static <T> T deepMutableCopy(T t) {
        if (t instanceof Map) {
            ?? r0 = (T) new HashMap();
            for (Map.Entry entry : ((Map) t).entrySet()) {
                r0.put((String) entry.getKey(), deepMutableCopy(entry.getValue()));
            }
            return r0;
        }
        if (!(t instanceof List)) {
            return t;
        }
        ?? r1 = (T) new ArrayList();
        Iterator it = ((List) t).iterator();
        while (it.hasNext()) {
            r1.add(deepMutableCopy(it.next()));
        }
        return r1;
    }

    void clearContentCards() {
        this.contentCardsBySurface.clear();
        this.contentCardRulesBySurface.clear();
        this.networkRefreshedSurfaces.clear();
        this.contentCardRulesEngine.replaceRules(new ArrayList());
        this.messagingCacheUtilities.clearPersistedContentCardCache();
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Content card state and persisted caches have been cleared.", new Object[0]);
    }

    void setSerialWorkDispatcher(SerialWorkDispatcher<Event> serialWorkDispatcher) {
        this.serialWorkDispatcher = serialWorkDispatcher;
    }

    Map<String, List<Surface>> getRequestedSurfacesForEventId() {
        return this.requestedSurfacesForEventId;
    }

    private void cacheImageAssetsFromPayload(List<RuleConsequence> list) {
        List<String> arrayList = new ArrayList<>();
        try {
            Iterator<RuleConsequence> it = list.iterator();
            while (it.hasNext()) {
                Map<String, Object> detail = it.next().getDetail();
                if (MapUtils.isNullOrEmpty(detail)) {
                    return;
                }
                List<String> stringList = DataReader.getStringList(DataReader.getTypedMap(Object.class, detail, Guest.DATA), "remoteAssets");
                if (!MessagingUtils.isNullOrEmpty(stringList)) {
                    for (String str : stringList) {
                        if (UrlUtils.isValidUrl(str) && !arrayList.contains(str)) {
                            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Image asset to be cached (%s) ", str);
                            arrayList.add(str);
                        }
                    }
                }
            }
            this.messagingCacheUtilities.cacheImageAssets(arrayList);
        } catch (DataReaderException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to cache image asset, exception occurred %s", e.getLocalizedMessage());
        }
    }

    void setMessagesRequestEventId(String str, List<Surface> list) {
        this.requestedSurfacesForEventId.put(str, list);
    }

    Map<Surface, List<Proposition>> getInProgressPropositions() {
        return this.inProgressPropositions;
    }

    void setQualifiedContentCardsBySurface(Map<Surface, List<Proposition>> map) {
        this.contentCardsBySurface = map;
    }

    Map<Surface, List<Proposition>> getQualifiedContentCardsBySurface() {
        return this.contentCardsBySurface;
    }

    Set<String> getNonRecoverableErrorEventIds() {
        return this.nonRecoverableErrorEventIds;
    }

    Set<Surface> getNetworkRefreshedSurfaces() {
        return this.networkRefreshedSurfaces;
    }
}
