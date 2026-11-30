package com.disney.wdpro.service.model.fastpass;

import com.google.common.base.y;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum FastPassSubtype {
    UNKNOWN("UNKNOWN"),
    STANDARD("STANDARD"),
    NON_STANDARD("NON_STANDARD"),
    DAS("DAS");

    private final String subtypeName;

    public static class FastPassSubtypeDeserializer implements JsonDeserializer<FastPassSubtype> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public FastPassSubtype m69deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return FastPassSubtype.findSubtype(jsonElement.getAsString());
        }
    }

    FastPassSubtype(String str) {
        this.subtypeName = str;
    }

    public static FastPassSubtype findSubtype(String str) {
        try {
            return y.b(str) ? UNKNOWN : valueOf(str.toUpperCase());
        } catch (IllegalArgumentException unused) {
            return UNKNOWN;
        }
    }

    public String getValue() {
        return this.subtypeName;
    }
}
