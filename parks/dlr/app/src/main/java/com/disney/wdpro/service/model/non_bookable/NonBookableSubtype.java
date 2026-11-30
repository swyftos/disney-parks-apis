package com.disney.wdpro.service.model.non_bookable;

import com.google.common.base.y;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum NonBookableSubtype {
    ATTRACTION("ATTRACTION"),
    CHARACTER_EXPERIENCE("CHARACTER_EXPERIENCE"),
    FIREWORKS("FIREWORKS"),
    OTHER("OTHER"),
    PARADE("PARADE"),
    QUICK_SERVICE("QUICK_SERVICE"),
    SHOW("SHOW"),
    UNKNOWN("UNKNOWN");

    private final String subtypeName;

    public static class NonBookableSubtypeDeserializer implements JsonDeserializer<NonBookableSubtype> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public NonBookableSubtype m75deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return NonBookableSubtype.findStatus(jsonElement.getAsString());
        }
    }

    NonBookableSubtype(String str) {
        this.subtypeName = str;
    }

    public static NonBookableSubtype findStatus(String str) {
        try {
            return y.b(str) ? UNKNOWN : valueOf(str.toUpperCase());
        } catch (IllegalArgumentException unused) {
            return UNKNOWN;
        }
    }

    public String getSubtypeName() {
        return this.subtypeName;
    }
}
