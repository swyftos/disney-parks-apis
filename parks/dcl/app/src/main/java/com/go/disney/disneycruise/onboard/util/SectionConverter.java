package com.go.disney.disneycruise.onboard.util;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class SectionConverter {
    private SectionConverter() {
    }

    public static JsonArray fromString(String value) {
        if (value == null) {
            return new JsonArray();
        }
        return (JsonArray) GsonInstrumentation.fromJson(new Gson(), value, new TypeToken<JsonArray>() { // from class: com.go.disney.disneycruise.onboard.util.SectionConverter.1
        }.getType());
    }

    public static String fromArrayList(JsonArray list) {
        if (list == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), (JsonElement) list);
    }

    public static JsonObject jsonObjectFromString(String value) {
        if (value == null) {
            return new JsonObject();
        }
        return (JsonObject) GsonInstrumentation.fromJson(new Gson(), value, JsonObject.class);
    }

    public static String fromJsonObject(JsonObject object) {
        if (object == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), (JsonElement) object);
    }
}
