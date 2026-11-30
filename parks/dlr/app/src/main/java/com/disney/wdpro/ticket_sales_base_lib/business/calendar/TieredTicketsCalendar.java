package com.disney.wdpro.ticket_sales_base_lib.business.calendar;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.VisitDayName;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.TicketTierName;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.TicketTierNameDescription;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@SuppressFBWarnings({"NP_NULL_PARAM_DEREF"})
public final class TieredTicketsCalendar implements Serializable {
    private static final long serialVersionUID = 1;
    private final Map<Calendar, TieredTicketDate> dateToTicketTierNameMap;
    private final Map<String, TicketTierNameDescription> tierNameToTierDescriptionMap;
    private final TimeZone timeZone;

    public static class TieredTicketDate implements Serializable {
        private static final long serialVersionUID = 1;
        private final Calendar calendar;
        private final VisitDayName calendarName;
        private final String ticketTierName;

        TieredTicketDate(Calendar calendar, String str, VisitDayName visitDayName) {
            this.calendar = (Calendar) s.t(calendar, "invalid date from parser");
            this.ticketTierName = (String) s.t(str, "invalid tier name from parser");
            this.calendarName = visitDayName;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        public static TieredTicketDate createTieredTicketDate(JsonElement jsonElement, TimeZone timeZone, SimpleDateFormat simpleDateFormat) throws JsonParseException {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            String asString = asJsonObject.get(APIConstants.UrlParams.DATE).getAsString();
            Calendar calendar = Calendar.getInstance();
            try {
                calendar.setTimeZone(timeZone);
                calendar.setTime(simpleDateFormat.parse(asString));
                String upperCase = asJsonObject.get(TicketTierName.getJsonKey()).getAsString().toUpperCase(Locale.US);
                JsonElement jsonElement2 = asJsonObject.get("calendarName");
                return new TieredTicketDate(calendar, upperCase, jsonElement2 != null ? VisitDayName.findById(jsonElement2.getAsString()) : null);
            } catch (ParseException unused) {
                throw new JsonParseException("Could not parse the date");
            }
        }

        public p<VisitDayName> getCalendarName() {
            return p.b(this.calendarName);
        }

        public Calendar getDate() {
            return this.calendar;
        }

        public String getTicketTierName() {
            return this.ticketTierName;
        }
    }

    public static Object getDeserializer() {
        return new JsonDeserializer<TieredTicketsCalendar>() { // from class: com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketsCalendar.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
            private Map<Calendar, TieredTicketDate> createDateToTierNameMap(JsonObject jsonObject, TimeZone timeZone) throws JsonParseException {
                JsonArray asJsonArray = jsonObject.get("dates").getAsJsonArray();
                LinkedHashMap linkedHashMapX = q1.x();
                SimpleDateFormat simpleDateFormatY = new x().y();
                simpleDateFormatY.setTimeZone(timeZone);
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeZone(timeZone);
                try {
                    calendar.setTime(simpleDateFormatY.parse(simpleDateFormatY.format(calendar.getTime())));
                    for (int i = 0; i < asJsonArray.size(); i++) {
                        try {
                            TieredTicketDate tieredTicketDateCreateTieredTicketDate = TieredTicketDate.createTieredTicketDate(asJsonArray.get(i), timeZone, simpleDateFormatY);
                            if (calendar.after(tieredTicketDateCreateTieredTicketDate.calendar)) {
                                simpleDateFormatY.format(tieredTicketDateCreateTieredTicketDate.calendar.getTime());
                            } else {
                                linkedHashMapX.put(tieredTicketDateCreateTieredTicketDate.calendar, tieredTicketDateCreateTieredTicketDate);
                            }
                        } catch (Exception unused) {
                            asJsonArray.get(i);
                        }
                    }
                    if (linkedHashMapX.isEmpty()) {
                        throw new JsonParseException("No date and tier information available");
                    }
                    return linkedHashMapX;
                } catch (ParseException unused2) {
                    throw new JsonParseException("Could not parse the date returned");
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
            private Map<String, TicketTierNameDescription> createTierNameToTierDescriptionMap(JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
                JsonElement jsonElement = jsonObject.get("tiers");
                if (jsonElement == null) {
                    return q1.t();
                }
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                HashMap mapT = q1.t();
                if (asJsonObject == null) {
                    return mapT;
                }
                for (Map.Entry entry : asJsonObject.entrySet()) {
                    try {
                        if (entry.getKey() != null) {
                            mapT.put(((String) entry.getKey()).toUpperCase(), (TicketTierNameDescription) jsonDeserializationContext.deserialize((JsonElement) entry.getValue(), TicketTierNameDescription.class));
                        }
                    } catch (JsonParseException unused) {
                    }
                }
                if (mapT.isEmpty()) {
                    throw new JsonParseException("No tier name description available");
                }
                if (asJsonObject.entrySet().size() > mapT.size()) {
                    asJsonObject.entrySet().size();
                    mapT.size();
                }
                return mapT;
            }

            private TimeZone createTimeZone(JsonObject jsonObject) {
                TimeZone timeZone = null;
                try {
                    String asString = jsonObject.has("timeZone") ? jsonObject.get("timeZone").getAsString() : null;
                    if (!y.b(asString)) {
                        timeZone = TimeZone.getTimeZone(asString);
                    }
                } catch (Exception unused) {
                }
                return timeZone == null ? TimeZone.getDefault() : timeZone;
            }

            /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
            public TieredTicketsCalendar m92deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                TimeZone timeZoneCreateTimeZone = createTimeZone(asJsonObject);
                return new TieredTicketsCalendar(createDateToTierNameMap(asJsonObject, timeZoneCreateTimeZone), createTierNameToTierDescriptionMap(asJsonObject, jsonDeserializationContext), timeZoneCreateTimeZone);
            }
        };
    }

    public Map<Calendar, TieredTicketDate> getDateToTicketTierNameMap() {
        return Collections.unmodifiableMap(this.dateToTicketTierNameMap);
    }

    public Map<String, TicketTierNameDescription> getTierNameToTierDescriptionMap() {
        return Collections.unmodifiableMap(this.tierNameToTierDescriptionMap);
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    private TieredTicketsCalendar(Map<Calendar, TieredTicketDate> map, Map<String, TicketTierNameDescription> map2, TimeZone timeZone) {
        this.dateToTicketTierNameMap = map;
        this.tierNameToTierDescriptionMap = map2;
        this.timeZone = timeZone;
    }
}
