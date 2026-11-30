package com.disney.wdpro.dlr.fastpass_lib.common.service;

import com.disney.wdpro.support.models.FastPassParks;
import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassParksDeserializer implements JsonDeserializer {
    private Map<String, FastPassParks> fastpassParksMap = Maps.newHashMap();

    public DLRFastPassParksDeserializer(List<FastPassParks> list) {
        for (FastPassParks fastPassParks : list) {
            this.fastpassParksMap.put(fastPassParks.getFacilityId(), fastPassParks);
        }
    }

    @Override // com.google.gson.JsonDeserializer
    public FastPassParks deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        FastPassParks fastPassParks = this.fastpassParksMap.get(jsonElement.getAsString());
        if (fastPassParks != null) {
            return fastPassParks;
        }
        throw new JsonParseException("park not found");
    }
}
