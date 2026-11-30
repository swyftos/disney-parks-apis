package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalPromoDetails;
import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001:\u00014B¿\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0014\u0012\u0006\u0010\u0019\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0014\u0012\u0006\u0010\u001b\u001a\u00020\u0014\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000b¢\u0006\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0011\u0010\u0017\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u0011\u0010\u0018\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010/R\u0011\u0010\u0019\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010/R\u0011\u0010\u001a\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010/R\u0011\u0010\u001b\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010/R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)¨\u00065"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotal;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "discountAmountInCents", "", "discountRate", "", "serviceChargeInCents", "taxRate", "totalTaxAmountInCents", "totalAmountInCents", "totalsWithPayments", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;", "lineItems", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotalLineItem;", ServicesConstants.PROMOTIONS, "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalPromoDetails;", ServicesConstants.APP_SESSION_ID, "", "sessionUpdated", "", "appHash", ServicesConstants.APP_CLIENT_ID, "defaultPaymentType", "isDisneyVisaCardDiscountApplied", "isDisneyVisaCardDefaultPayment", "isDisneyVisaCardAffiliation", "isDisneyVisaEligible", "affiliations", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotalAffiliationItem;", "<init>", "(IDIDIILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/util/List;)V", "getDiscountAmountInCents", "()I", "getDiscountRate", "()D", "getServiceChargeInCents", "getTaxRate", "getTotalTaxAmountInCents", "getTotalAmountInCents", "getTotalsWithPayments", "()Ljava/util/List;", "getLineItems", "getPromotions", "getAppSessionId", "()Ljava/lang/String;", "getSessionUpdated", "()Z", "getAppHash", "getAppClientId", "getDefaultPaymentType", "getAffiliations", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderTotal implements OppSerializable {
    public static final int $stable = 8;

    @Nullable
    private final List<OrderTotalAffiliationItem> affiliations;

    @Nullable
    private final String appClientId;

    @Nullable
    private final String appHash;

    @NotNull
    private final String appSessionId;

    @NotNull
    private final String defaultPaymentType;
    private final int discountAmountInCents;
    private final double discountRate;
    private final boolean isDisneyVisaCardAffiliation;
    private final boolean isDisneyVisaCardDefaultPayment;
    private final boolean isDisneyVisaCardDiscountApplied;
    private final boolean isDisneyVisaEligible;

    @NotNull
    private final List<OrderTotalLineItem> lineItems;

    @NotNull
    private final List<OrderTotalPromoDetails> promotions;
    private final int serviceChargeInCents;
    private final boolean sessionUpdated;
    private final double taxRate;
    private final int totalAmountInCents;
    private final int totalTaxAmountInCents;

    @NotNull
    private final List<TotalWithPayments> totalsWithPayments;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010 \u001a\u00020!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0016X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0016X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0016X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotal$Builder;", "", "<init>", "()V", "discountAmountInCents", "", "discountRate", "", "serviceChargeInCents", "taxRate", "totalTaxAmountInCents", "totalAmountInCents", "totalsWithPayments", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;", "lineItems", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotalLineItem;", ServicesConstants.PROMOTIONS, "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalPromoDetails;", ServicesConstants.APP_SESSION_ID, "", "sessionUpdated", "", "appHash", ServicesConstants.APP_CLIENT_ID, "defaultPaymentType", "isDisneyVisaCardDiscountApplied", "isDisneyVisaCardDefaultPayment", "isDisneyVisaCardAffiliation", "isDisneyVisaEligible", "affiliations", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotalAffiliationItem;", "build", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotal;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private final int discountAmountInCents;
        private final double discountRate;
        private final boolean isDisneyVisaCardAffiliation;
        private final boolean isDisneyVisaCardDefaultPayment;
        private final boolean isDisneyVisaCardDiscountApplied;
        private final boolean isDisneyVisaEligible;
        private final int serviceChargeInCents;
        private final boolean sessionUpdated;
        private final double taxRate;
        private final int totalAmountInCents;
        private final int totalTaxAmountInCents;

        @NotNull
        private final List<TotalWithPayments> totalsWithPayments = CollectionsKt.emptyList();

        @NotNull
        private final List<OrderTotalLineItem> lineItems = CollectionsKt.emptyList();

        @NotNull
        private final List<OrderTotalPromoDetails> promotions = CollectionsKt.emptyList();

        @NotNull
        private final String appSessionId = "";

        @NotNull
        private final String appHash = "";

        @NotNull
        private final String appClientId = "";

        @NotNull
        private final String defaultPaymentType = "";

        @NotNull
        private final List<OrderTotalAffiliationItem> affiliations = CollectionsKt.emptyList();

        @NotNull
        public final OrderTotal build() {
            return new OrderTotal(this.discountAmountInCents, this.discountRate, this.serviceChargeInCents, this.taxRate, this.totalTaxAmountInCents, this.totalAmountInCents, this.totalsWithPayments, this.lineItems, this.promotions, this.appSessionId, this.sessionUpdated, this.appHash, this.appClientId, this.defaultPaymentType, this.isDisneyVisaCardDiscountApplied, this.isDisneyVisaCardDefaultPayment, this.isDisneyVisaCardAffiliation, this.isDisneyVisaEligible, this.affiliations, null);
        }
    }

    public /* synthetic */ OrderTotal(int i, double d, int i2, double d2, int i3, int i4, List list, List list2, List list3, String str, boolean z, String str2, String str3, String str4, boolean z2, boolean z3, boolean z4, boolean z5, List list4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, d, i2, d2, i3, i4, list, list2, list3, str, z, str2, str3, str4, z2, z3, z4, z5, list4);
    }

    @Nullable
    public final List<OrderTotalAffiliationItem> getAffiliations() {
        return this.affiliations;
    }

    @Nullable
    public final String getAppClientId() {
        return this.appClientId;
    }

    @Nullable
    public final String getAppHash() {
        return this.appHash;
    }

    @NotNull
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @NotNull
    public final String getDefaultPaymentType() {
        return this.defaultPaymentType;
    }

    public final int getDiscountAmountInCents() {
        return this.discountAmountInCents;
    }

    public final double getDiscountRate() {
        return this.discountRate;
    }

    @NotNull
    public final List<OrderTotalLineItem> getLineItems() {
        return this.lineItems;
    }

    @NotNull
    public final List<OrderTotalPromoDetails> getPromotions() {
        return this.promotions;
    }

    public final int getServiceChargeInCents() {
        return this.serviceChargeInCents;
    }

    public final boolean getSessionUpdated() {
        return this.sessionUpdated;
    }

    public final double getTaxRate() {
        return this.taxRate;
    }

    public final int getTotalAmountInCents() {
        return this.totalAmountInCents;
    }

    public final int getTotalTaxAmountInCents() {
        return this.totalTaxAmountInCents;
    }

    @NotNull
    public final List<TotalWithPayments> getTotalsWithPayments() {
        return this.totalsWithPayments;
    }

    /* JADX INFO: renamed from: isDisneyVisaCardAffiliation, reason: from getter */
    public final boolean getIsDisneyVisaCardAffiliation() {
        return this.isDisneyVisaCardAffiliation;
    }

    /* JADX INFO: renamed from: isDisneyVisaCardDefaultPayment, reason: from getter */
    public final boolean getIsDisneyVisaCardDefaultPayment() {
        return this.isDisneyVisaCardDefaultPayment;
    }

    /* JADX INFO: renamed from: isDisneyVisaCardDiscountApplied, reason: from getter */
    public final boolean getIsDisneyVisaCardDiscountApplied() {
        return this.isDisneyVisaCardDiscountApplied;
    }

    /* JADX INFO: renamed from: isDisneyVisaEligible, reason: from getter */
    public final boolean getIsDisneyVisaEligible() {
        return this.isDisneyVisaEligible;
    }

    private OrderTotal(int i, double d, int i2, double d2, int i3, int i4, List<TotalWithPayments> list, List<OrderTotalLineItem> list2, List<OrderTotalPromoDetails> list3, String str, boolean z, String str2, String str3, String str4, boolean z2, boolean z3, boolean z4, boolean z5, List<OrderTotalAffiliationItem> list4) {
        this.discountAmountInCents = i;
        this.discountRate = d;
        this.serviceChargeInCents = i2;
        this.taxRate = d2;
        this.totalTaxAmountInCents = i3;
        this.totalAmountInCents = i4;
        this.totalsWithPayments = list;
        this.lineItems = list2;
        this.promotions = list3;
        this.appSessionId = str;
        this.sessionUpdated = z;
        this.appHash = str2;
        this.appClientId = str3;
        this.defaultPaymentType = str4;
        this.isDisneyVisaCardDiscountApplied = z2;
        this.isDisneyVisaCardDefaultPayment = z3;
        this.isDisneyVisaCardAffiliation = z4;
        this.isDisneyVisaEligible = z5;
        this.affiliations = list4;
    }
}
