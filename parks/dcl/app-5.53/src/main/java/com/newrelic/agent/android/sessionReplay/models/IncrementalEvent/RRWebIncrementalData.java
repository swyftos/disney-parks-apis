package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonSerializationContext;
import com.newrelic.com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class RRWebIncrementalData {
    public int source;

    public static class RRWebIncrementalDataSerializer implements JsonSerializer<RRWebIncrementalData> {
        @Override // com.newrelic.com.google.gson.JsonSerializer
        public JsonElement serialize(RRWebIncrementalData rRWebIncrementalData, Type type, JsonSerializationContext jsonSerializationContext) {
            return jsonSerializationContext.serialize(rRWebIncrementalData);
        }
    }
}
