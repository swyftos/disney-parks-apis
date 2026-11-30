package com.newrelic.agent.android.sessionReplay.models;

import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonSerializationContext;
import com.newrelic.com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class AttributesSerializer implements JsonSerializer<Attributes> {
    @Override // com.newrelic.com.google.gson.JsonSerializer
    public JsonElement serialize(Attributes attributes, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, String> entry : attributes.getMetadata().entrySet()) {
            if ("style".equals(entry.getKey())) {
                jsonObject.addProperty(entry.getKey(), entry.getValue());
            } else {
                jsonObject2.addProperty(entry.getKey(), entry.getValue());
            }
        }
        if (jsonObject2.size() > 0) {
            jsonObject.add("style", jsonObject2);
        }
        if (attributes.getId() != null) {
            jsonObject.addProperty("id", attributes.getId());
        }
        if (attributes.getType() != null) {
            jsonObject.addProperty("type", attributes.getType());
        }
        if (attributes.getValue() != null) {
            jsonObject.addProperty("value", attributes.getValue());
        }
        return jsonObject;
    }
}
