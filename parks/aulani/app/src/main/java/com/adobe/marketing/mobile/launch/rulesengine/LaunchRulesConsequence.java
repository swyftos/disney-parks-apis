package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.util.EventDataMerger;
import com.adobe.marketing.mobile.internal.util.EventExtensionKt;
import com.adobe.marketing.mobile.internal.util.MapExtensionsKt;
import com.adobe.marketing.mobile.rulesengine.DelimiterPair;
import com.adobe.marketing.mobile.rulesengine.Template;
import com.adobe.marketing.mobile.rulesengine.TokenFinder;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.EventDataUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LaunchRulesConsequence.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0010J\u0018\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0010J\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0010J\u001c\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0010J8\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001d2\u0006\u0010\u0016\u001a\u00020\u00112\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001dH\u0002J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J8\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001d2\u0006\u0010\u0016\u001a\u00020\u00112\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001dH\u0002J\u0018\u0010#\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J\u0018\u0010$\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&H\u0002J\u001c\u0010$\u001a\u0004\u0018\u00010\u00012\b\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010%\u001a\u00020&H\u0002J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&H\u0002J(\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00102\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00102\u0006\u0010%\u001a\u00020&H\u0002J4\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001d2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001d2\u0006\u0010%\u001a\u00020&H\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\u00020\u000b*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006*"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesConsequence;", "", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "dispatchChainedEventsCount", "", "", "", "logTag", "hasReevaluableSupportedConsequence", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "getHasReevaluableSupportedConsequence", "(Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;)Z", "evaluate", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "event", "Lcom/adobe/marketing/mobile/Event;", "matchedRules", "generateConsequenceEvent", "consequence", "parentEvent", "getReevaluableRules", "rules", "getRulesToHoldForReevaluation", "process", "processAttachDataConsequence", "", "eventData", "processDispatchConsequence", "processEventHistoryOperation", "", "processModifyDataConsequence", "processSchemaConsequence", "replaceToken", "tokenFinder", "Lcom/adobe/marketing/mobile/rulesengine/TokenFinder;", "value", "detail", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LaunchRulesConsequence {
    private static final long ASYNC_TIMEOUT = 1000;
    private static final String CONSEQUENCE_DETAIL_ACTION_COPY = "copy";
    private static final String CONSEQUENCE_DETAIL_ACTION_NEW = "new";
    private static final String CONSEQUENCE_DISPATCH_EVENT_NAME = "Dispatch Consequence Result";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_CONSEQUENCE = "triggeredconsequence";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_DETAIL = "detail";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_ID = "id";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_TYPE = "type";
    private static final String CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT = "insert";
    private static final String CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT_IF_NOT_EXISTS = "insertIfNotExists";
    private static final String CONSEQUENCE_EVENT_NAME = "Rules Consequence Event";
    private static final String CONSEQUENCE_SCHEMA_EVENT_HISTORY = "https://ns.adobe.com/personalization/eventHistoryOperation";
    private static final String CONSEQUENCE_TYPE_ADD = "add";
    private static final String CONSEQUENCE_TYPE_DISPATCH = "dispatch";
    private static final String CONSEQUENCE_TYPE_MOD = "mod";
    private static final String EVENT_HISTORY_CONTENT_KEY = "content";
    private static final String EVENT_HISTORY_OPERATION_KEY = "operation";
    private static final String LAUNCH_RULE_TOKEN_LEFT_DELIMITER = "{%";
    private static final String LAUNCH_RULE_TOKEN_RIGHT_DELIMITER = "%}";
    private static final int MAX_CHAINED_CONSEQUENCE_COUNT = 1;
    private Map<String, Integer> dispatchChainedEventsCount;
    private final ExtensionApi extensionApi;
    private final String logTag;
    private static final String CONSEQUENCE_TYPE_SCHEMA = "schema";
    private static final Set<String> REEVALUABLE_CONSEQUENCE_TYPES = SetsKt.setOf(CONSEQUENCE_TYPE_SCHEMA);

    public LaunchRulesConsequence(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.extensionApi = extensionApi;
        this.logTag = "LaunchRulesConsequence";
        this.dispatchChainedEventsCount = new LinkedHashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Event process(Event event, List<LaunchRule> matchedRules) {
        Intrinsics.checkNotNullParameter(event, "event");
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
                switch (type.hashCode()) {
                    case -907987551:
                        if (!type.equals(CONSEQUENCE_TYPE_SCHEMA)) {
                            Event eventGenerateConsequenceEvent = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventGenerateConsequenceEvent.getUniqueIdentifier(), new Object[0]);
                            this.extensionApi.dispatch(eventGenerateConsequenceEvent);
                        } else {
                            processSchemaConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData);
                        }
                        break;
                    case 96417:
                        if (!type.equals(CONSEQUENCE_TYPE_ADD)) {
                            Event eventGenerateConsequenceEvent2 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventGenerateConsequenceEvent2.getUniqueIdentifier(), new Object[0]);
                            this.extensionApi.dispatch(eventGenerateConsequenceEvent2);
                        } else {
                            Map<String, Object> mapProcessAttachDataConsequence = processAttachDataConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData.getEventData());
                            if (mapProcessAttachDataConsequence != null) {
                                eventCloneWithEventData = eventCloneWithEventData.cloneWithEventData(mapProcessAttachDataConsequence);
                                Intrinsics.checkNotNullExpressionValue(eventCloneWithEventData, "processedEvent.cloneWith…ntData(attachedEventData)");
                            }
                        }
                        break;
                    case 108290:
                        if (!type.equals(CONSEQUENCE_TYPE_MOD)) {
                            Event eventGenerateConsequenceEvent3 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventGenerateConsequenceEvent3.getUniqueIdentifier(), new Object[0]);
                            this.extensionApi.dispatch(eventGenerateConsequenceEvent3);
                        } else {
                            Map<String, Object> mapProcessModifyDataConsequence = processModifyDataConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData.getEventData());
                            if (mapProcessModifyDataConsequence != null) {
                                eventCloneWithEventData = eventCloneWithEventData.cloneWithEventData(mapProcessModifyDataConsequence);
                                Intrinsics.checkNotNullExpressionValue(eventCloneWithEventData, "processedEvent.cloneWith…ntData(modifiedEventData)");
                            }
                        }
                        break;
                    case 284771450:
                        if (!type.equals(CONSEQUENCE_TYPE_DISPATCH)) {
                            Event eventGenerateConsequenceEvent4 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventGenerateConsequenceEvent4.getUniqueIdentifier(), new Object[0]);
                            this.extensionApi.dispatch(eventGenerateConsequenceEvent4);
                        } else if (iIntValue < 1) {
                            Event eventProcessDispatchConsequence = processDispatchConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            if (eventProcessDispatchConsequence != null) {
                                Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "processDispatchConsequence - Dispatching event - " + eventProcessDispatchConsequence.getUniqueIdentifier(), new Object[0]);
                                this.extensionApi.dispatch(eventProcessDispatchConsequence);
                                Map<String, Integer> map = this.dispatchChainedEventsCount;
                                String uniqueIdentifier = eventProcessDispatchConsequence.getUniqueIdentifier();
                                Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "dispatchEvent.uniqueIdentifier");
                                map.put(uniqueIdentifier, Integer.valueOf(iIntValue + 1));
                            }
                        } else {
                            Log.warning(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process dispatch consequence, max chained dispatch consequences limit of 1met for this event uuid " + event.getUniqueIdentifier(), new Object[0]);
                        }
                        break;
                    default:
                        Event eventGenerateConsequenceEvent5 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                        Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventGenerateConsequenceEvent5.getUniqueIdentifier(), new Object[0]);
                        this.extensionApi.dispatch(eventGenerateConsequenceEvent5);
                        break;
                }
            }
        }
        return eventCloneWithEventData;
    }

    public final List<RuleConsequence> evaluate(Event event, List<LaunchRule> matchedRules) {
        Intrinsics.checkNotNullParameter(event, "event");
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

    public final List<LaunchRule> getReevaluableRules(List<LaunchRule> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        ArrayList arrayList = new ArrayList();
        for (Object obj : rules) {
            LaunchRule launchRule = (LaunchRule) obj;
            if (launchRule.getMeta().getReEvaluate() && getHasReevaluableSupportedConsequence(launchRule)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<LaunchRule> getRulesToHoldForReevaluation(List<LaunchRule> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        ArrayList arrayList = new ArrayList();
        for (Object obj : rules) {
            if (getHasReevaluableSupportedConsequence((LaunchRule) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final boolean getHasReevaluableSupportedConsequence(LaunchRule launchRule) {
        List<RuleConsequence> consequenceList = launchRule.getConsequenceList();
        if ((consequenceList instanceof Collection) && consequenceList.isEmpty()) {
            return false;
        }
        Iterator<T> it = consequenceList.iterator();
        while (it.hasNext()) {
            if (REEVALUABLE_CONSEQUENCE_TYPES.contains(((RuleConsequence) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    private final RuleConsequence replaceToken(RuleConsequence consequence, TokenFinder tokenFinder) {
        return new RuleConsequence(consequence.getId(), consequence.getType(), replaceToken((Map<String, ? extends Object>) consequence.getDetail(), tokenFinder));
    }

    private final Object replaceToken(Object value, TokenFinder tokenFinder) {
        if (value instanceof String) {
            return replaceToken((String) value, tokenFinder);
        }
        if (!(value instanceof Map)) {
            return value instanceof List ? replaceToken((List<? extends Object>) value, tokenFinder) : value;
        }
        Map<String, ? extends Object> mapCastFromGenericType = EventDataUtils.castFromGenericType((Map) value);
        Intrinsics.checkNotNullExpressionValue(mapCastFromGenericType, "castFromGenericType(value)");
        return replaceToken(mapCastFromGenericType, tokenFinder);
    }

    private final Map<String, Object> replaceToken(Map<String, ? extends Object> detail, TokenFinder tokenFinder) {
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
        Map<String, Object> mapCastFromGenericType = EventDataUtils.castFromGenericType(LaunchRulesConsequenceKt.getEventData(consequence));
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
        Map<String, Object> mapCastFromGenericType = EventDataUtils.castFromGenericType(LaunchRulesConsequenceKt.getEventData(consequence));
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
                    Map<String, Object> mapCastFromGenericType = EventDataUtils.castFromGenericType(LaunchRulesConsequenceKt.getEventData(consequence));
                    if (mapCastFromGenericType != null) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry<String, Object> entry : mapCastFromGenericType.entrySet()) {
                            if (entry.getValue() != null) {
                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                            }
                        }
                        linkedHashMap = linkedHashMap2;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final Event generateConsequenceEvent(RuleConsequence consequence, Event parentEvent) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("detail", consequence.getDetail());
        linkedHashMap.put("id", consequence.getId());
        linkedHashMap.put("type", consequence.getType());
        Event eventBuild = new Event.Builder(CONSEQUENCE_EVENT_NAME, EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT).setEventData(MapsKt.mapOf(TuplesKt.to("triggeredconsequence", linkedHashMap))).chainToParentEvent(parentEvent).build();
        Intrinsics.checkNotNullExpressionValue(eventBuild, "Builder(\n            CON…ent)\n            .build()");
        return eventBuild;
    }

    private final void processSchemaConsequence(RuleConsequence consequence, Event parentEvent) {
        if (LaunchRulesConsequenceKt.getDetailId(consequence) != null && LaunchRulesConsequenceKt.getSchema(consequence) != null && LaunchRulesConsequenceKt.getDetailData(consequence) != null) {
            if (Intrinsics.areEqual(LaunchRulesConsequenceKt.getSchema(consequence), CONSEQUENCE_SCHEMA_EVENT_HISTORY)) {
                processEventHistoryOperation(consequence, parentEvent);
                return;
            }
            Event eventGenerateConsequenceEvent = generateConsequenceEvent(consequence, parentEvent);
            Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventGenerateConsequenceEvent.getUniqueIdentifier(), new Object[0]);
            this.extensionApi.dispatch(eventGenerateConsequenceEvent);
            return;
        }
        Log.warning(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process Schema Consequence for consequence " + consequence.getId() + ", 'id', 'schema' or 'data' is missing from 'details'", new Object[0]);
    }

    private final void processEventHistoryOperation(final RuleConsequence consequence, final Event parentEvent) {
        Map detailData = LaunchRulesConsequenceKt.getDetailData(consequence);
        if (detailData == null || detailData.isEmpty()) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process eventHistoryOperation operation for consequence " + consequence.getId() + ", 'data' is missing from 'details'", new Object[0]);
            return;
        }
        final String strOptString = DataReader.optString(detailData, EVENT_HISTORY_OPERATION_KEY, "");
        String str = strOptString;
        if (str == null || StringsKt.isBlank(str)) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process eventHistoryOperation operation for consequence " + consequence.getId() + ", 'operation' is missing from 'details.data'", new Object[0]);
            return;
        }
        Map<String, Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, detailData, "content", null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty()) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process eventHistoryOperation operation for consequence " + consequence.getId() + ", 'content' is either missing or improperly formatted in 'details.data'", new Object[0]);
            return;
        }
        Event eventBuild = new Event.Builder(CONSEQUENCE_DISPATCH_EVENT_NAME, EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT).setEventData(mapOptTypedMap).chainToParentEvent(parentEvent).build();
        if (!Intrinsics.areEqual(strOptString, CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT) && !Intrinsics.areEqual(strOptString, CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT_IF_NOT_EXISTS)) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Event History operation for id " + consequence.getId() + " - Unsupported history operation '" + strOptString + '\'', new Object[0]);
            return;
        }
        Map<String, Object> eventData = eventBuild.getEventData();
        Intrinsics.checkNotNullExpressionValue(eventData, "eventToRecord.eventData");
        if (MapExtensionsKt.fnv1a32$default(eventData, null, 1, null) == 0) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Event History operation for id " + consequence.getId() + " - event hash is 0", new Object[0]);
            return;
        }
        if (Intrinsics.areEqual(strOptString, CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT_IF_NOT_EXISTS)) {
            final Ref.IntRef intRef = new Ref.IntRef();
            try {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                ExtensionApi extensionApi = this.extensionApi;
                Intrinsics.checkNotNullExpressionValue(eventBuild, "eventToRecord");
                extensionApi.getHistoricalEvents(new EventHistoryRequest[]{EventExtensionKt.toEventHistoryRequest$default(eventBuild, 0L, 0L, 3, null)}, false, new AdobeCallbackWithError<EventHistoryResult[]>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesConsequence.processEventHistoryOperation.1
                    @Override // com.adobe.marketing.mobile.AdobeCallback
                    public void call(EventHistoryResult[] results) {
                        Intrinsics.checkNotNullParameter(results, "results");
                        intRef.element = !(results.length == 0) ? results[0].count : -1;
                        countDownLatch.countDown();
                    }

                    @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                    public void fail(AdobeError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        intRef.element = -1;
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (intRef.element == -1) {
                    Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Event History operation for id " + consequence.getId() + " - Unable to retrieve historical events due to database error, skipping 'insertIfNotExists' operation", new Object[0]);
                    return;
                } else if (intRef.element >= 1) {
                    Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Event History operation for id " + consequence.getId() + " - Event already exists in history, skipping 'insertIfNotExists' operation", new Object[0]);
                    return;
                }
            } catch (Exception e) {
                Log.warning(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Event History operation for id " + consequence.getId() + " - Unable to retrieve historical events, caused by the exception: " + e.getLocalizedMessage(), new Object[0]);
                return;
            }
        }
        Log.trace(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Event History operation for id " + consequence.getId() + " - Recording event in history with operation '" + strOptString + '\'', new Object[0]);
        this.extensionApi.recordHistoricalEvent(eventBuild, new AdobeCallbackWithError<Boolean>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesConsequence.processEventHistoryOperation.2
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public /* bridge */ /* synthetic */ void call(Object obj) {
                call(((Boolean) obj).booleanValue());
            }

            public void call(boolean result) {
                if (result) {
                    LaunchRulesConsequence.this.extensionApi.dispatch(LaunchRulesConsequence.this.generateConsequenceEvent(consequence, parentEvent));
                } else {
                    Log.warning(LaunchRulesEngineConstants.LOG_TAG, LaunchRulesConsequence.this.logTag, "Event History operation for id " + consequence.getId() + " - Failed to record event in history for '" + strOptString + '\'', new Object[0]);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Log.warning(LaunchRulesEngineConstants.LOG_TAG, LaunchRulesConsequence.this.logTag, "Event History operation for id " + consequence.getId() + " - Failed to record event in history for '" + strOptString + "', caused by the error: " + error.getErrorName(), new Object[0]);
            }
        });
    }
}
