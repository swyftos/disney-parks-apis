package com.disney.wdpro.dlr.fastpass_lib.common.service;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.fastpassui.deserializer.DateDeserializer;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.networkbench.nbslens.nbsnativecrashlib.n;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassDateDeserializer extends DateDeserializer {
    private static final String SERVICE_FORMATTER = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}Z$";
    private static final String SERVICE_FORMATTER_UTC = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}[+-]\\d{2}:\\d{2}$";
    private static final String SERVICE_FORMATTER_WITH_OFFSET = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}[+-]\\d{4}$";
    private static final String SERVICE_FORMATTER_WITH_TIMEZONE = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}[+-]\\d{4}$";
    final SimpleDateFormat serviceFormat;
    final SimpleDateFormat serviceFormatWithOffset;
    final SimpleDateFormat serviceFormatWithTimeZone;

    public DLRFastPassDateDeserializer(Time time) {
        super(time);
        SimpleDateFormat zuluFormatter = time.getZuluFormatter();
        this.serviceFormat = zuluFormatter;
        zuluFormatter.setTimeZone(TimeZone.getTimeZone("UTC"));
        Locale locale = Locale.US;
        this.serviceFormatWithOffset = new SimpleDateFormat(n.g, locale);
        this.serviceFormatWithTimeZone = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", locale);
    }

    @Override // com.disney.wdpro.fastpassui.deserializer.DateDeserializer, com.google.gson.JsonDeserializer
    public Date deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        String asString = jsonElement.getAsString();
        Date dateWithParkTime = null;
        try {
            if (asString.matches(SERVICE_FORMATTER)) {
                dateWithParkTime = getDateWithParkTime(this.serviceFormat.parse(asString));
            } else if (asString.matches(SERVICE_FORMATTER_WITH_OFFSET)) {
                dateWithParkTime = this.serviceFormatWithOffset.parse(asString);
            } else if (asString.matches(SERVICE_FORMATTER_UTC)) {
                dateWithParkTime = this.serviceFormatWithOffset.parse(asString.replaceAll(":00$", "00"));
            } else if (asString.matches(SERVICE_FORMATTER_WITH_TIMEZONE)) {
                dateWithParkTime = this.serviceFormatWithTimeZone.parse(asString);
            }
            if (dateWithParkTime == null) {
                return super.deserialize(jsonElement, type, jsonDeserializationContext);
            }
        } catch (ParseException unused) {
        }
        return dateWithParkTime;
    }

    Date getDateWithParkTime(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.setTimeZone(TimeZone.getDefault());
        return calendar.getTime();
    }
}
