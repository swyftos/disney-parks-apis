package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONCondition.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "", "()V", "toEvaluable", "Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class JSONCondition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_DEFINITION = "definition";
    private static final String KEY_TYPE = "type";
    private static final String LOG_TAG = "JSONCondition";
    private static final String TYPE_VALUE_GROUP = "group";
    private static final String TYPE_VALUE_HISTORICAL = "historical";
    private static final String TYPE_VALUE_MATCHER = "matcher";

    public abstract /* synthetic */ Evaluable toEvaluable();

    /* JADX INFO: compiled from: JSONCondition.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition$Companion;", "", "()V", "KEY_DEFINITION", "", "KEY_TYPE", "LOG_TAG", "TYPE_VALUE_GROUP", "TYPE_VALUE_HISTORICAL", "TYPE_VALUE_MATCHER", "build", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "jsonCondition", "Lorg/json/JSONObject;", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "build$core_phoneRelease", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final /* synthetic */ JSONCondition build$core_phoneRelease(JSONObject jsonCondition, ExtensionApi extensionApi) {
            Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
            if (jsonCondition == null) {
                return null;
            }
            try {
                String string = jsonCondition.getString("type");
                if (string != null) {
                    int iHashCode = string.hashCode();
                    if (iHashCode != 98629247) {
                        if (iHashCode != 840862002) {
                            if (iHashCode == 1950555338 && string.equals(JSONCondition.TYPE_VALUE_HISTORICAL)) {
                                JSONDefinition.Companion companion = JSONDefinition.INSTANCE;
                                JSONObject jSONObject = jsonCondition.getJSONObject(JSONCondition.KEY_DEFINITION);
                                Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonCondition.getJSONObj…                        )");
                                return new HistoricalCondition(companion.buildDefinitionFromJSON$core_phoneRelease(jSONObject, extensionApi), extensionApi);
                            }
                        } else if (string.equals(JSONCondition.TYPE_VALUE_MATCHER)) {
                            JSONDefinition.Companion companion2 = JSONDefinition.INSTANCE;
                            JSONObject jSONObject2 = jsonCondition.getJSONObject(JSONCondition.KEY_DEFINITION);
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "jsonCondition.getJSONObj…                        )");
                            return new MatcherCondition(companion2.buildDefinitionFromJSON$core_phoneRelease(jSONObject2, extensionApi));
                        }
                    } else if (string.equals(JSONCondition.TYPE_VALUE_GROUP)) {
                        JSONDefinition.Companion companion3 = JSONDefinition.INSTANCE;
                        JSONObject jSONObject3 = jsonCondition.getJSONObject(JSONCondition.KEY_DEFINITION);
                        Intrinsics.checkNotNullExpressionValue(jSONObject3, "jsonCondition.getJSONObj…                        )");
                        return new GroupCondition(companion3.buildDefinitionFromJSON$core_phoneRelease(jSONObject3, extensionApi));
                    }
                }
                Log.error(LaunchRulesEngineConstants.LOG_TAG, JSONCondition.LOG_TAG, "Unsupported condition type - " + string, new Object[0]);
                return null;
            } catch (Exception e) {
                Log.error(LaunchRulesEngineConstants.LOG_TAG, JSONCondition.LOG_TAG, "Failed to parse [rule.condition] JSON, the error is: " + e.getMessage(), new Object[0]);
                return null;
            }
        }
    }
}
