package com.wdpr.ee.ra.rahybrid.util;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CustomMapDeserializer implements JsonDeserializer<Map<String, Object>> {
    public Map<String, Object> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        HashMap map = new HashMap();
        for (Map.Entry entry : jsonElement.getAsJsonObject().entrySet()) {
            String str = (String) entry.getKey();
            JsonElement jsonElement2 = (JsonElement) entry.getValue();
            if (jsonElement2.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = jsonElement2.getAsJsonPrimitive();
                if (asJsonPrimitive.isNumber()) {
                    if (asJsonPrimitive.getAsString().contains(".")) {
                        map.put(str, Double.valueOf(asJsonPrimitive.getAsDouble()));
                    } else {
                        map.put(str, Integer.valueOf(asJsonPrimitive.getAsInt()));
                    }
                } else {
                    map.put(str, jsonDeserializationContext.deserialize(jsonElement2, Object.class));
                }
            } else {
                map.put(str, jsonDeserializationContext.deserialize(jsonElement2, Object.class));
            }
        }
        return map;
    }
}
