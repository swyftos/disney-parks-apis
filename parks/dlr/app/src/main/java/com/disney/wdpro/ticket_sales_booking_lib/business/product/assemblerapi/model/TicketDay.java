package com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model;

import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.assemblerapi.model.PolicyMap;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.z;
import com.google.common.reflect.f;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@SuppressFBWarnings({"NP_NULL_PARAM_DEREF"})
public class TicketDay implements Comparable<TicketDay>, Serializable {
    private static final long serialVersionUID = 1;
    private final String calendarId;
    private final Boolean isTieredDay;
    private final Integer numDay;
    private final List<String> policyIds;
    private String policyText;
    private final Price startingFromPrice;

    public TicketDay(Boolean bool, Integer num, Price price, String str, List<String> list) {
        this.isTieredDay = bool;
        this.numDay = num;
        this.startingFromPrice = price;
        this.calendarId = y.a(str);
        this.policyIds = list;
    }

    public static Object getDeserializer() {
        return new JsonDeserializer<TicketDay>() { // from class: com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketDay.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
            /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
            public TicketDay m274deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
                boolean z;
                boolean z2;
                Price price;
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                Integer numValueOf = Integer.valueOf(asJsonObject.get("day").getAsInt());
                if (asJsonObject.has("isTiered") && asJsonObject.get("isTiered").getAsBoolean()) {
                    z = true;
                    z2 = true;
                } else {
                    z = false;
                    z2 = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                try {
                    Pricing pricing = (Pricing) jsonDeserializationContext.deserialize(asJsonObject.get("startingFromPrice"), Pricing.class);
                    price = pricing != null ? (Price) pricing.getSubtotal().h() : null;
                } catch (Exception unused) {
                }
                String asString = asJsonObject.has("calendarId") ? asJsonObject.get("calendarId").getAsString() : null;
                boolean zB = z2 ^ y.b(asString);
                if (z == zB) {
                    return new TicketDay(boolValueOf, numValueOf, price, asString, asJsonObject.has("policyIds") ? (List) jsonDeserializationContext.deserialize(asJsonObject.get("policyIds"), new f<List<String>>() { // from class: com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketDay.1.1
                    }.getType()) : null);
                }
                throw new JsonParseException(String.format("Tiered day boolean [%s] should be equal to calendar present boolean [%s].", boolValueOf, Boolean.valueOf(zB)));
            }
        };
    }

    public boolean equals(Object obj) {
        if (obj instanceof TicketDay) {
            return o.a(this.numDay, ((TicketDay) obj).numDay);
        }
        return false;
    }

    public p<String> getCalendarId() {
        return p.b(this.calendarId);
    }

    public Integer getNumDay() {
        return this.numDay;
    }

    public p<String> getPolicyText() {
        return p.b(this.policyText);
    }

    public p<Price> getStartingFromPrice() {
        return p.b(this.startingFromPrice);
    }

    public int hashCode() {
        return o.b(new Object[]{this.numDay});
    }

    public Boolean isTieredDay() {
        return this.isTieredDay;
    }

    void resolvePolicyLinks(PolicyMap policyMap) {
        StringBuilder sb = new StringBuilder();
        List<String> list = this.policyIds;
        if (list == null) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Policy policy = (Policy) policyMap.get(it.next());
            if (policy != null) {
                sb.append((String) policy.getPolicyDescriptionMap().get(PolicyGroup.PolicyDescriptionKey.TICKET_SELECTION_DAY_POLICY_DESCRIPTION));
            }
        }
        this.policyText = sb.toString();
    }

    public String toString() {
        String strE = y.e(this.calendarId);
        Price price = this.startingFromPrice;
        return String.format("[num %d tiered[%s] %s %s] ids = [%s]", this.numDay, this.isTieredDay, strE, price != null ? price.toString() : "", this.policyText);
    }

    @Override // java.lang.Comparable
    public int compareTo(TicketDay ticketDay) {
        return z.k().f(this.numDay, ticketDay.numDay).j();
    }
}
