package com.disney.wdpro.secommerce.mvp.models;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class WaitingRoomIdsDeserializer implements JsonDeserializer<WaitingRoomIds> {
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public WaitingRoomIds m23deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        WaitingRoomIds waitingRoomIds = new WaitingRoomIds();
        for (Map.Entry entry : jsonElement.getAsJsonObject().entrySet()) {
            waitingRoomIds.put((String) entry.getKey(), ((JsonElement) entry.getValue()).getAsString());
        }
        return waitingRoomIds;
    }
}
