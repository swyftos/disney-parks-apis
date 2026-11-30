package dd;

import com.adobe.marketing.mobile.ExtensionApi;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: dd.g, reason: from toString */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0080\b\u0018\u0000 -2\u00020\u0001:\u0001\u001cB\u008d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004\u0012\u001c\u0010\u000b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0014R!\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b%\u0010!R-\u0010\u000b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\"\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b*\u0010,R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u0014¨\u0006."}, d2 = {"Ldd/g;", "", "", "logic", "", "Ldd/e;", "conditions", "key", "matcher", "values", "", "events", "value", "", "from", "to", "searchType", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "d", "f", "j", "g", "Ljava/lang/Object;", "i", "()Ljava/lang/Object;", "h", "Ljava/lang/Long;", "()Ljava/lang/Long;", "k", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class JSONDefinition {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    private final String logic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final List<e> conditions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final String key;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final String matcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final List<Object> values;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private final List<Map<String, Object>> events;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private final Object value;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    private final Long from;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    private final Long to;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    private final String searchType;

    /* JADX INFO: renamed from: dd.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0010\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0017¨\u0006!"}, d2 = {"Ldd/g$a;", "", "<init>", "()V", "Lorg/json/JSONArray;", "jsonArray", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "", "Ldd/e;", "a", "(Lorg/json/JSONArray;Lcom/adobe/marketing/mobile/ExtensionApi;)Ljava/util/List;", "c", "(Lorg/json/JSONArray;)Ljava/util/List;", "", "", "d", "Lorg/json/JSONObject;", "jsonObject", "Ldd/g;", "b", "(Lorg/json/JSONObject;Lcom/adobe/marketing/mobile/ExtensionApi;)Ldd/g;", "DEFINITION_KEY_CONDITIONS", "Ljava/lang/String;", "DEFINITION_KEY_EVENTS", "DEFINITION_KEY_FROM", "DEFINITION_KEY_KEY", "DEFINITION_KEY_LOGIC", "DEFINITION_KEY_MATCHER", "DEFINITION_KEY_SEARCH_TYPE", "DEFINITION_KEY_TO", "DEFINITION_KEY_VALUE", "DEFINITION_KEY_VALUES", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: dd.g$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ldd/e;", "a", "(Ljava/lang/Object;)Ldd/e;"}, k = 3, mv = {1, 5, 1})
        static final class C0034a extends Lambda implements Function1<Object, e> {
            final /* synthetic */ ExtensionApi l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0034a(ExtensionApi extensionApi) {
                super(1);
                this.l = extensionApi;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final e invoke(@NotNull Object obj) throws JSONException {
                Intrinsics.checkNotNullParameter(obj, "it");
                e eVarA = e.INSTANCE.a(obj instanceof JSONObject ? (JSONObject) obj : null, this.l);
                if (eVarA != null) {
                    return eVarA;
                }
                throw new JSONException("Unsupported [rule.condition] JSON format: " + obj + ' ');
            }
        }

        /* JADX INFO: renamed from: dd.g$a$b */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "it", "invoke"}, k = 3, mv = {1, 5, 1}, xi = 48)
        static final class b extends Lambda implements Function1<Object, Object> {
            public static final b l = new b();

            b() {
                super(1);
            }

            @NotNull
            public final Object invoke(@NotNull Object obj) {
                Intrinsics.checkNotNullParameter(obj, "it");
                return obj;
            }
        }

        /* JADX INFO: renamed from: dd.g$a$c */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "", "", "a", "(Ljava/lang/Object;)Ljava/util/Map;"}, k = 3, mv = {1, 5, 1})
        static final class c extends Lambda implements Function1<Object, Map<String, ? extends Object>> {
            public static final c l = new c();

            c() {
                super(1);
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, Object> invoke(@NotNull Object obj) throws JSONException {
                Map<String, Object> mapC;
                Intrinsics.checkNotNullParameter(obj, "it");
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null && (mapC = com.adobe.marketing.mobile.internal.util.h.c(jSONObject)) != null) {
                    return mapC;
                }
                throw new JSONException("Unsupported [rule.condition.historical.events] JSON format: " + obj + ' ');
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final List<e> a(JSONArray jsonArray, ExtensionApi extensionApi) {
            if (jsonArray != null) {
                return com.adobe.marketing.mobile.internal.util.h.a(jsonArray, new C0034a(extensionApi));
            }
            return null;
        }

        private final List<Object> c(JSONArray jsonArray) {
            if (jsonArray != null) {
                return com.adobe.marketing.mobile.internal.util.h.a(jsonArray, b.l);
            }
            return null;
        }

        private final List<Map<String, Object>> d(JSONArray jsonArray) {
            if (jsonArray != null) {
                return com.adobe.marketing.mobile.internal.util.h.a(jsonArray, c.l);
            }
            return null;
        }

        public final /* synthetic */ JSONDefinition b(JSONObject jsonObject, ExtensionApi extensionApi) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
            Object objOpt = jsonObject.opt("logic");
            String str = objOpt instanceof String ? (String) objOpt : null;
            List<e> listA = a(jsonObject.optJSONArray("conditions"), extensionApi);
            Object objOpt2 = jsonObject.opt("key");
            String str2 = objOpt2 instanceof String ? (String) objOpt2 : null;
            Object objOpt3 = jsonObject.opt("matcher");
            String str3 = objOpt3 instanceof String ? (String) objOpt3 : null;
            List<Object> listC = c(jsonObject.optJSONArray("values"));
            List<Map<String, Object>> listD = d(jsonObject.optJSONArray("events"));
            Object objOpt4 = jsonObject.opt("value");
            Object objOpt5 = jsonObject.opt("from");
            Long l = objOpt5 instanceof Long ? (Long) objOpt5 : null;
            Object objOpt6 = jsonObject.opt("to");
            Long l2 = objOpt6 instanceof Long ? (Long) objOpt6 : null;
            Object objOpt7 = jsonObject.opt("searchType");
            return new JSONDefinition(str, listA, str2, str3, listC, listD, objOpt4, l, l2, objOpt7 instanceof String ? (String) objOpt7 : null);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JSONDefinition(@Nullable String str, @Nullable List<? extends e> list, @Nullable String str2, @Nullable String str3, @Nullable List<? extends Object> list2, @Nullable List<? extends Map<String, ? extends Object>> list3, @Nullable Object obj, @Nullable Long l, @Nullable Long l2, @Nullable String str4) {
        this.logic = str;
        this.conditions = list;
        this.key = str2;
        this.matcher = str3;
        this.values = list2;
        this.events = list3;
        this.value = obj;
        this.from = l;
        this.to = l2;
        this.searchType = str4;
    }

    @Nullable
    public final List<e> a() {
        return this.conditions;
    }

    @Nullable
    public final List<Map<String, Object>> b() {
        return this.events;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getFrom() {
        return this.from;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLogic() {
        return this.logic;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JSONDefinition)) {
            return false;
        }
        JSONDefinition jSONDefinition = (JSONDefinition) other;
        return Intrinsics.areEqual(this.logic, jSONDefinition.logic) && Intrinsics.areEqual(this.conditions, jSONDefinition.conditions) && Intrinsics.areEqual(this.key, jSONDefinition.key) && Intrinsics.areEqual(this.matcher, jSONDefinition.matcher) && Intrinsics.areEqual(this.values, jSONDefinition.values) && Intrinsics.areEqual(this.events, jSONDefinition.events) && Intrinsics.areEqual(this.value, jSONDefinition.value) && Intrinsics.areEqual(this.from, jSONDefinition.from) && Intrinsics.areEqual(this.to, jSONDefinition.to) && Intrinsics.areEqual(this.searchType, jSONDefinition.searchType);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMatcher() {
        return this.matcher;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSearchType() {
        return this.searchType;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Long getTo() {
        return this.to;
    }

    public int hashCode() {
        String str = this.logic;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<e> list = this.conditions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.key;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.matcher;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Object> list2 = this.values;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Map<String, Object>> list3 = this.events;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Object obj = this.value;
        int iHashCode7 = (iHashCode6 + (obj == null ? 0 : obj.hashCode())) * 31;
        Long l = this.from;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.to;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.searchType;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    @Nullable
    public final List<Object> j() {
        return this.values;
    }

    @NotNull
    public String toString() {
        return "JSONDefinition(logic=" + this.logic + ", conditions=" + this.conditions + ", key=" + this.key + ", matcher=" + this.matcher + ", values=" + this.values + ", events=" + this.events + ", value=" + this.value + ", from=" + this.from + ", to=" + this.to + ", searchType=" + this.searchType + ')';
    }
}
