package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: JSONRulesParser.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRulesParser;", "", "()V", "LOG_TAG", "", "parse", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "jsonString", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class JSONRulesParser {
    public static final int $stable = 0;
    public static final JSONRulesParser INSTANCE = new JSONRulesParser();
    private static final String LOG_TAG = "JSONRulesParser";

    private JSONRulesParser() {
    }

    @JvmStatic
    public static final List<LaunchRule> parse(String jsonString, ExtensionApi extensionApi) {
        JSONRuleRoot jSONRuleRootInvoke;
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        try {
            Object objNextValue = new JSONTokener(jsonString).nextValue();
            if (!(objNextValue instanceof JSONObject) || (jSONRuleRootInvoke = JSONRuleRoot.INSTANCE.invoke((JSONObject) objNextValue)) == null) {
                return null;
            }
            return jSONRuleRootInvoke.toLaunchRules(extensionApi);
        } catch (Exception unused) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, "Failed to parse launch rules JSON: \n " + jsonString, new Object[0]);
        }
        return null;
    }
}
