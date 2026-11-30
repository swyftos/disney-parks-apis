package com.disney.wdpro.ticket_sales_base_lib.business;

import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.x0;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@SuppressFBWarnings({"NP_NULL_PARAM_DEREF"})
public class Price implements Serializable {
    private static x0<SupportedCurrency, Locale> currencyCodeToLocaleMap = createCurrencyCodeToLocaleMap();
    private static final long serialVersionUID = 1;
    private final SafeCurrency currency;
    private final BigDecimal value;

    private enum CompareOperation {
        MIN,
        MAX
    }

    public static class PriceDeserializer implements JsonDeserializer<Price> {
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public Price m88deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            BigDecimal asBigDecimal;
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject.has("total")) {
                asBigDecimal = asJsonObject.get("total").getAsBigDecimal();
            } else {
                asBigDecimal = asJsonObject.has(Constants.VALUE) ? asJsonObject.get(Constants.VALUE).getAsBigDecimal() : null;
            }
            String asString = asJsonObject.get("currency").getAsString();
            if (asString == null) {
                throw new JsonParseException("currency not found");
            }
            if (SupportedCurrency.findByCode(asString) != null) {
                return Price.priceFromCurrencyCode(asString, asBigDecimal);
            }
            throw new JsonParseException("currency " + asString + " not supported");
        }
    }

    public static final class SafeCurrency implements Serializable {
        private static final long serialVersionUID = 1;
        private final Currency currency;
        private final String currencyCode;

        private SafeCurrency(String str, Currency currency) {
            this.currencyCode = str;
            this.currency = currency;
        }

        private static Currency createCurrencyIfPossible(String str) {
            try {
                return Currency.getInstance(str);
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static SafeCurrency getCurrencyFromCode(String str) {
            return new SafeCurrency(str, createCurrencyIfPossible(str));
        }

        public boolean equals(Object obj) {
            if (obj instanceof SafeCurrency) {
                SafeCurrency safeCurrency = (SafeCurrency) obj;
                if (o.a(this.currencyCode, safeCurrency.currencyCode) && o.a(this.currency, safeCurrency.currency)) {
                    return true;
                }
            }
            return false;
        }

        public String getCurrencyCode() {
            return this.currencyCode;
        }

        public int getDefaultFractionDigits() {
            Currency currency = this.currency;
            if (currency != null) {
                return currency.getDefaultFractionDigits();
            }
            return -1;
        }

        public String getName() {
            return getName(Locale.getDefault());
        }

        public p<String> getSymbol() {
            String symbol;
            Locale locale = (Locale) Price.currencyCodeToLocaleMap.get(SupportedCurrency.findByCurrency(getCurrencyFromCode(this.currencyCode)));
            Currency currency = this.currency;
            if (currency != null) {
                symbol = locale != null ? currency.getSymbol(locale) : currency.getSymbol();
            } else {
                symbol = null;
            }
            return p.b(symbol);
        }

        public int hashCode() {
            return o.b(new Object[]{this.currencyCode}) + o.b(new Object[]{this.currency});
        }

        public String getName(Locale locale) {
            try {
                if (this.currency != null && locale != null && !locale.getISO3Language().equalsIgnoreCase(Locale.ENGLISH.getISO3Language())) {
                    return this.currency.getDisplayName(locale);
                }
            } catch (Exception unused) {
                Objects.toString(locale);
            }
            return this.currencyCode;
        }
    }

    public enum SupportedCurrency {
        USD("USD"),
        CNY("CNY");

        private static final Map<SafeCurrency, SupportedCurrency> LOOKUP = q1.t();
        private final SafeCurrency currency;

        static {
            for (SupportedCurrency supportedCurrency : values()) {
                s.z(LOOKUP.put(supportedCurrency.currency, supportedCurrency) == null, "currency needs to be unique");
            }
        }

        SupportedCurrency(String str) {
            this.currency = SafeCurrency.getCurrencyFromCode(str);
        }

        public static SupportedCurrency findByCode(String str) {
            return LOOKUP.get(SafeCurrency.getCurrencyFromCode(str));
        }

        public static SupportedCurrency findByCurrency(SafeCurrency safeCurrency) {
            return LOOKUP.get(safeCurrency);
        }

        public SafeCurrency getCurrency() {
            return this.currency;
        }
    }

    private Price(String str, BigDecimal bigDecimal) {
        this(SafeCurrency.getCurrencyFromCode(str), bigDecimal);
    }

    public static BigDecimal ceileIntFromBigDecimal(BigDecimal bigDecimal) {
        return bigDecimal != null ? bigDecimal.setScale(0, RoundingMode.CEILING) : BigDecimal.ZERO;
    }

    private Price comparePrice(CompareOperation compareOperation, Price price) {
        CompareOperation compareOperation2 = CompareOperation.MIN;
        s.e(compareOperation == compareOperation2 || compareOperation == CompareOperation.MAX, "Unknown operation");
        s.t(price, "otherPrice == null");
        s.e(this.currency.equals(price.currency), "price currency should be equal");
        return (compareOperation != compareOperation2 ? this.value.max(price.value) != this.value : this.value.min(price.value) != this.value) ? price : this;
    }

    private static x0<SupportedCurrency, Locale> createCurrencyCodeToLocaleMap() {
        x0.b bVarB = x0.b();
        bVarB.g(SupportedCurrency.USD, Locale.US);
        bVarB.g(SupportedCurrency.CNY, Locale.CHINA);
        x0<SupportedCurrency, Locale> x0VarA = bVarB.a();
        if (EnumSet.allOf(SupportedCurrency.class).size() == x0VarA.size()) {
            return x0VarA;
        }
        throw new IllegalStateException("Not all values of enum " + SupportedCurrency.class.getSimpleName() + " placed in map");
    }

    public static Price priceFromCurrency(SafeCurrency safeCurrency, BigDecimal bigDecimal) {
        s.t(safeCurrency, "currency == null");
        s.t(bigDecimal, "value == null");
        return new Price(safeCurrency, bigDecimal);
    }

    public static Price priceFromCurrencyCode(String str, BigDecimal bigDecimal) {
        s.e(!y.b(str), "currencyCode null or empty");
        s.t(bigDecimal, "value == null");
        return new Price(str.toUpperCase(Locale.US), bigDecimal);
    }

    public Price add(Price price) {
        s.t(price, "priceToAdd == null");
        s.e(this.currency.equals(price.currency), "price currency should be equal");
        return new Price(this.currency, this.value.add(price.value));
    }

    public boolean equals(Object obj) {
        if (obj instanceof Price) {
            Price price = (Price) obj;
            if (o.a(this.value, price.value) && o.a(this.currency, price.currency)) {
                return true;
            }
        }
        return false;
    }

    public SafeCurrency getCurrency() {
        return this.currency;
    }

    public String getDisplayPrice() {
        Locale locale = (Locale) currencyCodeToLocaleMap.get(SupportedCurrency.findByCurrency(this.currency));
        return (locale != null ? NumberFormat.getCurrencyInstance(locale) : NumberFormat.getCurrencyInstance()).format(this.value);
    }

    public String getFormatCurrencyWithoutDecimals() {
        Locale locale = (Locale) currencyCodeToLocaleMap.get(SupportedCurrency.findByCurrency(this.currency));
        NumberFormat currencyInstance = locale != null ? NumberFormat.getCurrencyInstance(locale) : NumberFormat.getCurrencyInstance();
        currencyInstance.setParseIntegerOnly(true);
        currencyInstance.setMaximumFractionDigits(0);
        return currencyInstance.format(ceileIntFromBigDecimal(this.value));
    }

    public BigDecimal getValue() {
        return this.value;
    }

    public int hashCode() {
        return o.b(new Object[]{this.value}) + o.b(new Object[]{this.currency});
    }

    public Price max(Price price) {
        return comparePrice(CompareOperation.MAX, price);
    }

    public Price min(Price price) {
        return comparePrice(CompareOperation.MIN, price);
    }

    public Price multiply(int i) {
        return new Price(this.currency, this.value.multiply(new BigDecimal(i)));
    }

    public Price subtract(Price price) {
        s.t(price, "priceToSubtract == null");
        s.e(this.currency.equals(price.currency), "price currency should be equal");
        s.e(this.value.compareTo(price.value) >= 0, "Negative price is not valid");
        return new Price(this.currency, this.value.subtract(price.value));
    }

    public String toString() {
        return getDisplayPrice();
    }

    private Price(SafeCurrency safeCurrency, BigDecimal bigDecimal) {
        this.value = bigDecimal;
        this.currency = safeCurrency;
    }
}
