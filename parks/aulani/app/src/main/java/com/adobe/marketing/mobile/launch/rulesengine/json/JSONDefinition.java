package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONDefinition.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u0000 32\u00020\u0001:\u00013B\u008b\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005\u0012\u001c\u0010\n\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010&\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005HÆ\u0003J\u001f\u0010'\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0016J¨\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R'\u0010\n\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00064"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "", JSONDefinition.DEFINITION_KEY_LOGIC, "", JSONDefinition.DEFINITION_KEY_CONDITIONS, "", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "key", JSONDefinition.DEFINITION_KEY_MATCHER, JSONDefinition.DEFINITION_KEY_VALUES, JSONDefinition.DEFINITION_KEY_EVENTS, "", JSONDefinition.DEFINITION_KEY_VALUE, JSONDefinition.DEFINITION_KEY_FROM, "", JSONDefinition.DEFINITION_KEY_TO, JSONDefinition.DEFINITION_KEY_SEARCH_TYPE, "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getConditions", "()Ljava/util/List;", "getEvents", "getFrom", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getKey", "()Ljava/lang/String;", "getLogic", "getMatcher", "getSearchType", "getTo", "getValue", "()Ljava/lang/Object;", "getValues", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "equals", "", "other", "hashCode", "", "toString", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class JSONDefinition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEFINITION_KEY_CONDITIONS = "conditions";
    private static final String DEFINITION_KEY_EVENTS = "events";
    private static final String DEFINITION_KEY_FROM = "from";
    private static final String DEFINITION_KEY_KEY = "key";
    private static final String DEFINITION_KEY_LOGIC = "logic";
    private static final String DEFINITION_KEY_MATCHER = "matcher";
    private static final String DEFINITION_KEY_SEARCH_TYPE = "searchType";
    private static final String DEFINITION_KEY_TO = "to";
    private static final String DEFINITION_KEY_VALUE = "value";
    private static final String DEFINITION_KEY_VALUES = "values";
    private final List<JSONCondition> conditions;
    private final List<Map<String, Object>> events;
    private final Long from;
    private final String key;
    private final String logic;
    private final String matcher;
    private final String searchType;
    private final Long to;
    private final Object value;
    private final List<Object> values;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JSONDefinition copy$default(JSONDefinition jSONDefinition, String str, List list, String str2, String str3, List list2, List list3, Object obj, Long l, Long l2, String str4, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = jSONDefinition.logic;
        }
        if ((i & 2) != 0) {
            list = jSONDefinition.conditions;
        }
        if ((i & 4) != 0) {
            str2 = jSONDefinition.key;
        }
        if ((i & 8) != 0) {
            str3 = jSONDefinition.matcher;
        }
        if ((i & 16) != 0) {
            list2 = jSONDefinition.values;
        }
        if ((i & 32) != 0) {
            list3 = jSONDefinition.events;
        }
        if ((i & 64) != 0) {
            obj = jSONDefinition.value;
        }
        if ((i & 128) != 0) {
            l = jSONDefinition.from;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            l2 = jSONDefinition.to;
        }
        if ((i & 512) != 0) {
            str4 = jSONDefinition.searchType;
        }
        Long l3 = l2;
        String str5 = str4;
        Object obj3 = obj;
        Long l4 = l;
        List list4 = list2;
        List list5 = list3;
        return jSONDefinition.copy(str, list, str2, str3, list4, list5, obj3, l4, l3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLogic() {
        return this.logic;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSearchType() {
        return this.searchType;
    }

    public final List<JSONCondition> component2() {
        return this.conditions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMatcher() {
        return this.matcher;
    }

    public final List<Object> component5() {
        return this.values;
    }

    public final List<Map<String, Object>> component6() {
        return this.events;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getTo() {
        return this.to;
    }

    public final JSONDefinition copy(String logic, List<? extends JSONCondition> conditions, String key, String matcher, List<? extends Object> values, List<? extends Map<String, ? extends Object>> events, Object value, Long from, Long to, String searchType) {
        return new JSONDefinition(logic, conditions, key, matcher, values, events, value, from, to, searchType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JSONDefinition)) {
            return false;
        }
        JSONDefinition jSONDefinition = (JSONDefinition) other;
        return Intrinsics.areEqual(this.logic, jSONDefinition.logic) && Intrinsics.areEqual(this.conditions, jSONDefinition.conditions) && Intrinsics.areEqual(this.key, jSONDefinition.key) && Intrinsics.areEqual(this.matcher, jSONDefinition.matcher) && Intrinsics.areEqual(this.values, jSONDefinition.values) && Intrinsics.areEqual(this.events, jSONDefinition.events) && Intrinsics.areEqual(this.value, jSONDefinition.value) && Intrinsics.areEqual(this.from, jSONDefinition.from) && Intrinsics.areEqual(this.to, jSONDefinition.to) && Intrinsics.areEqual(this.searchType, jSONDefinition.searchType);
    }

    public int hashCode() {
        String str = this.logic;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<JSONCondition> list = this.conditions;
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

    public String toString() {
        return "JSONDefinition(logic=" + this.logic + ", conditions=" + this.conditions + ", key=" + this.key + ", matcher=" + this.matcher + ", values=" + this.values + ", events=" + this.events + ", value=" + this.value + ", from=" + this.from + ", to=" + this.to + ", searchType=" + this.searchType + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JSONDefinition(String str, List<? extends JSONCondition> list, String str2, String str3, List<? extends Object> list2, List<? extends Map<String, ? extends Object>> list3, Object obj, Long l, Long l2, String str4) {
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

    public final String getLogic() {
        return this.logic;
    }

    public final List<JSONCondition> getConditions() {
        return this.conditions;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getMatcher() {
        return this.matcher;
    }

    public final List<Object> getValues() {
        return this.values;
    }

    public final List<Map<String, Object>> getEvents() {
        return this.events;
    }

    public final Object getValue() {
        return this.value;
    }

    public final Long getFrom() {
        return this.from;
    }

    public final Long getTo() {
        return this.to;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    /* JADX INFO: compiled from: JSONDefinition.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001d\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0019J\u001c\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J(\u0010\u001b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001c\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition$Companion;", "", "()V", "DEFINITION_KEY_CONDITIONS", "", "DEFINITION_KEY_EVENTS", "DEFINITION_KEY_FROM", "DEFINITION_KEY_KEY", "DEFINITION_KEY_LOGIC", "DEFINITION_KEY_MATCHER", "DEFINITION_KEY_SEARCH_TYPE", "DEFINITION_KEY_TO", "DEFINITION_KEY_VALUE", "DEFINITION_KEY_VALUES", "buildConditionList", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "jsonArray", "Lorg/json/JSONArray;", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "buildDefinitionFromJSON", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "jsonObject", "Lorg/json/JSONObject;", "buildDefinitionFromJSON$core_phoneRelease", "buildValueList", "buildValueMapList", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final /* synthetic */ JSONDefinition buildDefinitionFromJSON$core_phoneRelease(JSONObject jsonObject, ExtensionApi extensionApi) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
            Object objOpt = jsonObject.opt(JSONDefinition.DEFINITION_KEY_LOGIC);
            String str = objOpt instanceof String ? (String) objOpt : null;
            List<JSONCondition> listBuildConditionList = buildConditionList(jsonObject.optJSONArray(JSONDefinition.DEFINITION_KEY_CONDITIONS), extensionApi);
            Object objOpt2 = jsonObject.opt("key");
            String str2 = objOpt2 instanceof String ? (String) objOpt2 : null;
            Object objOpt3 = jsonObject.opt(JSONDefinition.DEFINITION_KEY_MATCHER);
            String str3 = objOpt3 instanceof String ? (String) objOpt3 : null;
            List<Object> listBuildValueList = buildValueList(jsonObject.optJSONArray(JSONDefinition.DEFINITION_KEY_VALUES));
            List<Map<String, Object>> listBuildValueMapList = buildValueMapList(jsonObject.optJSONArray(JSONDefinition.DEFINITION_KEY_EVENTS));
            Object objOpt4 = jsonObject.opt(JSONDefinition.DEFINITION_KEY_VALUE);
            Object objOpt5 = jsonObject.opt(JSONDefinition.DEFINITION_KEY_FROM);
            Long l = objOpt5 instanceof Long ? (Long) objOpt5 : null;
            Object objOpt6 = jsonObject.opt(JSONDefinition.DEFINITION_KEY_TO);
            Long l2 = objOpt6 instanceof Long ? (Long) objOpt6 : null;
            Object objOpt7 = jsonObject.opt(JSONDefinition.DEFINITION_KEY_SEARCH_TYPE);
            return new JSONDefinition(str, listBuildConditionList, str2, str3, listBuildValueList, listBuildValueMapList, objOpt4, l, l2, objOpt7 instanceof String ? (String) objOpt7 : null);
        }

        private final List<JSONCondition> buildConditionList(JSONArray jsonArray, final ExtensionApi extensionApi) {
            if (jsonArray != null) {
                return JSONExtensionsKt.map(jsonArray, new Function1<Object, JSONCondition>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONDefinition$Companion$buildConditionList$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final JSONCondition m119invoke(Object obj) throws JSONException {
                        Intrinsics.checkNotNullParameter(obj, "it");
                        JSONCondition jSONConditionBuild$core_phoneRelease = JSONCondition.INSTANCE.build$core_phoneRelease(obj instanceof JSONObject ? (JSONObject) obj : null, extensionApi);
                        if (jSONConditionBuild$core_phoneRelease != null) {
                            return jSONConditionBuild$core_phoneRelease;
                        }
                        throw new JSONException("Unsupported [rule.condition] JSON format: " + obj + ' ');
                    }
                });
            }
            return null;
        }

        private final List<Object> buildValueList(JSONArray jsonArray) {
            if (jsonArray != null) {
                return JSONExtensionsKt.map(jsonArray, new Function1<Object, Object>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONDefinition$Companion$buildValueList$1
                    public final Object invoke(Object obj) {
                        Intrinsics.checkNotNullParameter(obj, "it");
                        return obj;
                    }
                });
            }
            return null;
        }

        private final List<Map<String, Object>> buildValueMapList(JSONArray jsonArray) {
            if (jsonArray != null) {
                return JSONExtensionsKt.map(jsonArray, new Function1<Object, Map<String, ? extends Object>>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONDefinition$Companion$buildValueMapList$1
                    public final Map<String, Object> invoke(Object obj) throws JSONException {
                        Map<String, Object> map;
                        Intrinsics.checkNotNullParameter(obj, "it");
                        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                        if (jSONObject == null || (map = JSONExtensionsKt.toMap(jSONObject)) == null) {
                            throw new JSONException("Unsupported [rule.condition.historical.events] JSON format: " + obj + ' ');
                        }
                        return map;
                    }
                });
            }
            return null;
        }
    }
}
