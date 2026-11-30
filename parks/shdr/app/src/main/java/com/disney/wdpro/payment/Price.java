package com.disney.wdpro.payment;

import com.disney.wdpro.hybrid_framework.ui.analytics.PaymentAnalyticsConstants;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class Price implements Serializable {
    private static ImmutableMap<SupportedCurrency, Locale> currencyCodeToLocaleMap = createCurrencyCodeToLocaleMap();
    private static final long serialVersionUID = 1;
    private final SafeCurrency currency;
    private final BigDecimal value;

    private enum CompareOperation {
        MIN,
        MAX
    }

    public static class PriceDeserializer implements JsonDeserializer {
        @Override // com.google.gson.JsonDeserializer
        public Price deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            BigDecimal asBigDecimal = asJsonObject.get("total").getAsBigDecimal();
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
                if (Objects.equal(this.currencyCode, safeCurrency.currencyCode) && Objects.equal(this.currency, safeCurrency.currency)) {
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

        public String getName(Locale locale) {
            try {
                if (this.currency != null && locale != null && !locale.getISO3Language().equalsIgnoreCase(Locale.ENGLISH.getISO3Language())) {
                    return this.currency.getDisplayName(locale);
                }
            } catch (Exception unused) {
                java.util.Objects.toString(locale);
            }
            return this.currencyCode;
        }

        public Optional<String> getSymbol() {
            String symbol;
            Locale locale = (Locale) Price.currencyCodeToLocaleMap.get(SupportedCurrency.findByCurrency(getCurrencyFromCode(this.currencyCode)));
            Currency currency = this.currency;
            if (currency != null) {
                symbol = locale != null ? currency.getSymbol(locale) : currency.getSymbol();
            } else {
                symbol = null;
            }
            return Optional.fromNullable(symbol);
        }

        public int hashCode() {
            return Objects.hashCode(this.currencyCode) + Objects.hashCode(this.currency);
        }
    }

    public enum SupportedCurrency {
        USD("USD"),
        CNY(PaymentAnalyticsConstants.CURRENCY_SYMBOL);

        private static final Map<SafeCurrency, SupportedCurrency> LOOKUP = Maps.newHashMap();
        private final SafeCurrency currency;

        static {
            for (SupportedCurrency supportedCurrency : values()) {
                Preconditions.checkState(LOOKUP.put(supportedCurrency.currency, supportedCurrency) == null, "currency needs to be unique");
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

    private Price(SafeCurrency safeCurrency, BigDecimal bigDecimal) {
        this.value = bigDecimal;
        this.currency = safeCurrency;
    }

    private Price(String str, BigDecimal bigDecimal) {
        this(SafeCurrency.getCurrencyFromCode(str), bigDecimal);
    }

    private Price comparePrice(CompareOperation compareOperation, Price price) {
        CompareOperation compareOperation2 = CompareOperation.MIN;
        Preconditions.checkArgument(compareOperation == compareOperation2 || compareOperation == CompareOperation.MAX, "Unknown operation");
        Preconditions.checkNotNull(price, "otherPrice == null");
        Preconditions.checkArgument(this.currency.equals(price.currency), "price currency should be equal");
        return (compareOperation != compareOperation2 ? this.value.max(price.value) != this.value : this.value.min(price.value) != this.value) ? price : this;
    }

    private static ImmutableMap<SupportedCurrency, Locale> createCurrencyCodeToLocaleMap() {
        ImmutableMap.Builder builder = ImmutableMap.builder();
        builder.put(SupportedCurrency.USD, Locale.US);
        builder.put(SupportedCurrency.CNY, Locale.CHINA);
        ImmutableMap<SupportedCurrency, Locale> immutableMapBuild = builder.build();
        if (EnumSet.allOf(SupportedCurrency.class).size() == immutableMapBuild.size()) {
            return immutableMapBuild;
        }
        throw new IllegalStateException("Not all values of enum " + SupportedCurrency.class.getSimpleName() + " placed in map");
    }

    public static Price priceFromCurrency(SafeCurrency safeCurrency, BigDecimal bigDecimal) {
        Preconditions.checkNotNull(safeCurrency, "currency == null");
        Preconditions.checkNotNull(bigDecimal, "value == null");
        return new Price(safeCurrency, bigDecimal);
    }

    public static Price priceFromCurrencyCode(String str, BigDecimal bigDecimal) {
        Preconditions.checkArgument(!Strings.isNullOrEmpty(str), "currencyCode null or empty");
        Preconditions.checkNotNull(bigDecimal, "value == null");
        return new Price(str.toUpperCase(Locale.US), bigDecimal);
    }

    public Price add(Price price) {
        Preconditions.checkNotNull(price, "priceToAdd == null");
        Preconditions.checkArgument(this.currency.equals(price.currency), "price currency should be equal");
        return new Price(this.currency, this.value.add(price.value));
    }

    public boolean equals(Object obj) {
        if (obj instanceof Price) {
            Price price = (Price) obj;
            if (Objects.equal(this.value, price.value) && Objects.equal(this.currency, price.currency)) {
                return true;
            }
        }
        return false;
    }

    public SafeCurrency getCurrency() {
        return this.currency;
    }

    public String getDisplayPrice() {
        Locale locale = currencyCodeToLocaleMap.get(SupportedCurrency.findByCurrency(this.currency));
        return (locale != null ? NumberFormat.getCurrencyInstance(locale) : NumberFormat.getCurrencyInstance()).format(this.value);
    }

    public BigDecimal getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hashCode(this.value) + Objects.hashCode(this.currency);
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
        Preconditions.checkNotNull(price, "priceToSubtract == null");
        Preconditions.checkArgument(this.currency.equals(price.currency), "price currency should be equal");
        Preconditions.checkArgument(this.value.compareTo(price.value) >= 0, "Negative price is not valid");
        return new Price(this.currency, this.value.subtract(price.value));
    }

    public String toString() {
        return getDisplayPrice();
    }
}
