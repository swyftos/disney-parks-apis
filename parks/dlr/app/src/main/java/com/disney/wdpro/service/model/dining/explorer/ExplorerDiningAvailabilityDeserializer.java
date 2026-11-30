package com.disney.wdpro.service.model.dining.explorer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ExplorerDiningAvailabilityDeserializer implements JsonDeserializer<ExplorerDiningAvailability> {
    private static final String AVAILABLE_TIMES_KEY = "availableTimes";

    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public ExplorerDiningAvailability m67deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        ExplorerDiningAvailability.Builder builder = new ExplorerDiningAvailability.Builder();
        Set<Map.Entry> setEntrySet = asJsonObject.entrySet();
        if (!setEntrySet.isEmpty()) {
            for (Map.Entry entry : setEntrySet) {
                builder.addAvailableTime(new ExplorerDiningAvailableTimeWrapper((String) entry.getKey(), (List) jsonDeserializationContext.deserialize(((JsonElement) entry.getValue()).getAsJsonObject().getAsJsonArray(AVAILABLE_TIMES_KEY), new TypeToken<List<ExplorerDiningAvailableTime>>() { // from class: com.disney.wdpro.service.model.dining.explorer.ExplorerDiningAvailabilityDeserializer.1
                }.getType())));
            }
        }
        return builder.build();
    }
}
