package com.disney.wdpro.ticket_sales_base_lib.business.calendar;

import com.disney.wdpro.ticket_sales_base_lib.utils.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class TieredTicketCalendarMap extends HashMap<String, TieredTicketsCalendar> {
    public static Object getDeserializer() {
        return new JsonDeserializer<TieredTicketCalendarMap>() { // from class: com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketCalendarMap.1
            /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
            public TieredTicketCalendarMap m91deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
                return (TieredTicketCalendarMap) JsonUtils.populateMapFromJson(jsonElement.getAsJsonObject(), jsonDeserializationContext, TieredTicketsCalendar.class, new TieredTicketCalendarMap());
            }
        };
    }
}
