package com.disney.wdpro.android.mdx.models.deserializer;

import com.disney.wdpro.commons.x;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;
import org.apache.http.impl.cookie.DateParseException;
import org.apache.http.impl.cookie.DateUtils;

/* JADX INFO: loaded from: classes33.dex */
public class DateDeserializer implements JsonDeserializer<Date> {
    private static final String DATE_NO_TIMEZONE_EXPRESSION = "\\d{4}-\\d{2}-\\d{2}";
    private static final String TIME_24_HOURS_EXPRESSON = "([01]?[0-9]|2[0-3]):[0-5][0-9]:[0][0]";
    private final SimpleDateFormat sdf;
    private final SimpleDateFormat sdfTime;
    private static final String[] DATE_FORMATS = {"yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ssZ"};
    private static final x TIME = new x(TimeZone.getTimeZone("America/New_York"));

    public DateDeserializer() {
        x xVar = TIME;
        this.sdf = xVar.y();
        this.sdfTime = xVar.z();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    public Date deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        try {
            String asString = jsonElement.getAsString();
            if (asString == null) {
                return null;
            }
            if (asString.matches(DATE_NO_TIMEZONE_EXPRESSION)) {
                return this.sdf.parse(asString);
            }
            return asString.matches(TIME_24_HOURS_EXPRESSON) ? this.sdfTime.parse(asString) : DateUtils.parseDate(jsonElement.getAsString(), DATE_FORMATS);
        } catch (ParseException unused) {
            throw new JsonParseException(String.format("Unparseable date: \"%s\". Supported formats: %s", jsonElement.getAsString(), "yyyy-MM-dd"));
        } catch (DateParseException unused2) {
            throw new JsonParseException(String.format("Unparseable date: \"%s\". Supported formats: %s", jsonElement.getAsString(), Arrays.toString(DATE_FORMATS)));
        }
    }
}
