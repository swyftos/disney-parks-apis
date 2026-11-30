package com.wdpr.ee.ra.rahybrid.util;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class CustomMapDeserializer implements JsonDeserializer<Map<String, Object>> {
    public Map<String, Object> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        HashMap map = new HashMap();
        for (Map.Entry entry : jsonElement.getAsJsonObject().entrySet()) {
            String str = (String) entry.getKey();
            JsonElement jsonElement2 = (JsonElement) entry.getValue();
            if (jsonElement2.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = jsonElement2.getAsJsonPrimitive();
                if (!asJsonPrimitive.isNumber()) {
                    map.put(str, jsonDeserializationContext.deserialize(jsonElement2, Object.class));
                } else if (asJsonPrimitive.getAsString().contains(".")) {
                    map.put(str, Double.valueOf(asJsonPrimitive.getAsDouble()));
                } else {
                    map.put(str, Integer.valueOf(asJsonPrimitive.getAsInt()));
                }
            } else {
                map.put(str, jsonDeserializationContext.deserialize(jsonElement2, Object.class));
            }
        }
        return map;
    }
}
