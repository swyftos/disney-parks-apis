package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonSerializationContext;
import com.newrelic.com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class RRWebIncrementalData {
    public int source;

    public static class RRWebIncrementalDataSerializer implements JsonSerializer<RRWebIncrementalData> {
        public JsonElement serialize(RRWebIncrementalData rRWebIncrementalData, Type type, JsonSerializationContext jsonSerializationContext) {
            return jsonSerializationContext.serialize(rRWebIncrementalData);
        }
    }
}
