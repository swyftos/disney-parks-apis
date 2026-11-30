package com.disney.wdpro.bookingservices.model.fastpass.order;

import com.disney.wdpro.bookingservices.model.fastpass.products.FastPassProductState;
import com.disney.wdpro.bookingservices.model.fastpass.products.FastPassProductType;
import com.disney.wdpro.bookingservices.utils.DateUtils;
import com.google.common.base.y;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class FastPassOrderItem implements Serializable {
    public static final SimpleDateFormat validityStartDateFormatter = new SimpleDateFormat(DateUtils.VALIDITY_START_DATE_FORMAT);
    public final String affiliationKey;
    public final String categoryId = "FastPass";
    public final FastPassProductType fastPassProductType;
    public final String parkName;
    public final FastPassProductState productState;
    public final int quantity;
    public final String sku;
    public final BigDecimal unitPrice;
    public final Date validityStartDate;

    public FastPassOrderItem(@NotNull String str, @NotNull BigDecimal bigDecimal, int i, @NotNull Date date, @NotNull FastPassProductState fastPassProductState, @NotNull FastPassProductType fastPassProductType, @NotNull String str2, @NotNull String str3) throws IllegalArgumentException {
        if (y.b(str) || bigDecimal == null || i <= 0 || date == null || fastPassProductState == null || fastPassProductType == null || y.b(str2) || y.b(str3)) {
            throw new IllegalArgumentException("Some of the Order item information is missing.");
        }
        this.sku = str;
        this.unitPrice = bigDecimal;
        this.quantity = i;
        this.validityStartDate = date;
        this.productState = fastPassProductState;
        this.fastPassProductType = fastPassProductType;
        this.parkName = str2;
        this.affiliationKey = str3;
    }
}
