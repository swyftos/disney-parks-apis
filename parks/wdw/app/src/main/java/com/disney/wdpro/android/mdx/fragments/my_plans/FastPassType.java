package com.disney.wdpro.android.mdx.fragments.my_plans;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes33.dex */
public enum FastPassType {
    STANDARD("STANDARD"),
    NON_STANDARD("NON_STANDARD"),
    DAS("DAS"),
    UNKNOWN("UNKNOWN");

    private String type;

    public static class FastPassTypeDeserializer implements JsonDeserializer<FastPassType> {
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FastPassType deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            String asString = jsonElement.getAsString();
            FastPassType fastPassType = FastPassType.STANDARD;
            if (fastPassType.getType().equalsIgnoreCase(asString)) {
                return fastPassType;
            }
            FastPassType fastPassType2 = FastPassType.NON_STANDARD;
            if (fastPassType2.getType().equalsIgnoreCase(asString)) {
                return fastPassType2;
            }
            FastPassType fastPassType3 = FastPassType.DAS;
            return fastPassType3.getType().equalsIgnoreCase(asString) ? fastPassType3 : FastPassType.UNKNOWN;
        }
    }

    FastPassType(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }
}
