package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.launch.rulesengine.RuleMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONMeta.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONMeta;", "", JSONMeta.KEY_REEVALUATE, "", "(Z)V", "toMeta", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleMeta;", "toMeta$core_phoneRelease", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class JSONMeta {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_REEVALUATE = "reEvaluate";
    private final boolean reEvaluate;

    public /* synthetic */ JSONMeta(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    private JSONMeta(boolean z) {
        this.reEvaluate = z;
    }

    /* JADX INFO: compiled from: JSONMeta.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONMeta$Companion;", "", "()V", "KEY_REEVALUATE", "", "invoke", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONMeta;", "jsonObject", "Lorg/json/JSONObject;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JSONMeta invoke(JSONObject jsonObject) {
            return new JSONMeta(jsonObject != null ? jsonObject.optBoolean(JSONMeta.KEY_REEVALUATE, false) : false, null);
        }
    }

    public final /* synthetic */ RuleMeta toMeta$core_phoneRelease() {
        return new RuleMeta(this.reEvaluate);
    }
}
