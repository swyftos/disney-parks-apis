package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.launch.rulesengine.json.JSONRulesParser;
import com.adobe.marketing.mobile.services.Log;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ParsedPropositions {
    private static final String SELF_TAG = "ParsedPropositions";
    Map<Surface, List<Proposition>> contentCardPropositionsToPersist;
    Map<Surface, List<Proposition>> propositionsToCache;
    Map<Surface, List<Proposition>> propositionsToPersist;
    final Map<String, PropositionInfo> propositionInfoToCache = new HashMap();
    final Map<SchemaType, Map<Surface, List<LaunchRule>>> surfaceRulesBySchemaType = new HashMap();

    ParsedPropositions(Map<Surface, List<Proposition>> map, List<Surface> list, ExtensionApi extensionApi, boolean z) {
        RuleConsequence ruleConsequence;
        PropositionItem propositionItemFromRuleConsequence;
        this.propositionsToCache = new HashMap();
        this.propositionsToPersist = new HashMap();
        this.contentCardPropositionsToPersist = new HashMap();
        for (List<Proposition> list2 : map.values()) {
            Collections.sort(list2, new Comparator() { // from class: com.adobe.marketing.mobile.messaging.ParsedPropositions$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Integer.compare(((Proposition) obj).getRank(), ((Proposition) obj2).getRank());
                }
            });
            for (Proposition proposition : list2) {
                if (proposition != null) {
                    String scope = proposition.getScope();
                    Iterator<Surface> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().getUri().equals(scope)) {
                                if (!MessagingUtils.isNullOrEmpty(proposition.getItems())) {
                                    Surface surfaceFromUriString = Surface.fromUriString(scope);
                                    PropositionItem propositionItem = proposition.getItems().get(0);
                                    int i = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[propositionItem.getSchema().ordinal()];
                                    if (i != 2) {
                                        switch (i) {
                                            case 6:
                                                JSONObject jSONObject = new JSONObject(propositionItem.getItemData());
                                                List<LaunchRule> list3 = JSONRulesParser.parse(!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject), extensionApi);
                                                if (!MessagingUtils.isNullOrEmpty(list3)) {
                                                    for (LaunchRule launchRule : list3) {
                                                        List<RuleConsequence> consequenceList = launchRule.getConsequenceList();
                                                        if (MessagingUtils.isNullOrEmpty(consequenceList) || (propositionItemFromRuleConsequence = PropositionItem.fromRuleConsequence((ruleConsequence = consequenceList.get(0)))) == null) {
                                                        }
                                                        int i2 = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[propositionItemFromRuleConsequence.getSchema().ordinal()];
                                                        if (i2 == 1 || i2 == 2) {
                                                            this.propositionInfoToCache.put(ruleConsequence.getId(), PropositionInfo.createFromProposition(proposition));
                                                            this.propositionsToPersist = MessagingUtils.updatePropositionMapForSurface(surfaceFromUriString, proposition, this.propositionsToPersist);
                                                            mergeRules(launchRule, surfaceFromUriString, SchemaType.INAPP);
                                                        } else if (i2 == 3 || i2 == 4) {
                                                            this.propositionInfoToCache.put(ruleConsequence.getId(), PropositionInfo.createFromProposition(proposition));
                                                            if (z) {
                                                                this.contentCardPropositionsToPersist = MessagingUtils.updatePropositionMapForSurface(surfaceFromUriString, proposition, this.contentCardPropositionsToPersist);
                                                            }
                                                            mergeRules(launchRule, surfaceFromUriString, SchemaType.CONTENT_CARD);
                                                        } else if (i2 == 5) {
                                                            mergeRules(launchRule, surfaceFromUriString, SchemaType.EVENT_HISTORY_OPERATION);
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                }
                                                break;
                                            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                                            case 8:
                                                break;
                                            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                                                this.propositionsToCache = MessagingUtils.updatePropositionMapForSurface(surfaceFromUriString, proposition, this.propositionsToCache);
                                                break;
                                        }
                                    }
                                    this.propositionsToCache = MessagingUtils.updatePropositionMapForSurface(surfaceFromUriString, proposition, this.propositionsToCache);
                                    break;
                                }
                                break;
                            }
                        } else {
                            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Ignoring proposition where scope (%s) does not match one of the expected surfaces (%s).", scope, list.toString());
                            break;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ParsedPropositions$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType;

        static {
            int[] iArr = new int[SchemaType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType = iArr;
            try {
                iArr[SchemaType.INAPP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.DEFAULT_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.CONTENT_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.FEED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.EVENT_HISTORY_OPERATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.RULESET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.JSON_CONTENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.HTML_CONTENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.INBOX.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private void mergeRules(LaunchRule launchRule, Surface surface, SchemaType schemaType) {
        Map<Surface, List<LaunchRule>> map;
        if (this.surfaceRulesBySchemaType.get(schemaType) != null) {
            map = this.surfaceRulesBySchemaType.get(schemaType);
        } else {
            map = new HashMap<>();
        }
        this.surfaceRulesBySchemaType.put(schemaType, InternalMessagingUtils.updateRuleMapForSurface(surface, launchRule, map));
    }
}
