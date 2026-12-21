package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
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
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class EdgePersonalizationResponseHandler {
    private static final String SELF_TAG = "EdgePersonalizationResponseHandler";
    private static final List<String> SUPPORTED_SCHEMAS = new ArrayList<String>() { // from class: com.adobe.marketing.mobile.messaging.EdgePersonalizationResponseHandler.1
        {
            add("https://ns.adobe.com/personalization/html-content-item");
            add("https://ns.adobe.com/personalization/json-content-item");
            add("https://ns.adobe.com/personalization/ruleset-item");
        }
    };
    private final Map<Surface, List<LaunchRule>> contentCardRulesBySurface;
    private final ContentCardRulesEngine contentCardRulesEngine;
    private Map<Surface, List<Proposition>> contentCardsBySurface;
    private final ExtensionApi extensionApi;
    private final Map<Surface, List<LaunchRule>> inAppRulesBySurface;
    private Map<Surface, List<Proposition>> inMemoryPropositions;
    private Map<Surface, List<Proposition>> inProgressPropositions;
    private final LaunchRulesEngine launchRulesEngine;
    private final MessagingCacheUtilities messagingCacheUtilities;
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
        this.contentCardsBySurface = new HashMap();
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
        Map<Surface, List<LaunchRule>> map = new ParsedPropositions(cachedPropositions, arrayList, extensionApi).surfaceRulesBySchemaType.get(SchemaType.INAPP);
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

    void fetchPropositions(Event event, List<Surface> list) {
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
                    completionHandlerCompletionHandlerForOriginatingEventId.handle.call(Boolean.FALSE);
                    return;
                }
                return;
            }
        } else {
            Surface surface2 = new Surface();
            if (surface2.getUri().equals(AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN)) {
                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to update messages, couldn't create a valid app surface.", new Object[0]);
                if (completionHandlerCompletionHandlerForOriginatingEventId != null) {
                    completionHandlerCompletionHandlerForOriginatingEventId.handle.call(Boolean.FALSE);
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
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put("schemas", SUPPORTED_SCHEMAS);
        map3.put("surfaces", arrayList2);
        map2.put("personalization", map3);
        map.put("query", map2);
        map.put("xdm", new HashMap<String, Object>() { // from class: com.adobe.marketing.mobile.messaging.EdgePersonalizationResponseHandler.2
            {
                put("eventType", "personalization.request");
            }
        });
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        map6.put("in-app-response-format", 2);
        map5.put("ajo", map6);
        map4.put("__adobe", map5);
        map.put("data", map4);
        HashMap map7 = new HashMap();
        map7.put("sendCompletion", Boolean.TRUE);
        map.put("request", map7);
        final Event eventBuild = new Event.Builder("Retrieve message definitions", EventType.EDGE, EventSource.REQUEST_CONTENT).setEventData(map).chainToParentEvent(event).build();
        beginRequestForSurfaces(eventBuild, arrayList);
        if (completionHandlerCompletionHandlerForOriginatingEventId != null) {
            completionHandlerCompletionHandlerForOriginatingEventId.edgeRequestEventId = eventBuild.getUniqueIdentifier();
            MessagingExtension.addCompletionHandler(completionHandlerCompletionHandlerForOriginatingEventId);
        }
        MobileCore.dispatchEventWithResponseCallback(eventBuild, 10000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.messaging.EdgePersonalizationResponseHandler.3
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                EdgePersonalizationResponseHandler.this.requestedSurfacesForEventId.remove(eventBuild.getUniqueIdentifier());
                EdgePersonalizationResponseHandler.this.serialWorkDispatcher.resume();
                Log.warning(MessagingConstants.LOG_TAG, EdgePersonalizationResponseHandler.SELF_TAG, "Unable to run completion logic for a personalization request event - error occurred: %s", adobeError.getErrorName());
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event2) {
                String requestEventId = InternalMessagingUtils.getRequestEventId(event2);
                HashMap map8 = new HashMap();
                map8.put("endingEventId", requestEventId);
                EdgePersonalizationResponseHandler.this.extensionApi.dispatch(new Event.Builder("Finalize propositions response", EventType.MESSAGING, EventSource.CONTENT_COMPLETE).setEventData(map8).chainToParentEvent(event2).build());
            }
        });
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

    void handleEventHistoryDisqualifyEvent(Event event) {
        String propositionActivityId = InternalMessagingUtils.getPropositionActivityId(event);
        if (StringUtils.isNullOrEmpty(propositionActivityId)) {
            return;
        }
        for (Map.Entry<Surface, List<Proposition>> entry : this.contentCardsBySurface.entrySet()) {
            Surface key = entry.getKey();
            List<Proposition> value = entry.getValue();
            List<Proposition> arrayList = new ArrayList<>(value);
            for (Proposition proposition : value) {
                if (propositionActivityId.equals(proposition.getActivityId())) {
                    arrayList.remove(proposition);
                    ContentCardMapper.getInstance().removeContentCardSchemaData(proposition.getUniqueId());
                }
            }
            this.contentCardsBySurface.put(key, arrayList);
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
        HashMap map = new HashMap(this.contentCardsBySurface);
        map.keySet().retainAll(arrayList);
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
            List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, event.getEventData(), AssuranceConstants.AssuranceEventKeys.PAYLOAD, (List) null);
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
        applyPropositionChangeForEventId(str);
        this.requestedSurfacesForEventId.remove(str);
        this.inProgressPropositions.clear();
        CompletionHandler completionHandlerCompletionHandlerForEdgeRequestEventId = this.parent.completionHandlerForEdgeRequestEventId(str);
        if (completionHandlerCompletionHandlerForEdgeRequestEventId != null) {
            completionHandlerCompletionHandlerForEdgeRequestEventId.handle.call(Boolean.TRUE);
        }
    }

    private void applyPropositionChangeForEventId(String str) throws Throwable {
        List<Surface> list = this.requestedSurfacesForEventId.get(str);
        if (MessagingUtils.isNullOrEmpty(list)) {
            return;
        }
        ParsedPropositions parsedPropositions = new ParsedPropositions(this.inProgressPropositions, list, this.extensionApi);
        Set<Surface> setKeySet = this.inProgressPropositions.keySet();
        ArrayList arrayList = new ArrayList(list);
        arrayList.removeAll(setKeySet);
        updatePropositions(parsedPropositions.propositionsToCache, arrayList);
        updatePropositionInfo(parsedPropositions.propositionInfoToCache, arrayList);
        this.messagingCacheUtilities.cachePropositions(parsedPropositions.propositionsToPersist, arrayList);
        updateRulesEngines(parsedPropositions.surfaceRulesBySchemaType, list);
    }

    private void updateRulesEngines(Map<SchemaType, Map<Surface, List<LaunchRule>>> map, List<Surface> list) {
        for (Map.Entry<SchemaType, Map<Surface, List<LaunchRule>>> entry : map.entrySet()) {
            Set<Surface> setKeySet = entry.getValue().keySet();
            ArrayList arrayList = new ArrayList(list);
            arrayList.removeAll(setKeySet);
            SchemaType key = entry.getKey();
            Map<Surface, List<LaunchRule>> value = entry.getValue();
            int i = AnonymousClass5.$SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[key.ordinal()];
            if (i == 1) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Updating in-app message definitions for surfaces %s.", setKeySet);
                this.inAppRulesBySurface.putAll(value);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.inAppRulesBySurface.remove((Surface) it.next());
                }
                Collection<List<LaunchRule>> collectionValues = this.inAppRulesBySurface.values();
                ArrayList arrayList2 = new ArrayList();
                Iterator<List<LaunchRule>> it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    arrayList2.addAll(it2.next());
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    arrayList3.addAll(((LaunchRule) it3.next()).getConsequenceList());
                }
                cacheImageAssetsFromPayload(arrayList3);
                this.launchRulesEngine.replaceRules(arrayList2);
            } else if (i == 2) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Updating content card definitions for surfaces %s", setKeySet);
                this.contentCardRulesBySurface.putAll(value);
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    this.contentCardRulesBySurface.remove((Surface) it4.next());
                }
                Collection<List<LaunchRule>> collectionValues2 = this.contentCardRulesBySurface.values();
                ArrayList arrayList4 = new ArrayList();
                Iterator<List<LaunchRule>> it5 = collectionValues2.iterator();
                while (it5.hasNext()) {
                    arrayList4.addAll(it5.next());
                }
                this.contentCardRulesEngine.replaceRules(arrayList4);
                updateQualifiedContentCardsForEvent(new Event.Builder("Seed content cards", EventType.MESSAGING, EventSource.REQUEST_CONTENT).build());
            } else {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "No action will be taken updating messaging rules - the InboundType provided is not supported.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.EdgePersonalizationResponseHandler$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType;

        static {
            int[] iArr = new int[SchemaType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType = iArr;
            try {
                iArr[SchemaType.INAPP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.CONTENT_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    void updateQualifiedContentCardsForEvent(Event event) {
        for (Map.Entry<Surface, List<Proposition>> entry : getPropositionsFromContentCardRulesEngine(event).entrySet()) {
            addOrReplaceContentCards(entry.getValue(), entry.getKey());
        }
    }

    private void addOrReplaceContentCards(List<Proposition> list, Surface surface) {
        String str;
        List<Proposition> arrayList = this.contentCardsBySurface.get(surface);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        int size = arrayList.size();
        for (Proposition proposition : list) {
            if (arrayList.contains(proposition)) {
                arrayList.remove(proposition);
            } else {
                List<PropositionItem> items = proposition.getItems();
                PropositionItem propositionItem = items.isEmpty() ? null : items.get(0);
                if (propositionItem != null) {
                    propositionItem.track(MessagingEdgeEventType.TRIGGER);
                }
            }
            arrayList.add(proposition);
            ContentCardMapper.getInstance().storeContentCardSchemaData(proposition.getItems().get(0).getContentCardSchemaData());
        }
        this.contentCardsBySurface.put(surface, arrayList);
        int size2 = arrayList.size();
        if (size != size2) {
            Locale activeLocale = ServiceProvider.getInstance().getDeviceInfoService().getActiveLocale();
            if (size2 > 0) {
                str = String.format(activeLocale, "User has qualified for %d content card(s) for surface %s", Integer.valueOf(size2), surface.getUri());
            } else {
                str = String.format(activeLocale, "User has not qualified for any content card(s) for surface %s", surface.getUri());
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, str, new Object[0]);
        }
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
                            Proposition proposition2 = new Proposition(propositionInfo.id, propositionInfo.scope, propositionInfo.scopeDetails, new ArrayList<PropositionItem>(propositionItem) { // from class: com.adobe.marketing.mobile.messaging.EdgePersonalizationResponseHandler.4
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
                map.put(surface, list2);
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
                List<String> stringList = DataReader.getStringList(DataReader.getTypedMap(Object.class, detail, "data"), "remoteAssets");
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
}
