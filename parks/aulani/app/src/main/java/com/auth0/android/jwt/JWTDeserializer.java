package com.auth0.android.jwt;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class JWTDeserializer implements JsonDeserializer<JWTPayload> {
    JWTDeserializer() {
    }

    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public JWTPayload m283deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (jsonElement.isJsonNull() || !jsonElement.isJsonObject()) {
            throw new DecodeException("The token's payload had an invalid JSON format.");
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        String string = getString(asJsonObject, "iss");
        String string2 = getString(asJsonObject, "sub");
        Date date = getDate(asJsonObject, "exp");
        Date date2 = getDate(asJsonObject, "nbf");
        Date date3 = getDate(asJsonObject, "iat");
        String string3 = getString(asJsonObject, "jti");
        List<String> stringOrArray = getStringOrArray(asJsonObject, "aud");
        HashMap map = new HashMap();
        for (Map.Entry entry : asJsonObject.entrySet()) {
            map.put(entry.getKey(), new ClaimImpl((JsonElement) entry.getValue()));
        }
        return new JWTPayload(string, string2, date, date2, date3, string3, stringOrArray, map);
    }

    private List<String> getStringOrArray(JsonObject jsonObject, String str) {
        List<String> listEmptyList = Collections.emptyList();
        if (!jsonObject.has(str)) {
            return listEmptyList;
        }
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement.isJsonArray()) {
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            ArrayList arrayList = new ArrayList(asJsonArray.size());
            for (int i = 0; i < asJsonArray.size(); i++) {
                arrayList.add(asJsonArray.get(i).getAsString());
            }
            return arrayList;
        }
        return Collections.singletonList(jsonElement.getAsString());
    }

    private Date getDate(JsonObject jsonObject, String str) {
        if (jsonObject.has(str)) {
            return new Date(jsonObject.get(str).getAsLong() * 1000);
        }
        return null;
    }

    private String getString(JsonObject jsonObject, String str) {
        if (jsonObject.has(str)) {
            return jsonObject.get(str).getAsString();
        }
        return null;
    }
}
