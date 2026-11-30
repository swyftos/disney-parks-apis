package com.disney.wdpro.ticket_sales_base_lib.business;

import com.google.common.base.p;
import com.google.common.collect.q1;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@SuppressFBWarnings({"NP_NULL_PARAM_DEREF", "NP_NULL_PARAM_DEREF_NONVIRTUAL"})
public class Pricing implements Serializable {
    private static final int HASH_CODE_NUMBER = 31;
    public static final Map<Price.SupportedCurrency, Pricing> ZERO_VALUES = createZeroValues();
    private static final long serialVersionUID = 1;
    private final p<Price> baseTotalValue;
    private final String currencyCode;
    private final Price gratuity;
    private final p<Price> subtotal;
    private final p<Price> tax;
    private final boolean taxIncluded;
    private final Price total;
    private final p<Price> totalTicketValue;

    public static class PricingDeserializer implements JsonDeserializer<Pricing> {
        private static final String TICKET_CURRENCY_KEY = "currency";
        private static final String TICKET_PRICE_BASE_TOTAL_VALUE_KEY = "baseTotalValue";
        private static final String TICKET_PRICE_GRATUITY_KEY = "gratuity";
        private static final String TICKET_PRICE_SUBTOTAL_KEY = "subtotal";
        private static final String TICKET_PRICE_TAX_KEY = "tax";
        private static final String TICKET_PRICE_TICKET_VALUE_KEY = "totalTicketValue";
        private static final String TICKET_PRICE_TOTAL_KEY = "total";
        private static final String TICKET_TAX_INCLUDED_KEY = "taxIncluded";

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public Pricing m89deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            BigDecimal asBigDecimal = asJsonObject.get(TICKET_PRICE_TOTAL_KEY).getAsBigDecimal();
            String asString = asJsonObject.get(TICKET_CURRENCY_KEY).getAsString();
            if (asString == null) {
                throw new JsonParseException("required element currency not found");
            }
            if (Price.SupportedCurrency.findByCode(asString) != null) {
                return new Pricing(asJsonObject.has(TICKET_PRICE_SUBTOTAL_KEY) ? asJsonObject.get(TICKET_PRICE_SUBTOTAL_KEY).getAsBigDecimal() : null, asJsonObject.has(TICKET_PRICE_TAX_KEY) ? asJsonObject.get(TICKET_PRICE_TAX_KEY).getAsBigDecimal() : null, asBigDecimal, asJsonObject.has(TICKET_PRICE_GRATUITY_KEY) ? asJsonObject.get(TICKET_PRICE_GRATUITY_KEY).getAsBigDecimal() : BigDecimal.valueOf(0L), asJsonObject.has(TICKET_PRICE_TICKET_VALUE_KEY) ? asJsonObject.get(TICKET_PRICE_TICKET_VALUE_KEY).getAsBigDecimal() : null, asJsonObject.has(TICKET_PRICE_BASE_TOTAL_VALUE_KEY) ? asJsonObject.get(TICKET_PRICE_BASE_TOTAL_VALUE_KEY).getAsBigDecimal() : null, asString, asJsonObject.has(TICKET_TAX_INCLUDED_KEY) ? asJsonObject.get(TICKET_TAX_INCLUDED_KEY).getAsBoolean() : false);
            }
            throw new JsonParseException("currency " + asString + " not supported");
        }
    }

    public static class PricingSerializer implements JsonSerializer<Pricing> {
        public JsonElement serialize(Pricing pricing, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject jsonObject = new JsonObject();
            if (pricing.getSubtotal().d()) {
                jsonObject.addProperty("subtotal", ((Price) pricing.getSubtotal().c()).getValue());
            }
            if (pricing.getTax().d()) {
                jsonObject.addProperty("tax", ((Price) pricing.getTax().c()).getValue());
            }
            if (pricing.getTotalTicketValue().d()) {
                jsonObject.addProperty("totalTicketValue", ((Price) pricing.getTotalTicketValue().c()).getValue());
            }
            if (pricing.getBaseTotalValue().d()) {
                jsonObject.addProperty("baseTotalValue", ((Price) pricing.getBaseTotalValue().c()).getValue());
            }
            String currencyCode = pricing.getCurrencyCode();
            BigDecimal value = pricing.getTotal().getValue();
            jsonObject.addProperty("currency", currencyCode);
            jsonObject.addProperty("total", value);
            jsonObject.addProperty("taxIncluded", Boolean.valueOf(pricing.getTaxIncluded()));
            return jsonObject;
        }
    }

    private static Map<Price.SupportedCurrency, Pricing> createZeroValues() {
        EnumMap enumMapS = q1.s(Price.SupportedCurrency.class);
        Price.SupportedCurrency supportedCurrency = Price.SupportedCurrency.USD;
        BigDecimal bigDecimal = BigDecimal.ZERO;
        enumMapS.put(supportedCurrency, new Pricing(bigDecimal, bigDecimal, bigDecimal, bigDecimal, bigDecimal, bigDecimal, "USD", false));
        enumMapS.put(Price.SupportedCurrency.CNY, new Pricing(bigDecimal, bigDecimal, bigDecimal, bigDecimal, bigDecimal, bigDecimal, "CNY", false));
        if (EnumSet.allOf(Price.SupportedCurrency.class).size() == enumMapS.size()) {
            return q1.n(enumMapS);
        }
        throw new IllegalStateException("Not all values of enum " + Price.SupportedCurrency.class.getSimpleName() + " placed in map");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Pricing pricing = (Pricing) obj;
            if (this.taxIncluded == pricing.taxIncluded && Objects.equals(this.subtotal, pricing.subtotal) && Objects.equals(this.tax, pricing.tax) && Objects.equals(this.total, pricing.total) && Objects.equals(this.gratuity, pricing.gratuity) && Objects.equals(this.totalTicketValue, pricing.totalTicketValue) && Objects.equals(this.baseTotalValue, pricing.baseTotalValue) && Objects.equals(this.currencyCode, pricing.currencyCode)) {
                return true;
            }
        }
        return false;
    }

    public p<Price> getBaseTotalValue() {
        return this.baseTotalValue;
    }

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    public Price getGratuity() {
        return this.gratuity;
    }

    public p<Price> getSubtotal() {
        return this.subtotal;
    }

    public p<Price> getTax() {
        return this.tax;
    }

    public boolean getTaxIncluded() {
        return this.taxIncluded;
    }

    public Price getTotal() {
        return this.total;
    }

    public p<Price> getTotalTicketValue() {
        return this.totalTicketValue;
    }

    public int hashCode() {
        return Objects.hash(this.subtotal, this.tax, this.total, this.gratuity, this.totalTicketValue, this.baseTotalValue, this.currencyCode, Boolean.valueOf(this.taxIncluded));
    }

    public boolean isTaxIncluded() {
        return this.taxIncluded;
    }

    public Pricing multiply(int i) {
        return new Pricing(this.subtotal.d() ? ((Price) this.subtotal.c()).multiply(i) : null, this.tax.d() ? ((Price) this.tax.c()).multiply(i) : null, this.total.multiply(i), this.gratuity.multiply(i), this.totalTicketValue.d() ? ((Price) this.totalTicketValue.c()).multiply(i) : null, this.baseTotalValue.d() ? ((Price) this.baseTotalValue.c()).multiply(i) : null, this.taxIncluded, this.currencyCode);
    }

    public String toString() {
        return String.format("subtotal [%s] tax[%s] total[%s] currency[%s] %n", this.subtotal, this.tax, this.total, this.currencyCode);
    }

    public Pricing(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, String str, boolean z) {
        this(bigDecimal != null ? Price.priceFromCurrencyCode(str, bigDecimal) : null, bigDecimal2 != null ? Price.priceFromCurrencyCode(str, bigDecimal2) : null, Price.priceFromCurrencyCode(str, bigDecimal3), Price.priceFromCurrencyCode(str, bigDecimal4), (Price) null, (Price) null, z, str);
    }

    private Pricing(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, BigDecimal bigDecimal6, String str, boolean z) {
        this(bigDecimal != null ? Price.priceFromCurrencyCode(str, bigDecimal) : null, bigDecimal2 != null ? Price.priceFromCurrencyCode(str, bigDecimal2) : null, Price.priceFromCurrencyCode(str, bigDecimal3), Price.priceFromCurrencyCode(str, bigDecimal4), bigDecimal5 != null ? Price.priceFromCurrencyCode(str, bigDecimal5) : null, bigDecimal6 != null ? Price.priceFromCurrencyCode(str, bigDecimal6) : null, z, str);
    }

    private Pricing(Price price, Price price2, Price price3, Price price4, Price price5, Price price6, boolean z, String str) {
        this.subtotal = p.b(price);
        this.tax = p.b(price2);
        this.total = price3;
        this.gratuity = price4;
        this.totalTicketValue = p.b(price5);
        this.baseTotalValue = p.b(price6);
        this.taxIncluded = z;
        this.currencyCode = str;
    }
}
