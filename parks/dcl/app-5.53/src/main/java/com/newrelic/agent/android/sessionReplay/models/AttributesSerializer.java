package com.newrelic.agent.android.sessionReplay.models;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonSerializationContext;
import com.newrelic.com.google.gson.JsonSerializer;
import com.twilio.voice.EventKeys;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
            jsonObject.addProperty(DistributedTracing.NR_ID_ATTRIBUTE, attributes.getId());
        }
        if (attributes.getType() != null) {
            jsonObject.addProperty(AnalyticsAttribute.TYPE_ATTRIBUTE, attributes.getType());
        }
        if (attributes.getValue() != null) {
            jsonObject.addProperty(EventKeys.VALUE_KEY, attributes.getValue());
        }
        return jsonObject;
    }
}
