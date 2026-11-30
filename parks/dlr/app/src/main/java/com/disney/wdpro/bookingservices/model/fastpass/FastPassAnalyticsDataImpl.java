package com.disney.wdpro.bookingservices.model.fastpass;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.model.AnalyticsData;
import com.disney.wdpro.bookingservices.model.fastpass.order.FastPassOrderItem;
import com.disney.wdpro.bookingservices.model.fastpass.products.FastPassProductState;
import com.disney.wdpro.bookingservices.utils.DateUtils;
import com.disney.wdpro.bookingservices.utils.FastPassUtils;
import com.google.common.collect.d3;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public class FastPassAnalyticsDataImpl implements AnalyticsData, Serializable {
    private List<String> affiliations;
    private final FastPassProductState fastPassProductState;
    private int minTotalDays;
    private final v0<FastPassOrderItem> orderItems;
    private int partySize;
    private final SimpleDateFormat simpleDateFormat;
    private final HashMap<String, String> analyticsExtras = q1.t();
    private final StringBuilder productString = new StringBuilder();

    public FastPassAnalyticsDataImpl(FastPassProductState fastPassProductState, v0<FastPassOrderItem> v0Var, SimpleDateFormat simpleDateFormat) {
        this.fastPassProductState = fastPassProductState;
        this.orderItems = v0Var;
        this.simpleDateFormat = simpleDateFormat;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public Map<String, String> getAnalyticsExtras() {
        if (this.analyticsExtras.isEmpty()) {
            d3 d3VarJ = this.orderItems.j();
            Date date = null;
            while (d3VarJ.hasNext()) {
                FastPassOrderItem fastPassOrderItem = (FastPassOrderItem) d3VarJ.next();
                if (date == null || fastPassOrderItem.validityStartDate.compareTo(date) < 0) {
                    date = fastPassOrderItem.validityStartDate;
                }
            }
            this.analyticsExtras.put(CheckoutConstants.FAST_PASS_DATE, this.simpleDateFormat.format(date));
            this.analyticsExtras.put(FastPassUtils.PRODUCT_STATE_NAME, this.fastPassProductState.name());
        }
        return this.analyticsExtras;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public String getPartyMakeup() {
        return null;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public int getPartySize() {
        if (this.partySize == 0) {
            d3 d3VarJ = this.orderItems.j();
            while (d3VarJ.hasNext()) {
                this.partySize += ((FastPassOrderItem) d3VarJ.next()).quantity;
            }
        }
        return this.partySize;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public String getProductString() {
        if (this.productString.length() == 0) {
            if (this.fastPassProductState == FastPassProductState.NO_MODIFICATION_STATE) {
                d3 d3VarJ = this.orderItems.j();
                while (d3VarJ.hasNext()) {
                    FastPassOrderItem fastPassOrderItem = (FastPassOrderItem) d3VarJ.next();
                    BigDecimal bigDecimalMultiply = fastPassOrderItem.unitPrice.multiply(new BigDecimal(fastPassOrderItem.quantity));
                    if (this.productString.length() > 0) {
                        this.productString.append(CheckoutConstants.PRODUCT_STRING_JOINER_COMMA);
                    }
                    StringBuilder sb = this.productString;
                    sb.append(CheckoutConstants.FAST_PASS_COMM);
                    sb.append(";");
                    sb.append(CheckoutConstants.FAST_PASS_THREE_COLON);
                    sb.append(fastPassOrderItem.sku);
                    sb.append(";");
                    sb.append(fastPassOrderItem.quantity);
                    sb.append(";");
                    sb.append(FastPassUtils.getTwoDecimalPointPriceString(bigDecimalMultiply));
                }
            } else {
                d3 d3VarJ2 = this.orderItems.j();
                while (d3VarJ2.hasNext()) {
                    FastPassOrderItem fastPassOrderItem2 = (FastPassOrderItem) d3VarJ2.next();
                    BigDecimal bigDecimalMultiply2 = fastPassOrderItem2.unitPrice.multiply(new BigDecimal(fastPassOrderItem2.quantity));
                    if (this.productString.length() > 0) {
                        this.productString.append(CheckoutConstants.PRODUCT_STRING_JOINER_COMMA);
                    }
                    StringBuilder sb2 = this.productString;
                    sb2.append(CheckoutConstants.FAST_PASS_PRODUCT_STRING_MOD);
                    sb2.append(";");
                    sb2.append(CheckoutConstants.FAST_PASS_THREE_COLON);
                    sb2.append(fastPassOrderItem2.sku);
                    sb2.append(";");
                    sb2.append(fastPassOrderItem2.quantity);
                    sb2.append(";");
                    sb2.append(FastPassUtils.getTwoDecimalPointPriceString(bigDecimalMultiply2));
                    sb2.append(";");
                    sb2.append(CheckoutConstants.PRODUCT_STRING_EVAR_36);
                    sb2.append(fastPassOrderItem2.fastPassProductType);
                    sb2.append(CheckoutConstants.PRODUCT_STRING_EVAR_37);
                    sb2.append(this.fastPassProductState.analyticsProductString);
                }
            }
        }
        return this.productString.toString();
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public int getTicketDays() {
        if (this.minTotalDays == 0) {
            d3 d3VarJ = this.orderItems.j();
            Date date = null;
            while (d3VarJ.hasNext()) {
                FastPassOrderItem fastPassOrderItem = (FastPassOrderItem) d3VarJ.next();
                if (date == null || fastPassOrderItem.validityStartDate.compareTo(date) < 0) {
                    date = fastPassOrderItem.validityStartDate;
                }
            }
            Calendar calendar = Calendar.getInstance(this.simpleDateFormat.getTimeZone());
            calendar.setTime(date);
            this.minTotalDays = (int) DateUtils.subtractDays(calendar, Calendar.getInstance(this.simpleDateFormat.getTimeZone()));
        }
        return this.minTotalDays;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public List<String> getTicketOrderItemAffiliations() {
        if (this.affiliations == null) {
            this.affiliations = n1.i();
            d3 d3VarJ = this.orderItems.j();
            while (d3VarJ.hasNext()) {
                this.affiliations.add(((FastPassOrderItem) d3VarJ.next()).affiliationKey);
            }
        }
        return this.affiliations;
    }
}
