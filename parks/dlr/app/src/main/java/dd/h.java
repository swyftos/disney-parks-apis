package dd;

import bd.LaunchRule;
import bd.RuleConsequence;
import com.adobe.marketing.mobile.ExtensionApi;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u000bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Ldd/h;", "", "Lorg/json/JSONObject;", "condition", "Lorg/json/JSONArray;", "consequences", "<init>", "(Lorg/json/JSONObject;Lorg/json/JSONArray;)V", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "Lbd/b;", "a", "(Lcom/adobe/marketing/mobile/ExtensionApi;)Lbd/b;", "Lorg/json/JSONObject;", "getCondition", "()Lorg/json/JSONObject;", "b", "Lorg/json/JSONArray;", "getConsequences", "()Lorg/json/JSONArray;", "c", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final JSONObject condition;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final JSONArray consequences;

    /* JADX INFO: renamed from: dd.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Ldd/h$a;", "", "<init>", "()V", "Lorg/json/JSONObject;", "jsonObject", "Ldd/h;", "a", "(Lorg/json/JSONObject;)Ldd/h;", "", "KEY_CONDITION", "Ljava/lang/String;", "KEY_CONSEQUENCES", "LOG_TAG", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final h a(@Nullable JSONObject jsonObject) throws JSONException {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (jsonObject == null) {
                return null;
            }
            JSONObject jSONObject = jsonObject.getJSONObject("condition");
            JSONArray jSONArray = jsonObject.getJSONArray("consequences");
            if (jSONObject != null && jSONArray != null) {
                return new h(jSONObject, jSONArray, defaultConstructorMarker);
            }
            t.b("LaunchRulesEngine", "JSONRule", "Failed to extract [rule.condition] or [rule.consequences].", new Object[0]);
            return null;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lbd/m;", "a", "(Ljava/lang/Object;)Lbd/m;"}, k = 3, mv = {1, 5, 1})
    static final class b extends Lambda implements Function1<Object, RuleConsequence> {
        public static final b l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RuleConsequence invoke(@NotNull Object obj) throws Exception {
            RuleConsequence ruleConsequenceA;
            Intrinsics.checkNotNullParameter(obj, "it");
            f fVarA = f.INSTANCE.a(obj instanceof JSONObject ? (JSONObject) obj : null);
            if (fVarA == null || (ruleConsequenceA = fVarA.a()) == null) {
                throw new Exception();
            }
            return ruleConsequenceA;
        }
    }

    public /* synthetic */ h(JSONObject jSONObject, JSONArray jSONArray, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONObject, jSONArray);
    }

    public final /* synthetic */ LaunchRule a(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        e eVarA = e.INSTANCE.a(this.condition, extensionApi);
        kd.e eVarA2 = eVarA != null ? eVarA.a() : null;
        if (eVarA2 != null) {
            return new LaunchRule(eVarA2, com.adobe.marketing.mobile.internal.util.h.a(this.consequences, b.l));
        }
        t.b("LaunchRulesEngine", "JSONRule", "Failed to build LaunchRule from JSON, the [rule.condition] can't be parsed to Evaluable.", new Object[0]);
        return null;
    }

    private h(JSONObject jSONObject, JSONArray jSONArray) {
        this.condition = jSONObject;
        this.consequences = jSONArray;
    }
}
