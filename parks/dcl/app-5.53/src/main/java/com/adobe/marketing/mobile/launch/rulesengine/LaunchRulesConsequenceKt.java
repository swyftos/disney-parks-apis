package com.adobe.marketing.mobile.launch.rulesengine;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LaunchRulesConsequence.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\"\"\u0010\u0000\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b\"\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u0006*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"eventData", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "getEventData", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;)Ljava/util/Map;", "eventDataAction", "", "getEventDataAction", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;)Ljava/lang/String;", "eventSource", "getEventSource", "eventType", "getEventType", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LaunchRulesConsequenceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<?, ?> getEventData(RuleConsequence ruleConsequence) {
        Map<String, Object> detail = ruleConsequence.getDetail();
        Object obj = detail != null ? detail.get("eventdata") : null;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEventSource(RuleConsequence ruleConsequence) {
        Map<String, Object> detail = ruleConsequence.getDetail();
        Object obj = detail != null ? detail.get("source") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEventType(RuleConsequence ruleConsequence) {
        Map<String, Object> detail = ruleConsequence.getDetail();
        Object obj = detail != null ? detail.get("type") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEventDataAction(RuleConsequence ruleConsequence) {
        Map<String, Object> detail = ruleConsequence.getDetail();
        Object obj = detail != null ? detail.get("eventdataaction") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
