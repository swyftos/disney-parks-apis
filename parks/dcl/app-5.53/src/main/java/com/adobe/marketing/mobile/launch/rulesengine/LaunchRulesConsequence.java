package com.adobe.marketing.mobile.launch.rulesengine;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.internal.util.EventDataMerger;
import com.adobe.marketing.mobile.internal.util.MapExtensionsKt;
import com.adobe.marketing.mobile.rulesengine.DelimiterPair;
import com.adobe.marketing.mobile.rulesengine.Template;
import com.adobe.marketing.mobile.rulesengine.TokenFinder;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.EventDataUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LaunchRulesConsequence.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bJ\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u001c\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bJ8\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\f2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0016H\u0002J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J8\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\f2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0016H\u0002J\u0018\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J(\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J8\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00162\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesConsequence;", "", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "dispatchChainedEventsCount", "", "", "", "logTag", "evaluate", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;", "matchedRules", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "generateConsequenceEvent", "consequence", "parentEvent", "process", "processAttachDataConsequence", "", "eventData", "processDispatchConsequence", "processModifyDataConsequence", "replaceToken", "tokenFinder", "Lcom/adobe/marketing/mobile/rulesengine/TokenFinder;", "value", "detail", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nLaunchRulesConsequence.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchRulesConsequence.kt\ncom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesConsequence\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,348:1\n1855#2:349\n1855#2,2:350\n1856#2:352\n1549#2:353\n1620#2,3:354\n483#3,7:357\n*S KotlinDebug\n*F\n+ 1 LaunchRulesConsequence.kt\ncom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesConsequence\n*L\n134#1:349\n135#1:350,2\n134#1:352\n175#1:353\n175#1:354,3\n297#1:357,7\n*E\n"})
public final class LaunchRulesConsequence {
    private static final String CONSEQUENCE_DETAIL_ACTION_COPY = "copy";
    private static final String CONSEQUENCE_DETAIL_ACTION_NEW = "new";
    private static final String CONSEQUENCE_DISPATCH_EVENT_NAME = "Dispatch Consequence Result";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_CONSEQUENCE = "triggeredconsequence";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_DETAIL = "detail";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_ID = "id";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_TYPE = "type";
    private static final String CONSEQUENCE_EVENT_NAME = "Rules Consequence Event";
    private static final String CONSEQUENCE_TYPE_ADD = "add";
    private static final String CONSEQUENCE_TYPE_DISPATCH = "dispatch";
    private static final String CONSEQUENCE_TYPE_MOD = "mod";
    private static final String LAUNCH_RULE_TOKEN_LEFT_DELIMITER = "{%";
    private static final String LAUNCH_RULE_TOKEN_RIGHT_DELIMITER = "%}";
    private static final int MAX_CHAINED_CONSEQUENCE_COUNT = 1;
    private Map<String, Integer> dispatchChainedEventsCount;
    private final ExtensionApi extensionApi;
    private final String logTag;

    public LaunchRulesConsequence(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.extensionApi = extensionApi;
        this.logTag = "LaunchRulesConsequence";
        this.dispatchChainedEventsCount = new LinkedHashMap();
    }

    public final Event process(Event event, List<LaunchRule> matchedRules) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(matchedRules, "matchedRules");
        Integer numRemove = this.dispatchChainedEventsCount.remove(event.getUniqueIdentifier());
        int iIntValue = numRemove != null ? numRemove.intValue() : 0;
        LaunchTokenFinder launchTokenFinder = new LaunchTokenFinder(event, this.extensionApi);
        Iterator<LaunchRule> it = matchedRules.iterator();
        Event eventCloneWithEventData = event;
        while (it.hasNext()) {
            Iterator<RuleConsequence> it2 = it.next().getConsequenceList().iterator();
            while (it2.hasNext()) {
                RuleConsequence ruleConsequenceReplaceToken = replaceToken(it2.next(), (TokenFinder) launchTokenFinder);
                String type = ruleConsequenceReplaceToken.getType();
                int iHashCode = type.hashCode();
                if (iHashCode != 96417) {
                    if (iHashCode != 108290) {
                        if (iHashCode != 284771450 || !type.equals(CONSEQUENCE_TYPE_DISPATCH)) {
                            Event eventGenerateConsequenceEvent = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventGenerateConsequenceEvent.getUniqueIdentifier(), new Object[0]);
                            this.extensionApi.dispatch(eventGenerateConsequenceEvent);
                        } else if (iIntValue >= 1) {
                            Log.warning(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process dispatch consequence, max chained dispatch consequences limit of 1met for this event uuid " + event.getUniqueIdentifier(), new Object[0]);
                        } else {
                            Event eventProcessDispatchConsequence = processDispatchConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            if (eventProcessDispatchConsequence != null) {
                                Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "processDispatchConsequence - Dispatching event - " + eventProcessDispatchConsequence.getUniqueIdentifier(), new Object[0]);
                                this.extensionApi.dispatch(eventProcessDispatchConsequence);
                                Map<String, Integer> map = this.dispatchChainedEventsCount;
                                String uniqueIdentifier = eventProcessDispatchConsequence.getUniqueIdentifier();
                                Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "dispatchEvent.uniqueIdentifier");
                                map.put(uniqueIdentifier, Integer.valueOf(iIntValue + 1));
                            }
                        }
                    } else if (type.equals(CONSEQUENCE_TYPE_MOD)) {
                        Map<String, Object> mapProcessModifyDataConsequence = processModifyDataConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData.getEventData());
                        if (mapProcessModifyDataConsequence != null) {
                            eventCloneWithEventData = eventCloneWithEventData.cloneWithEventData(mapProcessModifyDataConsequence);
                            Intrinsics.checkNotNullExpressionValue(eventCloneWithEventData, "processedEvent.cloneWith…ntData(modifiedEventData)");
                        }
                    } else {
                        Event eventGenerateConsequenceEvent2 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                        Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventGenerateConsequenceEvent2.getUniqueIdentifier(), new Object[0]);
                        this.extensionApi.dispatch(eventGenerateConsequenceEvent2);
                    }
                } else if (type.equals(CONSEQUENCE_TYPE_ADD)) {
                    Map<String, Object> mapProcessAttachDataConsequence = processAttachDataConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData.getEventData());
                    if (mapProcessAttachDataConsequence != null) {
                        eventCloneWithEventData = eventCloneWithEventData.cloneWithEventData(mapProcessAttachDataConsequence);
                        Intrinsics.checkNotNullExpressionValue(eventCloneWithEventData, "processedEvent.cloneWith…ntData(attachedEventData)");
                    }
                } else {
                    Event eventGenerateConsequenceEvent3 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                    Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventGenerateConsequenceEvent3.getUniqueIdentifier(), new Object[0]);
                    this.extensionApi.dispatch(eventGenerateConsequenceEvent3);
                }
            }
        }
        return eventCloneWithEventData;
    }

    public final List<RuleConsequence> evaluate(Event event, List<LaunchRule> matchedRules) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(matchedRules, "matchedRules");
        ArrayList arrayList = new ArrayList();
        LaunchTokenFinder launchTokenFinder = new LaunchTokenFinder(event, this.extensionApi);
        Iterator<T> it = matchedRules.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((LaunchRule) it.next()).getConsequenceList().iterator();
            while (it2.hasNext()) {
                arrayList.add(replaceToken((RuleConsequence) it2.next(), (TokenFinder) launchTokenFinder));
            }
        }
        return arrayList;
    }

    private final RuleConsequence replaceToken(RuleConsequence consequence, TokenFinder tokenFinder) {
        return new RuleConsequence(consequence.getId(), consequence.getType(), replaceToken((Map<String, ? extends Object>) consequence.getDetail(), tokenFinder));
    }

    private final Object replaceToken(Object value, TokenFinder tokenFinder) {
        if (value instanceof String) {
            return replaceToken((String) value, tokenFinder);
        }
        if (value instanceof Map) {
            return replaceToken(EventDataUtils.castFromGenericType((Map) value), tokenFinder);
        }
        return value instanceof List ? replaceToken((List<? extends Object>) value, tokenFinder) : value;
    }

    private final Map<String, Object> replaceToken(Map<String, ? extends Object> detail, TokenFinder tokenFinder) {
        if (detail == null || detail.isEmpty()) {
            return null;
        }
        Map<String, Object> mutableMap = MapsKt.toMutableMap(detail);
        for (Map.Entry<String, ? extends Object> entry : detail.entrySet()) {
            mutableMap.put(entry.getKey(), replaceToken(entry.getValue(), tokenFinder));
        }
        return mutableMap;
    }

    private final List<Object> replaceToken(List<? extends Object> value, TokenFinder tokenFinder) {
        List<? extends Object> list = value;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(replaceToken(it.next(), tokenFinder));
        }
        return arrayList;
    }

    private final String replaceToken(String value, TokenFinder tokenFinder) {
        String strRender = new Template(value, new DelimiterPair(LAUNCH_RULE_TOKEN_LEFT_DELIMITER, LAUNCH_RULE_TOKEN_RIGHT_DELIMITER)).render(tokenFinder, LaunchRuleTransformer.INSTANCE.createTransforming());
        Intrinsics.checkNotNullExpressionValue(strRender, "template.render(tokenFin…mer.createTransforming())");
        return strRender;
    }

    private final Map<String, Object> processAttachDataConsequence(RuleConsequence consequence, Map<String, ? extends Object> eventData) {
        Map mapCastFromGenericType = EventDataUtils.castFromGenericType(LaunchRulesConsequenceKt.getEventData(consequence));
        if (mapCastFromGenericType == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process an AttachDataConsequence Event, 'eventData' is missing from 'details'", new Object[0]);
            return null;
        }
        if (eventData == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process an AttachDataConsequence Event, 'eventData' is missing from original event", new Object[0]);
            return null;
        }
        if (Log.getLogLevel() == LoggingMode.VERBOSE) {
            Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Attaching event data with " + MapExtensionsKt.prettify(mapCastFromGenericType), new Object[0]);
        }
        return EventDataMerger.merge(mapCastFromGenericType, eventData, false);
    }

    private final Map<String, Object> processModifyDataConsequence(RuleConsequence consequence, Map<String, ? extends Object> eventData) {
        Map mapCastFromGenericType = EventDataUtils.castFromGenericType(LaunchRulesConsequenceKt.getEventData(consequence));
        if (mapCastFromGenericType == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a ModifyDataConsequence Event, 'eventData' is missing from 'details'", new Object[0]);
            return null;
        }
        if (eventData == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a ModifyDataConsequence Event, 'eventData' is missing from original event", new Object[0]);
            return null;
        }
        if (Log.getLogLevel() == LoggingMode.VERBOSE) {
            Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Modifying event data with " + MapExtensionsKt.prettify(mapCastFromGenericType), new Object[0]);
        }
        return EventDataMerger.merge(mapCastFromGenericType, eventData, true);
    }

    private final Event processDispatchConsequence(RuleConsequence consequence, Event parentEvent) {
        Map<String, Object> eventData;
        String eventType = LaunchRulesConsequenceKt.getEventType(consequence);
        LinkedHashMap linkedHashMap = null;
        if (eventType != null) {
            String eventSource = LaunchRulesConsequenceKt.getEventSource(consequence);
            if (eventSource != null) {
                String eventDataAction = LaunchRulesConsequenceKt.getEventDataAction(consequence);
                if (eventDataAction == null) {
                    Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a DispatchConsequence Event, 'eventdataaction' is missing from 'details'", new Object[0]);
                    return null;
                }
                if (Intrinsics.areEqual(eventDataAction, CONSEQUENCE_DETAIL_ACTION_COPY)) {
                    eventData = parentEvent.getEventData();
                } else if (Intrinsics.areEqual(eventDataAction, CONSEQUENCE_DETAIL_ACTION_NEW)) {
                    Map mapCastFromGenericType = EventDataUtils.castFromGenericType(LaunchRulesConsequenceKt.getEventData(consequence));
                    if (mapCastFromGenericType != null) {
                        linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : mapCastFromGenericType.entrySet()) {
                            if (entry.getValue() != null) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    eventData = linkedHashMap;
                } else {
                    Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a DispatchConsequence Event, unsupported 'eventdataaction', expected values copy/new", new Object[0]);
                    return null;
                }
                return new Event.Builder(CONSEQUENCE_DISPATCH_EVENT_NAME, eventType, eventSource).setEventData(eventData).chainToParentEvent(parentEvent).build();
            }
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a DispatchConsequence Event, 'source' is missing from 'details'", new Object[0]);
            return null;
        }
        Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a DispatchConsequence Event, 'type' is missing from 'details'", new Object[0]);
        return null;
    }

    private final Event generateConsequenceEvent(RuleConsequence consequence, Event parentEvent) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("detail", consequence.getDetail());
        linkedHashMap.put("id", consequence.getId());
        linkedHashMap.put("type", consequence.getType());
        Event eventBuild = new Event.Builder(CONSEQUENCE_EVENT_NAME, EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT).setEventData(MapsKt.mapOf(TuplesKt.to("triggeredconsequence", linkedHashMap))).chainToParentEvent(parentEvent).build();
        Intrinsics.checkNotNullExpressionValue(eventBuild, "Builder(\n            CON…ent)\n            .build()");
        return eventBuild;
    }
}
