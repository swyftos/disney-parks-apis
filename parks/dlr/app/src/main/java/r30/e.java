package r30;

import com.disney.wdpro.dash.couchbase.h;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", h.JSON_EXTENSION, "Lr30/f;", "d", "(Ljava/lang/String;)Lr30/f;", "Lorg/json/JSONObject;", "o", "Lr30/d;", "c", "(Lorg/json/JSONObject;)Lr30/d;", "Lorg/json/JSONArray;", "arr", "", "Lr30/b;", "b", "(Lorg/json/JSONArray;)Ljava/util/List;", PaymentsConstants.PATTERN, "Lr30/a;", "a", "(Ljava/lang/String;)Lr30/a;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSessionSyncFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionSyncFilter.kt\ncom/disney/wdpro/park/couchbase/session_sync/SessionSyncFilterKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,150:1\n1#2:151\n1104#3,3:152\n*S KotlinDebug\n*F\n+ 1 SessionSyncFilter.kt\ncom/disney/wdpro/park/couchbase/session_sync/SessionSyncFilterKt\n*L\n136#1:152,3\n*E\n"})
public final class e {
    @Nullable
    public static final a a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, PaymentsConstants.PATTERN);
        if (str.length() == 0) {
            return null;
        }
        if (Intrinsics.areEqual(str, "*")) {
            return a.C0040a.INSTANCE;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '*') {
                i++;
            }
        }
        if (i == 0) {
            return new a.EqualsLiteral(str);
        }
        if (i == 1 && StringsKt.endsWith$default(str, "*", false, 2, (Object) null) && !StringsKt.startsWith$default(str, "*", false, 2, (Object) null)) {
            return new a.StartsWith(StringsKt.dropLast(str, 1));
        }
        if (i == 1 && StringsKt.startsWith$default(str, "*", false, 2, (Object) null) && !StringsKt.endsWith$default(str, "*", false, 2, (Object) null)) {
            return new a.EndsWith(StringsKt.drop(str, 1));
        }
        if (i != 2 || !StringsKt.startsWith$default(str, "*", false, 2, (Object) null) || !StringsKt.endsWith$default(str, "*", false, 2, (Object) null) || str.length() < 2) {
            return null;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (StringsKt.contains$default(strSubstring, '*', false, 2, (Object) null)) {
            return null;
        }
        return new a.Contains(strSubstring);
    }

    private static final List<Rule> b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(p30.a.DOC_ID_KEY);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    arrayList.add(new Rule(strOptString));
                }
            }
        }
        return arrayList;
    }

    private static final SessionSyncFilterConfig c(JSONObject jSONObject) {
        return new SessionSyncFilterConfig(b(jSONObject.optJSONArray("include")), b(jSONObject.optJSONArray("exclude")));
    }

    @NotNull
    public static final SessionSyncFiltersConfig d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, h.JSON_EXTENSION);
        try {
            JSONObject jSONObject = new JSONObject(str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                SessionSyncFilterConfig sessionSyncFilterConfigC = null;
                if (objOpt != null && objOpt != JSONObject.NULL && (objOpt instanceof JSONObject)) {
                    sessionSyncFilterConfigC = c((JSONObject) objOpt);
                }
                linkedHashMap.put(next, sessionSyncFilterConfigC);
            }
            return new SessionSyncFiltersConfig(linkedHashMap);
        } catch (Exception e) {
            e.getMessage();
            return new SessionSyncFiltersConfig(MapsKt.emptyMap());
        }
    }
}
