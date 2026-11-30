package com.disney.flutter.oneid_flutter.common;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import com.disney.id.android.Profile;
import com.disney.id.android.Token;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001*\u00020\u0002\u001a\u0012\u0010\u0000\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001*\u00020\u0003\u001a\u0012\u0010\u0000\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001*\u00020\u0004\u001a\u0012\u0010\u0000\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001*\u00020\u0005¨\u0006\u0006"}, d2 = {"toMap", "", "Lorg/json/JSONObject;", "Lcom/disney/id/android/Profile;", "Lcom/disney/id/android/Guest;", "Lcom/disney/id/android/Token;", "oneid_flutter_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ExtensionsKt {
    public static final Map<?, ?> toMap(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Gson gson = new Gson();
        String string = !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        Object objFromJson = !(gson instanceof Gson) ? gson.fromJson(string, Map.class) : GsonInstrumentation.fromJson(gson, string, Map.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Map) objFromJson;
    }

    public static final Map<?, ?> toMap(Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "<this>");
        Gson gson = new Gson();
        Gson gson2 = new Gson();
        String json = !(gson2 instanceof Gson) ? gson2.toJson(profile) : GsonInstrumentation.toJson(gson2, profile);
        Object objFromJson = !(gson instanceof Gson) ? gson.fromJson(json, Map.class) : GsonInstrumentation.fromJson(gson, json, Map.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Map) objFromJson;
    }

    public static final Map<?, ?> toMap(Guest guest) {
        Intrinsics.checkNotNullParameter(guest, "<this>");
        Gson gson = new Gson();
        Gson gson2 = new Gson();
        String json = !(gson2 instanceof Gson) ? gson2.toJson(guest) : GsonInstrumentation.toJson(gson2, guest);
        Object objFromJson = !(gson instanceof Gson) ? gson.fromJson(json, Map.class) : GsonInstrumentation.fromJson(gson, json, Map.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Map) objFromJson;
    }

    public static final Map<?, ?> toMap(Token token) {
        Intrinsics.checkNotNullParameter(token, "<this>");
        Gson gson = new Gson();
        Gson gson2 = new Gson();
        String json = !(gson2 instanceof Gson) ? gson2.toJson(token) : GsonInstrumentation.toJson(gson2, token);
        Object objFromJson = !(gson instanceof Gson) ? gson.fromJson(json, Map.class) : GsonInstrumentation.fromJson(gson, json, Map.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Map) objFromJson;
    }
}
