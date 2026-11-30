package com.disney.wdpro.fastpassui.deserializer;

import com.disney.wdpro.commons.Time;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DateDeserializer implements JsonDeserializer {
    private static final String DATE_ISO8601_MILLISECONDS_REGULAR_EXPRESSION = "(\\d{4})-(\\d{2})-(\\d{2})T(\\d{2})\\:(\\d{2})\\:(\\d{2}).\\d{1,3}";
    private static final String DATE_ISO8601_REGULAR_EXPRESSION = "(\\d{4})-(\\d{2})-(\\d{2})T(\\d{2})\\:(\\d{2})\\:(\\d{2})Z";
    private static final String DATE_ISO8601_REGULAR_EXPRESSION_X = "(\\d{4})-(\\d{2})-(\\d{2})T(\\d{2})\\:(\\d{2})\\:(\\d{2})(?:[+-](?:2[0-3]|[01][0-9]):[0-5][0-9])";
    private static final String DATE_ISO8601_REGULAR_EXPRESSION_X_1 = "(\\d{4})-(\\d{2})-(\\d{2})T(\\d{2})\\:(\\d{2})\\:(\\d{2}).\\d{0,3}(?:[+-](?:2[0-3]|[01][0-9]):[0-5][0-9])";
    private static final String DATE_WITHOUT_TIME_REGULAR_EXPRESSION = "\\d{4}-\\d{2}-\\d{2}";
    private static final String SERVICE_ISO8601_TIME_FORMAT_X = "yyyy-MM-dd'T'HH:mm:ssZZZZZ";
    private static final String SERVICE_ISO8601_TIME_FORMAT_X_1 = "yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ";
    private static final String TIME_24_REGULAR_EXPRESSION = "([01]?[0-9]|2[0-3]):[0-5][0-9]:[0][0]";
    private final SimpleDateFormat sdf24HoursFormat;
    private final SimpleDateFormat sdfISO8601;
    private final SimpleDateFormat sdfISO8601Milliseconds;
    private final SimpleDateFormat sdfISO8601X;
    private final SimpleDateFormat sdfISO8601X1;
    private final SimpleDateFormat sdfYearMonthDay;

    public DateDeserializer(Time time) {
        this.sdfYearMonthDay = time.getServiceDateFormatter();
        this.sdfISO8601 = time.getZuluFormatter();
        this.sdfISO8601Milliseconds = time.getDiningReservationTimeFormatter();
        this.sdf24HoursFormat = time.getServiceTimeFormatter();
        Locale locale = Locale.US;
        this.sdfISO8601X = new SimpleDateFormat(SERVICE_ISO8601_TIME_FORMAT_X, locale);
        this.sdfISO8601X1 = new SimpleDateFormat(SERVICE_ISO8601_TIME_FORMAT_X_1, locale);
    }

    @Override // com.google.gson.JsonDeserializer
    public Date deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        String asString = jsonElement.getAsString();
        if (asString == null) {
            return null;
        }
        try {
            if (asString.matches(DATE_WITHOUT_TIME_REGULAR_EXPRESSION)) {
                return this.sdfYearMonthDay.parse(asString);
            }
            if (asString.matches(DATE_ISO8601_REGULAR_EXPRESSION)) {
                return this.sdfISO8601.parse(asString);
            }
            if (asString.matches(DATE_ISO8601_MILLISECONDS_REGULAR_EXPRESSION)) {
                return this.sdfISO8601Milliseconds.parse(asString);
            }
            if (asString.matches(TIME_24_REGULAR_EXPRESSION)) {
                return this.sdf24HoursFormat.parse(asString);
            }
            if (asString.matches(DATE_ISO8601_REGULAR_EXPRESSION_X)) {
                return this.sdfISO8601X.parse(asString);
            }
            if (asString.matches(DATE_ISO8601_REGULAR_EXPRESSION_X_1)) {
                return this.sdfISO8601X1.parse(asString);
            }
            return null;
        } catch (ParseException unused) {
            throw new JsonParseException(String.format("Unparseable date: \"%s\".", jsonElement.getAsString()));
        }
    }
}
