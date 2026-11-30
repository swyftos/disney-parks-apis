package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.util.DataReader;
import com.disney.id.android.Guest;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LaunchRulesConsequence.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\"&\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u0002*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\"\u0010\n\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006\"\u001a\u0010\f\u001a\u0004\u0018\u00010\u0002*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\t\"\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u0002*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t\"\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u0002*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\t\"\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u0002*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"detailData", "", "", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "getDetailData", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;)Ljava/util/Map;", "detailId", "getDetailId", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;)Ljava/lang/String;", "eventData", "getEventData", "eventDataAction", "getEventDataAction", "eventSource", "getEventSource", "eventType", "getEventType", "schema", "getSchema", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LaunchRulesConsequenceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<?, ?> getEventData(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("eventdata");
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEventSource(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEventType(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("type");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEventDataAction(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("eventdataaction");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getDetailId(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getSchema(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("schema");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> getDetailData(RuleConsequence ruleConsequence) {
        return DataReader.optTypedMap(Object.class, ruleConsequence.getDetail(), Guest.DATA, null);
    }
}
