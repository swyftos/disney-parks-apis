package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONRule.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0017\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRule;", "", JSONRule.KEY_CONDITION, "Lorg/json/JSONObject;", JSONRule.KEY_CONSEQUENCES, "Lorg/json/JSONArray;", JSONRule.KEY_META, "(Lorg/json/JSONObject;Lorg/json/JSONArray;Lorg/json/JSONObject;)V", "getCondition", "()Lorg/json/JSONObject;", "getConsequences", "()Lorg/json/JSONArray;", "getMeta", "toLaunchRule", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "toLaunchRule$core_phoneRelease", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class JSONRule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_CONDITION = "condition";
    private static final String KEY_CONSEQUENCES = "consequences";
    private static final String KEY_META = "meta";
    private static final String LOG_TAG = "JSONRule";
    private final JSONObject condition;
    private final JSONArray consequences;
    private final JSONObject meta;

    public /* synthetic */ JSONRule(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONObject, jSONArray, jSONObject2);
    }

    private JSONRule(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
        this.condition = jSONObject;
        this.consequences = jSONArray;
        this.meta = jSONObject2;
    }

    public final JSONObject getCondition() {
        return this.condition;
    }

    public final JSONArray getConsequences() {
        return this.consequences;
    }

    public final JSONObject getMeta() {
        return this.meta;
    }

    /* JADX INFO: compiled from: JSONRule.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0086\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRule$Companion;", "", "()V", "KEY_CONDITION", "", "KEY_CONSEQUENCES", "KEY_META", "LOG_TAG", "invoke", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRule;", "jsonObject", "Lorg/json/JSONObject;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JSONRule invoke(JSONObject jsonObject) throws JSONException {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (jsonObject == null) {
                return null;
            }
            JSONObject jSONObject = jsonObject.getJSONObject(JSONRule.KEY_CONDITION);
            JSONArray jSONArray = jsonObject.getJSONArray(JSONRule.KEY_CONSEQUENCES);
            JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject(JSONRule.KEY_META);
            if (jSONObject == null || jSONArray == null) {
                Log.error(LaunchRulesEngineConstants.LOG_TAG, JSONRule.LOG_TAG, "Failed to extract [rule.condition] or [rule.consequences].", new Object[0]);
                return null;
            }
            return new JSONRule(jSONObject, jSONArray, jSONObjectOptJSONObject, defaultConstructorMarker);
        }
    }

    public final /* synthetic */ LaunchRule toLaunchRule$core_phoneRelease(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        JSONCondition jSONConditionBuild$core_phoneRelease = JSONCondition.INSTANCE.build$core_phoneRelease(this.condition, extensionApi);
        Evaluable evaluable = jSONConditionBuild$core_phoneRelease != null ? jSONConditionBuild$core_phoneRelease.toEvaluable() : null;
        if (evaluable == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, "Failed to build LaunchRule from JSON, the [rule.condition] can't be parsed to Evaluable.", new Object[0]);
            return null;
        }
        return new LaunchRule(evaluable, JSONExtensionsKt.map(this.consequences, new Function1<Object, RuleConsequence>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONRule$toLaunchRule$consequenceList$1
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final RuleConsequence m121invoke(Object obj) throws Exception {
                RuleConsequence ruleConsequence$core_phoneRelease;
                Intrinsics.checkNotNullParameter(obj, "it");
                JSONConsequence jSONConsequenceInvoke = JSONConsequence.INSTANCE.invoke(obj instanceof JSONObject ? (JSONObject) obj : null);
                if (jSONConsequenceInvoke == null || (ruleConsequence$core_phoneRelease = jSONConsequenceInvoke.toRuleConsequence$core_phoneRelease()) == null) {
                    throw new Exception();
                }
                return ruleConsequence$core_phoneRelease;
            }
        }), JSONMeta.INSTANCE.invoke(this.meta).toMeta$core_phoneRelease());
    }
}
