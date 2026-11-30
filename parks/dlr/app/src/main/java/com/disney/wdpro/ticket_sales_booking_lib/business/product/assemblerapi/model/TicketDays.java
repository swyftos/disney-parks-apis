package com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model;

import com.google.common.collect.t2;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class TicketDays extends ArrayList<TicketDay> {
    public static Object getDeserializer() {
        return new JsonDeserializer<TicketDays>() { // from class: com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketDays.1
            /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
            public TicketDays m275deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
                TicketDays ticketDays = new TicketDays();
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                if (asJsonObject.has("ticketDays")) {
                    HashSet hashSetG = t2.g();
                    Iterator it = asJsonObject.get("ticketDays").getAsJsonArray().iterator();
                    while (it.hasNext()) {
                        try {
                            hashSetG.add((TicketDay) jsonDeserializationContext.deserialize((JsonElement) it.next(), TicketDay.class));
                        } catch (Exception unused) {
                        }
                    }
                    ticketDays.addAll(hashSetG);
                }
                return ticketDays;
            }
        };
    }
}
