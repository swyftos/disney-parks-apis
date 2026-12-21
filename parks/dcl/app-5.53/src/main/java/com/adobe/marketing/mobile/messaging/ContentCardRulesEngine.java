package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngine;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class ContentCardRulesEngine extends LaunchRulesEngine {
    final ExtensionApi extensionApi;

    ContentCardRulesEngine(String str, ExtensionApi extensionApi) {
        super(str, extensionApi);
        this.extensionApi = extensionApi;
    }

    Map<Surface, List<PropositionItem>> evaluate(Event event) {
        PropositionItem propositionItemFromRuleConsequence;
        ContentCardSchemaData contentCardSchemaData;
        Surface surfaceFromUriString;
        if (event == null) {
            throw new IllegalArgumentException("Cannot evaluate null event.");
        }
        List<RuleConsequence> listEvaluateEvent = evaluateEvent(event);
        if (MessagingUtils.isNullOrEmpty(listEvaluateEvent)) {
            return null;
        }
        HashMap map = new HashMap();
        for (RuleConsequence ruleConsequence : listEvaluateEvent) {
            if (ruleConsequence != null && (propositionItemFromRuleConsequence = PropositionItem.fromRuleConsequence(ruleConsequence)) != null && (contentCardSchemaData = propositionItemFromRuleConsequence.getContentCardSchemaData()) != null) {
                Map<String, Object> meta = contentCardSchemaData.getMeta();
                if (!MapUtils.isNullOrEmpty(meta) && (surfaceFromUriString = Surface.fromUriString(DataReader.optString(meta, "surface", ""))) != null) {
                    if (map.get(surfaceFromUriString) != null) {
                        ArrayList arrayList = new ArrayList((Collection) map.get(surfaceFromUriString));
                        arrayList.add(propositionItemFromRuleConsequence);
                        map.put(surfaceFromUriString, arrayList);
                    } else {
                        map.put(surfaceFromUriString, Collections.singletonList(propositionItemFromRuleConsequence));
                    }
                }
            }
        }
        return map;
    }
}
