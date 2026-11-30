package com.disney.wdpro.service.model.deserializer;

import com.disney.wdpro.service.business.dining.Warning;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class WarningDeserializer implements JsonDeserializer<Warning> {
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public Warning m66deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (jsonElement.getAsString().isEmpty()) {
            return null;
        }
        String asString = jsonElement.getAsString();
        asString.getClass();
        if (asString.equals("ADD_ONS_INELIGIBLE_FOR_NEW_OFFER_MSG")) {
            return Warning.INELIGIBLE;
        }
        if (asString.equals("ADD_ONS_LEAD_TIME_MSG")) {
            return Warning.TIME_RULE;
        }
        return null;
    }
}
