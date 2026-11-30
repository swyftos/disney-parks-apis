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
public class ExplorerFacetDeserializer implements JsonDeserializer<ExplorerDiningAvailabilityFacets> {
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public ExplorerDiningAvailabilityFacets m68deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        ExplorerDiningAvailabilityFacets.Builder builder = new ExplorerDiningAvailabilityFacets.Builder();
        Set<Map.Entry> setEntrySet = asJsonObject.entrySet();
        if (!setEntrySet.isEmpty()) {
            for (Map.Entry entry : setEntrySet) {
                builder.addFacet((String) entry.getKey(), (List) jsonDeserializationContext.deserialize((JsonElement) entry.getValue(), new TypeToken<List<ExplorerFacetValue>>() { // from class: com.disney.wdpro.service.model.dining.explorer.ExplorerFacetDeserializer.1
                }.getType()));
            }
        }
        return builder.build();
    }
}
