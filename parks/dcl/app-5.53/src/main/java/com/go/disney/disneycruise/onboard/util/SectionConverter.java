package com.go.disney.disneycruise.onboard.util;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
        return GsonInstrumentation.toJson(new Gson(), list);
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
        return GsonInstrumentation.toJson(new Gson(), object);
    }
}
