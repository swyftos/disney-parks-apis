package com.segment.analytics.kotlin.android.utilities;

import com.segment.analytics.kotlin.core.utilities.JsonUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006¨\u0006\b"}, d2 = {"toJSONArray", "Lorg/json/JSONArray;", "", "Lkotlinx/serialization/json/JsonElement;", "toJSONObject", "Lorg/json/JSONObject;", "", "", "android_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class JSONKt {
    @NotNull
    public static final JSONArray toJSONArray(@NotNull List<? extends JsonElement> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        JSONArray jSONArray = new JSONArray();
        Iterator<? extends JsonElement> it = list.iterator();
        while (it.hasNext()) {
            Map map = (JsonElement) it.next();
            if (map instanceof JsonPrimitive) {
                jSONArray.put(JsonUtils.toContent((JsonPrimitive) map));
            } else if (map instanceof JsonObject) {
                jSONArray.put(toJSONObject(map));
            } else if (map instanceof JsonArray) {
                jSONArray.put(toJSONArray((List) map));
            }
        }
        return jSONArray;
    }

    @NotNull
    public static final JSONObject toJSONObject(@NotNull Map<String, ? extends JsonElement> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ? extends JsonElement> entry : map.entrySet()) {
            String key = entry.getKey();
            Map map2 = (JsonElement) entry.getValue();
            if (map2 instanceof JsonPrimitive) {
                jSONObject.put(key, JsonUtils.toContent((JsonPrimitive) map2));
            } else if (map2 instanceof JsonObject) {
                jSONObject.put(key, toJSONObject(map2));
            } else if (map2 instanceof JsonArray) {
                jSONObject.put(key, toJSONArray((List) map2));
            }
        }
        return jSONObject;
    }
}
