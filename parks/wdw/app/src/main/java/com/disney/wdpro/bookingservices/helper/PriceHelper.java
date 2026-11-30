package com.disney.wdpro.bookingservices.helper;

import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.bookingservices.model.Price;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/bookingservices/helper/PriceHelper;", "", "<init>", "()V", "currencyCodeToLocaleMap", "", "Lcom/disney/wdpro/bookingservices/model/Currency;", "Ljava/util/Locale;", "multiply", "Lcom/disney/wdpro/bookingservices/model/Price;", "currentPrice", "multiplicand", "", "getDisplayPrice", "", TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRICE, "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PriceHelper {

    @NotNull
    private final Map<Currency, Locale> currencyCodeToLocaleMap = MapsKt.mapOf(TuplesKt.to(Currency.USD, Locale.US));

    @Inject
    public PriceHelper() {
    }

    @NotNull
    public final String getDisplayPrice(@NotNull Price price) {
        Intrinsics.checkNotNullParameter(price, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRICE);
        Locale locale = this.currencyCodeToLocaleMap.get(price.getCurrency());
        if (locale == null) {
            locale = Locale.US;
        }
        String str = NumberFormat.getCurrencyInstance(locale).format(price.getValue());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final Price multiply(@NotNull Price currentPrice, int multiplicand) {
        Intrinsics.checkNotNullParameter(currentPrice, "currentPrice");
        Currency currency = currentPrice.getCurrency();
        BigDecimal bigDecimalMultiply = currentPrice.getValue().multiply(new BigDecimal(multiplicand));
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
        return new Price(currency, bigDecimalMultiply);
    }
}
