package com.disney.wdpro.service.model.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class DateDeserializer implements JsonDeserializer<Date> {
    private static final String[] DATE_FORMATS = {"yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ssZ"};

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    public Date deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (jsonElement.getAsString().isEmpty()) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat();
        ParsePosition parsePosition = new ParsePosition(0);
        String asString = jsonElement.getAsString();
        for (String str : DATE_FORMATS) {
            simpleDateFormat.applyPattern(str);
            parsePosition.setIndex(0);
            Date date = simpleDateFormat.parse(asString, parsePosition);
            if (date != null && parsePosition.getIndex() == asString.length()) {
                return date;
            }
        }
        throw new JsonParseException(String.format("Unparseable date: \"%s\". Supported formats: %s", asString, Arrays.toString(DATE_FORMATS)));
    }
}
