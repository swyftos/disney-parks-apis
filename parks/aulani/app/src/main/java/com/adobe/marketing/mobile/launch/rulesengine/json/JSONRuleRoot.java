package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.services.Log;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONRuleRoot.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRuleRoot;", "", "version", "", "jsonArray", "Lorg/json/JSONArray;", "(Ljava/lang/String;Lorg/json/JSONArray;)V", "getJsonArray", "()Lorg/json/JSONArray;", "getVersion", "()Ljava/lang/String;", "toLaunchRules", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class JSONRuleRoot {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_RULES = "rules";
    private static final String KEY_VERSION = "version";
    private static final String LOG_TAG = "JSONRuleRoot";
    private final JSONArray jsonArray;
    private final String version;

    public /* synthetic */ JSONRuleRoot(String str, JSONArray jSONArray, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jSONArray);
    }

    /* JADX INFO: compiled from: JSONRuleRoot.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0086\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRuleRoot$Companion;", "", "()V", "KEY_RULES", "", "KEY_VERSION", "LOG_TAG", "invoke", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRuleRoot;", "jsonObject", "Lorg/json/JSONObject;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JSONRuleRoot invoke(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            String strOptString = jsonObject.optString("version", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray(JSONRuleRoot.KEY_RULES);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (jSONArrayOptJSONArray == null) {
                Log.error(LaunchRulesEngineConstants.LOG_TAG, JSONRuleRoot.LOG_TAG, "Failed to extract [launch_json.rules]", new Object[0]);
                return null;
            }
            Intrinsics.checkNotNullExpressionValue(strOptString, "version");
            return new JSONRuleRoot(strOptString, jSONArrayOptJSONArray, defaultConstructorMarker);
        }
    }

    private JSONRuleRoot(String str, JSONArray jSONArray) {
        this.version = str;
        this.jsonArray = jSONArray;
    }

    public final JSONArray getJsonArray() {
        return this.jsonArray;
    }

    public final String getVersion() {
        return this.version;
    }

    public final /* synthetic */ List toLaunchRules(final ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        return JSONExtensionsKt.map(this.jsonArray, new Function1<Object, LaunchRule>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONRuleRoot.toLaunchRules.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final LaunchRule m122invoke(Object obj) throws Exception {
                LaunchRule launchRule$core_phoneRelease;
                Intrinsics.checkNotNullParameter(obj, "it");
                JSONRule jSONRuleInvoke = JSONRule.INSTANCE.invoke(obj instanceof JSONObject ? (JSONObject) obj : null);
                if (jSONRuleInvoke == null || (launchRule$core_phoneRelease = jSONRuleInvoke.toLaunchRule$core_phoneRelease(extensionApi)) == null) {
                    throw new Exception();
                }
                return launchRule$core_phoneRelease;
            }
        });
    }
}
