package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.services.Log;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONConsequence.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\nR\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONConsequence;", "", "id", "", "type", "detail", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toRuleConsequence", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "toRuleConsequence$core_phoneRelease", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class JSONConsequence {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_DETAIL = "detail";
    private static final String KEY_ID = "id";
    private static final String KEY_TYPE = "type";
    private final Map<String, Object> detail;
    private final String id;
    private final String type;

    public /* synthetic */ JSONConsequence(String str, String str2, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map);
    }

    private JSONConsequence(String str, String str2, Map<String, ? extends Object> map) {
        this.id = str;
        this.type = str2;
        this.detail = map;
    }

    /* JADX INFO: compiled from: JSONConsequence.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0086\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONConsequence$Companion;", "", "()V", "KEY_DETAIL", "", "KEY_ID", "KEY_TYPE", "invoke", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONConsequence;", "jsonObject", "Lorg/json/JSONObject;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JSONConsequence invoke(JSONObject jsonObject) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (jsonObject == null) {
                return null;
            }
            String strOptString = jsonObject.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(KEY_ID)");
            String strOptString2 = jsonObject.optString("type");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(KEY_TYPE)");
            JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("detail");
            return new JSONConsequence(strOptString, strOptString2, jSONObjectOptJSONObject != null ? JSONExtensionsKt.toMap(jSONObjectOptJSONObject) : null, defaultConstructorMarker);
        }
    }

    public final /* synthetic */ RuleConsequence toRuleConsequence$core_phoneRelease() {
        if (this.id.length() == 0) {
            Log.warning(CoreConstants.LOG_TAG, "JSONConsequence", "Unable to find required field \"id\" in rules consequence.", new Object[0]);
            return null;
        }
        if (this.type.length() == 0) {
            Log.warning(CoreConstants.LOG_TAG, "JSONConsequence", "Unable to find required field \"type\" in rules consequence.", new Object[0]);
            return null;
        }
        Map<String, Object> map = this.detail;
        if (map == null || map.isEmpty()) {
            Log.warning(CoreConstants.LOG_TAG, "JSONConsequence", "Unable to find required field \"detail\" in rules consequence.", new Object[0]);
            return null;
        }
        return new RuleConsequence(this.id, this.type, this.detail);
    }
}
