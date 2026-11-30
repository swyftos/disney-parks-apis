package com.disney.wdpro.bookingservices.dto;

import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.dine.util.DineConstants;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001:\u0005=>?@AB\u009d\u0001\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\f\u0012&\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u0006¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0004HÆ\u0003J\t\u0010/\u001a\u00020\u0004HÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\u000eHÆ\u0003J\t\u00103\u001a\u00020\u0010HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u00105\u001a\u00020\u0014HÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J)\u00107\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u0006HÆ\u0003Jµ\u0001\u00108\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\f2(\b\u0002\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u0006HÆ\u0001J\u0013\u00109\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\nHÖ\u0001J\t\u0010<\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0015\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R1\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001b¨\u0006B"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "contextId", DineConstants.DEEP_LINK_PARAMETER_ID, "quantity", "", "paymentPlan", "", "deposit", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$DepositDto;", "pricePerMonth", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$PricePerMonthDto;", "names", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto;", "baseUnitPrice", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$BaseUnitPriceDto;", "soCalAffiliation", "ticketUpgradeData", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData;", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;IZLcom/disney/wdpro/bookingservices/dto/AnnualPassDto$DepositDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$PricePerMonthDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$BaseUnitPriceDto;ZLjava/util/HashMap;)V", "getLinks", "()Ljava/util/HashMap;", "getContextId", "()Ljava/lang/String;", "getId", "getQuantity", "()I", "getPaymentPlan", "()Z", "getDeposit", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$DepositDto;", "getPricePerMonth", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$PricePerMonthDto;", "getNames", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto;", "getBaseUnitPrice", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$BaseUnitPriceDto;", "getSoCalAffiliation", "getTicketUpgradeData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "NamesDto", "BaseUnitPriceDto", "TicketUpgradeData", "PricePerMonthDto", "DepositDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnnualPassDto {

    @NotNull
    private final BaseUnitPriceDto baseUnitPrice;

    @NotNull
    private final String contextId;

    @NotNull
    private final DepositDto deposit;

    @NotNull
    private final String id;

    @NotNull
    private final HashMap<String, LinkDto> links;

    @Nullable
    private final NamesDto names;
    private final boolean paymentPlan;

    @NotNull
    private final PricePerMonthDto pricePerMonth;
    private final int quantity;
    private final boolean soCalAffiliation;

    @Nullable
    private final HashMap<String, TicketUpgradeData> ticketUpgradeData;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$BaseUnitPriceDto;", "", "subtotal", "", "tax", "gratuity", "total", "priceDiff", "taxDiff", "priceWithTaxDiff", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "taxIncluded", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;Z)V", "getSubtotal", "()Ljava/lang/String;", "getTax", "getGratuity", "getTotal", "getPriceDiff", "getTaxDiff", "getPriceWithTaxDiff", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getTaxIncluded", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BaseUnitPriceDto {

        @NotNull
        private final Currency currency;

        @NotNull
        private final String gratuity;

        @NotNull
        private final String priceDiff;

        @NotNull
        private final String priceWithTaxDiff;

        @NotNull
        private final String subtotal;

        @NotNull
        private final String tax;

        @NotNull
        private final String taxDiff;
        private final boolean taxIncluded;

        @NotNull
        private final String total;

        public BaseUnitPriceDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull Currency currency, boolean z) {
            Intrinsics.checkNotNullParameter(str, "subtotal");
            Intrinsics.checkNotNullParameter(str2, "tax");
            Intrinsics.checkNotNullParameter(str3, "gratuity");
            Intrinsics.checkNotNullParameter(str4, "total");
            Intrinsics.checkNotNullParameter(str5, "priceDiff");
            Intrinsics.checkNotNullParameter(str6, "taxDiff");
            Intrinsics.checkNotNullParameter(str7, "priceWithTaxDiff");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.subtotal = str;
            this.tax = str2;
            this.gratuity = str3;
            this.total = str4;
            this.priceDiff = str5;
            this.taxDiff = str6;
            this.priceWithTaxDiff = str7;
            this.currency = currency;
            this.taxIncluded = z;
        }

        public static /* synthetic */ BaseUnitPriceDto copy$default(BaseUnitPriceDto baseUnitPriceDto, String str, String str2, String str3, String str4, String str5, String str6, String str7, Currency currency, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = baseUnitPriceDto.subtotal;
            }
            if ((i & 2) != 0) {
                str2 = baseUnitPriceDto.tax;
            }
            if ((i & 4) != 0) {
                str3 = baseUnitPriceDto.gratuity;
            }
            if ((i & 8) != 0) {
                str4 = baseUnitPriceDto.total;
            }
            if ((i & 16) != 0) {
                str5 = baseUnitPriceDto.priceDiff;
            }
            if ((i & 32) != 0) {
                str6 = baseUnitPriceDto.taxDiff;
            }
            if ((i & 64) != 0) {
                str7 = baseUnitPriceDto.priceWithTaxDiff;
            }
            if ((i & 128) != 0) {
                currency = baseUnitPriceDto.currency;
            }
            if ((i & 256) != 0) {
                z = baseUnitPriceDto.taxIncluded;
            }
            Currency currency2 = currency;
            boolean z2 = z;
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return baseUnitPriceDto.copy(str, str2, str11, str4, str10, str8, str9, currency2, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTax() {
            return this.tax;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGratuity() {
            return this.gratuity;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPriceDiff() {
            return this.priceDiff;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTaxDiff() {
            return this.taxDiff;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getPriceWithTaxDiff() {
            return this.priceWithTaxDiff;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final BaseUnitPriceDto copy(@NotNull String subtotal, @NotNull String tax, @NotNull String gratuity, @NotNull String total, @NotNull String priceDiff, @NotNull String taxDiff, @NotNull String priceWithTaxDiff, @NotNull Currency currency, boolean taxIncluded) {
            Intrinsics.checkNotNullParameter(subtotal, "subtotal");
            Intrinsics.checkNotNullParameter(tax, "tax");
            Intrinsics.checkNotNullParameter(gratuity, "gratuity");
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(priceDiff, "priceDiff");
            Intrinsics.checkNotNullParameter(taxDiff, "taxDiff");
            Intrinsics.checkNotNullParameter(priceWithTaxDiff, "priceWithTaxDiff");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new BaseUnitPriceDto(subtotal, tax, gratuity, total, priceDiff, taxDiff, priceWithTaxDiff, currency, taxIncluded);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BaseUnitPriceDto)) {
                return false;
            }
            BaseUnitPriceDto baseUnitPriceDto = (BaseUnitPriceDto) other;
            return Intrinsics.areEqual(this.subtotal, baseUnitPriceDto.subtotal) && Intrinsics.areEqual(this.tax, baseUnitPriceDto.tax) && Intrinsics.areEqual(this.gratuity, baseUnitPriceDto.gratuity) && Intrinsics.areEqual(this.total, baseUnitPriceDto.total) && Intrinsics.areEqual(this.priceDiff, baseUnitPriceDto.priceDiff) && Intrinsics.areEqual(this.taxDiff, baseUnitPriceDto.taxDiff) && Intrinsics.areEqual(this.priceWithTaxDiff, baseUnitPriceDto.priceWithTaxDiff) && this.currency == baseUnitPriceDto.currency && this.taxIncluded == baseUnitPriceDto.taxIncluded;
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        @NotNull
        public final String getGratuity() {
            return this.gratuity;
        }

        @NotNull
        public final String getPriceDiff() {
            return this.priceDiff;
        }

        @NotNull
        public final String getPriceWithTaxDiff() {
            return this.priceWithTaxDiff;
        }

        @NotNull
        public final String getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        public final String getTax() {
            return this.tax;
        }

        @NotNull
        public final String getTaxDiff() {
            return this.taxDiff;
        }

        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final String getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((((((((((((((this.subtotal.hashCode() * 31) + this.tax.hashCode()) * 31) + this.gratuity.hashCode()) * 31) + this.total.hashCode()) * 31) + this.priceDiff.hashCode()) * 31) + this.taxDiff.hashCode()) * 31) + this.priceWithTaxDiff.hashCode()) * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
        }

        @NotNull
        public String toString() {
            return "BaseUnitPriceDto(subtotal=" + this.subtotal + ", tax=" + this.tax + ", gratuity=" + this.gratuity + ", total=" + this.total + ", priceDiff=" + this.priceDiff + ", taxDiff=" + this.taxDiff + ", priceWithTaxDiff=" + this.priceWithTaxDiff + ", currency=" + this.currency + ", taxIncluded=" + this.taxIncluded + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$DepositDto;", "", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "value", "", "<init>", "(Lcom/disney/wdpro/bookingservices/model/Currency;Ljava/lang/String;)V", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DepositDto {

        @NotNull
        private final Currency currency;

        @NotNull
        private final String value;

        public DepositDto(@NotNull Currency currency, @NotNull String str) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(str, "value");
            this.currency = currency;
            this.value = str;
        }

        public static /* synthetic */ DepositDto copy$default(DepositDto depositDto, Currency currency, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                currency = depositDto.currency;
            }
            if ((i & 2) != 0) {
                str = depositDto.value;
            }
            return depositDto.copy(currency, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final DepositDto copy(@NotNull Currency currency, @NotNull String value) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(value, "value");
            return new DepositDto(currency, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DepositDto)) {
                return false;
            }
            DepositDto depositDto = (DepositDto) other;
            return this.currency == depositDto.currency && Intrinsics.areEqual(this.value, depositDto.value);
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (this.currency.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "DepositDto(currency=" + this.currency + ", value=" + this.value + ")";
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\b456789:;BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0011HÆ\u0003Ji\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u000203HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006<"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto;", "", "customerManagedRelationshipUsage", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$CustomerManagedRelationshipUsageDto;", "wdproMobileTicketBrickAgeGroupLabel", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileTicketBrickAgeGroupLabelDto;", "wdproName", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproNameDto;", "wdproMobileShortName", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileShortNameDto;", "wDPROCartPlusTicketOnly", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WDPROCartPlusTicketOnlyDto;", "wdproMobileName", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileNameDto;", "standardName", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$StandardNameDto;", "wDPROCartPlus", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WDPROCartPlusDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$CustomerManagedRelationshipUsageDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileTicketBrickAgeGroupLabelDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproNameDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileShortNameDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WDPROCartPlusTicketOnlyDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileNameDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$StandardNameDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WDPROCartPlusDto;)V", "getCustomerManagedRelationshipUsage", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$CustomerManagedRelationshipUsageDto;", "getWdproMobileTicketBrickAgeGroupLabel", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileTicketBrickAgeGroupLabelDto;", "getWdproName", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproNameDto;", "getWdproMobileShortName", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileShortNameDto;", "getWDPROCartPlusTicketOnly", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WDPROCartPlusTicketOnlyDto;", "getWdproMobileName", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileNameDto;", "getStandardName", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$StandardNameDto;", "getWDPROCartPlus", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WDPROCartPlusDto;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StandardNameDto", "WdproMobileTicketBrickAgeGroupLabelDto", "WdproMobileShortNameDto", "CustomerManagedRelationshipUsageDto", "WDPROCartPlusTicketOnlyDto", "WdproNameDto", "WdproMobileNameDto", "WDPROCartPlusDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NamesDto {

        @SerializedName("Customer Managed Relationship Usage")
        @Nullable
        private final CustomerManagedRelationshipUsageDto customerManagedRelationshipUsage;

        @Nullable
        private final StandardNameDto standardName;

        @SerializedName("WDPRO Cart Plus")
        @Nullable
        private final WDPROCartPlusDto wDPROCartPlus;

        @SerializedName("WDPRO Cart Plus Ticket Only")
        @Nullable
        private final WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnly;

        @Nullable
        private final WdproMobileNameDto wdproMobileName;

        @Nullable
        private final WdproMobileShortNameDto wdproMobileShortName;

        @Nullable
        private final WdproMobileTicketBrickAgeGroupLabelDto wdproMobileTicketBrickAgeGroupLabel;

        @Nullable
        private final WdproNameDto wdproName;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$CustomerManagedRelationshipUsageDto;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CustomerManagedRelationshipUsageDto {

            @NotNull
            private final String html;

            @NotNull
            private final String text;

            public CustomerManagedRelationshipUsageDto(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "text");
                Intrinsics.checkNotNullParameter(str2, "html");
                this.text = str;
                this.html = str2;
            }

            public static /* synthetic */ CustomerManagedRelationshipUsageDto copy$default(CustomerManagedRelationshipUsageDto customerManagedRelationshipUsageDto, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = customerManagedRelationshipUsageDto.text;
                }
                if ((i & 2) != 0) {
                    str2 = customerManagedRelationshipUsageDto.html;
                }
                return customerManagedRelationshipUsageDto.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final CustomerManagedRelationshipUsageDto copy(@NotNull String text, @NotNull String html) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(html, "html");
                return new CustomerManagedRelationshipUsageDto(text, html);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CustomerManagedRelationshipUsageDto)) {
                    return false;
                }
                CustomerManagedRelationshipUsageDto customerManagedRelationshipUsageDto = (CustomerManagedRelationshipUsageDto) other;
                return Intrinsics.areEqual(this.text, customerManagedRelationshipUsageDto.text) && Intrinsics.areEqual(this.html, customerManagedRelationshipUsageDto.html);
            }

            @NotNull
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.html.hashCode();
            }

            @NotNull
            public String toString() {
                return "CustomerManagedRelationshipUsageDto(text=" + this.text + ", html=" + this.html + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$StandardNameDto;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class StandardNameDto {

            @NotNull
            private final String html;

            @NotNull
            private final String text;

            public StandardNameDto(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "text");
                Intrinsics.checkNotNullParameter(str2, "html");
                this.text = str;
                this.html = str2;
            }

            public static /* synthetic */ StandardNameDto copy$default(StandardNameDto standardNameDto, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = standardNameDto.text;
                }
                if ((i & 2) != 0) {
                    str2 = standardNameDto.html;
                }
                return standardNameDto.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final StandardNameDto copy(@NotNull String text, @NotNull String html) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(html, "html");
                return new StandardNameDto(text, html);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof StandardNameDto)) {
                    return false;
                }
                StandardNameDto standardNameDto = (StandardNameDto) other;
                return Intrinsics.areEqual(this.text, standardNameDto.text) && Intrinsics.areEqual(this.html, standardNameDto.html);
            }

            @NotNull
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.html.hashCode();
            }

            @NotNull
            public String toString() {
                return "StandardNameDto(text=" + this.text + ", html=" + this.html + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WDPROCartPlusDto;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WDPROCartPlusDto {

            @NotNull
            private final String html;

            @NotNull
            private final String text;

            public WDPROCartPlusDto(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "text");
                Intrinsics.checkNotNullParameter(str2, "html");
                this.text = str;
                this.html = str2;
            }

            public static /* synthetic */ WDPROCartPlusDto copy$default(WDPROCartPlusDto wDPROCartPlusDto, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = wDPROCartPlusDto.text;
                }
                if ((i & 2) != 0) {
                    str2 = wDPROCartPlusDto.html;
                }
                return wDPROCartPlusDto.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final WDPROCartPlusDto copy(@NotNull String text, @NotNull String html) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(html, "html");
                return new WDPROCartPlusDto(text, html);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WDPROCartPlusDto)) {
                    return false;
                }
                WDPROCartPlusDto wDPROCartPlusDto = (WDPROCartPlusDto) other;
                return Intrinsics.areEqual(this.text, wDPROCartPlusDto.text) && Intrinsics.areEqual(this.html, wDPROCartPlusDto.html);
            }

            @NotNull
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.html.hashCode();
            }

            @NotNull
            public String toString() {
                return "WDPROCartPlusDto(text=" + this.text + ", html=" + this.html + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WDPROCartPlusTicketOnlyDto;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WDPROCartPlusTicketOnlyDto {

            @NotNull
            private final String html;

            @NotNull
            private final String text;

            public WDPROCartPlusTicketOnlyDto(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "text");
                Intrinsics.checkNotNullParameter(str2, "html");
                this.text = str;
                this.html = str2;
            }

            public static /* synthetic */ WDPROCartPlusTicketOnlyDto copy$default(WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnlyDto, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = wDPROCartPlusTicketOnlyDto.text;
                }
                if ((i & 2) != 0) {
                    str2 = wDPROCartPlusTicketOnlyDto.html;
                }
                return wDPROCartPlusTicketOnlyDto.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final WDPROCartPlusTicketOnlyDto copy(@NotNull String text, @NotNull String html) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(html, "html");
                return new WDPROCartPlusTicketOnlyDto(text, html);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WDPROCartPlusTicketOnlyDto)) {
                    return false;
                }
                WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnlyDto = (WDPROCartPlusTicketOnlyDto) other;
                return Intrinsics.areEqual(this.text, wDPROCartPlusTicketOnlyDto.text) && Intrinsics.areEqual(this.html, wDPROCartPlusTicketOnlyDto.html);
            }

            @NotNull
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.html.hashCode();
            }

            @NotNull
            public String toString() {
                return "WDPROCartPlusTicketOnlyDto(text=" + this.text + ", html=" + this.html + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileNameDto;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WdproMobileNameDto {

            @NotNull
            private final String html;

            @NotNull
            private final String text;

            public WdproMobileNameDto(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "text");
                Intrinsics.checkNotNullParameter(str2, "html");
                this.text = str;
                this.html = str2;
            }

            public static /* synthetic */ WdproMobileNameDto copy$default(WdproMobileNameDto wdproMobileNameDto, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = wdproMobileNameDto.text;
                }
                if ((i & 2) != 0) {
                    str2 = wdproMobileNameDto.html;
                }
                return wdproMobileNameDto.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final WdproMobileNameDto copy(@NotNull String text, @NotNull String html) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(html, "html");
                return new WdproMobileNameDto(text, html);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WdproMobileNameDto)) {
                    return false;
                }
                WdproMobileNameDto wdproMobileNameDto = (WdproMobileNameDto) other;
                return Intrinsics.areEqual(this.text, wdproMobileNameDto.text) && Intrinsics.areEqual(this.html, wdproMobileNameDto.html);
            }

            @NotNull
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.html.hashCode();
            }

            @NotNull
            public String toString() {
                return "WdproMobileNameDto(text=" + this.text + ", html=" + this.html + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileShortNameDto;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WdproMobileShortNameDto {

            @NotNull
            private final String html;

            @NotNull
            private final String text;

            public WdproMobileShortNameDto(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "text");
                Intrinsics.checkNotNullParameter(str2, "html");
                this.text = str;
                this.html = str2;
            }

            public static /* synthetic */ WdproMobileShortNameDto copy$default(WdproMobileShortNameDto wdproMobileShortNameDto, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = wdproMobileShortNameDto.text;
                }
                if ((i & 2) != 0) {
                    str2 = wdproMobileShortNameDto.html;
                }
                return wdproMobileShortNameDto.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final WdproMobileShortNameDto copy(@NotNull String text, @NotNull String html) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(html, "html");
                return new WdproMobileShortNameDto(text, html);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WdproMobileShortNameDto)) {
                    return false;
                }
                WdproMobileShortNameDto wdproMobileShortNameDto = (WdproMobileShortNameDto) other;
                return Intrinsics.areEqual(this.text, wdproMobileShortNameDto.text) && Intrinsics.areEqual(this.html, wdproMobileShortNameDto.html);
            }

            @NotNull
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.html.hashCode();
            }

            @NotNull
            public String toString() {
                return "WdproMobileShortNameDto(text=" + this.text + ", html=" + this.html + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproMobileTicketBrickAgeGroupLabelDto;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WdproMobileTicketBrickAgeGroupLabelDto {

            @NotNull
            private final String html;

            @NotNull
            private final String text;

            public WdproMobileTicketBrickAgeGroupLabelDto(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "text");
                Intrinsics.checkNotNullParameter(str2, "html");
                this.text = str;
                this.html = str2;
            }

            public static /* synthetic */ WdproMobileTicketBrickAgeGroupLabelDto copy$default(WdproMobileTicketBrickAgeGroupLabelDto wdproMobileTicketBrickAgeGroupLabelDto, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = wdproMobileTicketBrickAgeGroupLabelDto.text;
                }
                if ((i & 2) != 0) {
                    str2 = wdproMobileTicketBrickAgeGroupLabelDto.html;
                }
                return wdproMobileTicketBrickAgeGroupLabelDto.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final WdproMobileTicketBrickAgeGroupLabelDto copy(@NotNull String text, @NotNull String html) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(html, "html");
                return new WdproMobileTicketBrickAgeGroupLabelDto(text, html);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WdproMobileTicketBrickAgeGroupLabelDto)) {
                    return false;
                }
                WdproMobileTicketBrickAgeGroupLabelDto wdproMobileTicketBrickAgeGroupLabelDto = (WdproMobileTicketBrickAgeGroupLabelDto) other;
                return Intrinsics.areEqual(this.text, wdproMobileTicketBrickAgeGroupLabelDto.text) && Intrinsics.areEqual(this.html, wdproMobileTicketBrickAgeGroupLabelDto.html);
            }

            @NotNull
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.html.hashCode();
            }

            @NotNull
            public String toString() {
                return "WdproMobileTicketBrickAgeGroupLabelDto(text=" + this.text + ", html=" + this.html + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$NamesDto$WdproNameDto;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WdproNameDto {

            @NotNull
            private final String html;

            @NotNull
            private final String text;

            public WdproNameDto(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "text");
                Intrinsics.checkNotNullParameter(str2, "html");
                this.text = str;
                this.html = str2;
            }

            public static /* synthetic */ WdproNameDto copy$default(WdproNameDto wdproNameDto, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = wdproNameDto.text;
                }
                if ((i & 2) != 0) {
                    str2 = wdproNameDto.html;
                }
                return wdproNameDto.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final WdproNameDto copy(@NotNull String text, @NotNull String html) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(html, "html");
                return new WdproNameDto(text, html);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WdproNameDto)) {
                    return false;
                }
                WdproNameDto wdproNameDto = (WdproNameDto) other;
                return Intrinsics.areEqual(this.text, wdproNameDto.text) && Intrinsics.areEqual(this.html, wdproNameDto.html);
            }

            @NotNull
            public final String getHtml() {
                return this.html;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.html.hashCode();
            }

            @NotNull
            public String toString() {
                return "WdproNameDto(text=" + this.text + ", html=" + this.html + ")";
            }
        }

        public NamesDto(@Nullable CustomerManagedRelationshipUsageDto customerManagedRelationshipUsageDto, @Nullable WdproMobileTicketBrickAgeGroupLabelDto wdproMobileTicketBrickAgeGroupLabelDto, @Nullable WdproNameDto wdproNameDto, @Nullable WdproMobileShortNameDto wdproMobileShortNameDto, @Nullable WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnlyDto, @Nullable WdproMobileNameDto wdproMobileNameDto, @Nullable StandardNameDto standardNameDto, @Nullable WDPROCartPlusDto wDPROCartPlusDto) {
            this.customerManagedRelationshipUsage = customerManagedRelationshipUsageDto;
            this.wdproMobileTicketBrickAgeGroupLabel = wdproMobileTicketBrickAgeGroupLabelDto;
            this.wdproName = wdproNameDto;
            this.wdproMobileShortName = wdproMobileShortNameDto;
            this.wDPROCartPlusTicketOnly = wDPROCartPlusTicketOnlyDto;
            this.wdproMobileName = wdproMobileNameDto;
            this.standardName = standardNameDto;
            this.wDPROCartPlus = wDPROCartPlusDto;
        }

        public static /* synthetic */ NamesDto copy$default(NamesDto namesDto, CustomerManagedRelationshipUsageDto customerManagedRelationshipUsageDto, WdproMobileTicketBrickAgeGroupLabelDto wdproMobileTicketBrickAgeGroupLabelDto, WdproNameDto wdproNameDto, WdproMobileShortNameDto wdproMobileShortNameDto, WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnlyDto, WdproMobileNameDto wdproMobileNameDto, StandardNameDto standardNameDto, WDPROCartPlusDto wDPROCartPlusDto, int i, Object obj) {
            if ((i & 1) != 0) {
                customerManagedRelationshipUsageDto = namesDto.customerManagedRelationshipUsage;
            }
            if ((i & 2) != 0) {
                wdproMobileTicketBrickAgeGroupLabelDto = namesDto.wdproMobileTicketBrickAgeGroupLabel;
            }
            if ((i & 4) != 0) {
                wdproNameDto = namesDto.wdproName;
            }
            if ((i & 8) != 0) {
                wdproMobileShortNameDto = namesDto.wdproMobileShortName;
            }
            if ((i & 16) != 0) {
                wDPROCartPlusTicketOnlyDto = namesDto.wDPROCartPlusTicketOnly;
            }
            if ((i & 32) != 0) {
                wdproMobileNameDto = namesDto.wdproMobileName;
            }
            if ((i & 64) != 0) {
                standardNameDto = namesDto.standardName;
            }
            if ((i & 128) != 0) {
                wDPROCartPlusDto = namesDto.wDPROCartPlus;
            }
            StandardNameDto standardNameDto2 = standardNameDto;
            WDPROCartPlusDto wDPROCartPlusDto2 = wDPROCartPlusDto;
            WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnlyDto2 = wDPROCartPlusTicketOnlyDto;
            WdproMobileNameDto wdproMobileNameDto2 = wdproMobileNameDto;
            return namesDto.copy(customerManagedRelationshipUsageDto, wdproMobileTicketBrickAgeGroupLabelDto, wdproNameDto, wdproMobileShortNameDto, wDPROCartPlusTicketOnlyDto2, wdproMobileNameDto2, standardNameDto2, wDPROCartPlusDto2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CustomerManagedRelationshipUsageDto getCustomerManagedRelationshipUsage() {
            return this.customerManagedRelationshipUsage;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final WdproMobileTicketBrickAgeGroupLabelDto getWdproMobileTicketBrickAgeGroupLabel() {
            return this.wdproMobileTicketBrickAgeGroupLabel;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final WdproNameDto getWdproName() {
            return this.wdproName;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final WdproMobileShortNameDto getWdproMobileShortName() {
            return this.wdproMobileShortName;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final WDPROCartPlusTicketOnlyDto getWDPROCartPlusTicketOnly() {
            return this.wDPROCartPlusTicketOnly;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final WdproMobileNameDto getWdproMobileName() {
            return this.wdproMobileName;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final StandardNameDto getStandardName() {
            return this.standardName;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final WDPROCartPlusDto getWDPROCartPlus() {
            return this.wDPROCartPlus;
        }

        @NotNull
        public final NamesDto copy(@Nullable CustomerManagedRelationshipUsageDto customerManagedRelationshipUsage, @Nullable WdproMobileTicketBrickAgeGroupLabelDto wdproMobileTicketBrickAgeGroupLabel, @Nullable WdproNameDto wdproName, @Nullable WdproMobileShortNameDto wdproMobileShortName, @Nullable WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnly, @Nullable WdproMobileNameDto wdproMobileName, @Nullable StandardNameDto standardName, @Nullable WDPROCartPlusDto wDPROCartPlus) {
            return new NamesDto(customerManagedRelationshipUsage, wdproMobileTicketBrickAgeGroupLabel, wdproName, wdproMobileShortName, wDPROCartPlusTicketOnly, wdproMobileName, standardName, wDPROCartPlus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NamesDto)) {
                return false;
            }
            NamesDto namesDto = (NamesDto) other;
            return Intrinsics.areEqual(this.customerManagedRelationshipUsage, namesDto.customerManagedRelationshipUsage) && Intrinsics.areEqual(this.wdproMobileTicketBrickAgeGroupLabel, namesDto.wdproMobileTicketBrickAgeGroupLabel) && Intrinsics.areEqual(this.wdproName, namesDto.wdproName) && Intrinsics.areEqual(this.wdproMobileShortName, namesDto.wdproMobileShortName) && Intrinsics.areEqual(this.wDPROCartPlusTicketOnly, namesDto.wDPROCartPlusTicketOnly) && Intrinsics.areEqual(this.wdproMobileName, namesDto.wdproMobileName) && Intrinsics.areEqual(this.standardName, namesDto.standardName) && Intrinsics.areEqual(this.wDPROCartPlus, namesDto.wDPROCartPlus);
        }

        @Nullable
        public final CustomerManagedRelationshipUsageDto getCustomerManagedRelationshipUsage() {
            return this.customerManagedRelationshipUsage;
        }

        @Nullable
        public final StandardNameDto getStandardName() {
            return this.standardName;
        }

        @Nullable
        public final WDPROCartPlusDto getWDPROCartPlus() {
            return this.wDPROCartPlus;
        }

        @Nullable
        public final WDPROCartPlusTicketOnlyDto getWDPROCartPlusTicketOnly() {
            return this.wDPROCartPlusTicketOnly;
        }

        @Nullable
        public final WdproMobileNameDto getWdproMobileName() {
            return this.wdproMobileName;
        }

        @Nullable
        public final WdproMobileShortNameDto getWdproMobileShortName() {
            return this.wdproMobileShortName;
        }

        @Nullable
        public final WdproMobileTicketBrickAgeGroupLabelDto getWdproMobileTicketBrickAgeGroupLabel() {
            return this.wdproMobileTicketBrickAgeGroupLabel;
        }

        @Nullable
        public final WdproNameDto getWdproName() {
            return this.wdproName;
        }

        public int hashCode() {
            CustomerManagedRelationshipUsageDto customerManagedRelationshipUsageDto = this.customerManagedRelationshipUsage;
            int iHashCode = (customerManagedRelationshipUsageDto == null ? 0 : customerManagedRelationshipUsageDto.hashCode()) * 31;
            WdproMobileTicketBrickAgeGroupLabelDto wdproMobileTicketBrickAgeGroupLabelDto = this.wdproMobileTicketBrickAgeGroupLabel;
            int iHashCode2 = (iHashCode + (wdproMobileTicketBrickAgeGroupLabelDto == null ? 0 : wdproMobileTicketBrickAgeGroupLabelDto.hashCode())) * 31;
            WdproNameDto wdproNameDto = this.wdproName;
            int iHashCode3 = (iHashCode2 + (wdproNameDto == null ? 0 : wdproNameDto.hashCode())) * 31;
            WdproMobileShortNameDto wdproMobileShortNameDto = this.wdproMobileShortName;
            int iHashCode4 = (iHashCode3 + (wdproMobileShortNameDto == null ? 0 : wdproMobileShortNameDto.hashCode())) * 31;
            WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnlyDto = this.wDPROCartPlusTicketOnly;
            int iHashCode5 = (iHashCode4 + (wDPROCartPlusTicketOnlyDto == null ? 0 : wDPROCartPlusTicketOnlyDto.hashCode())) * 31;
            WdproMobileNameDto wdproMobileNameDto = this.wdproMobileName;
            int iHashCode6 = (iHashCode5 + (wdproMobileNameDto == null ? 0 : wdproMobileNameDto.hashCode())) * 31;
            StandardNameDto standardNameDto = this.standardName;
            int iHashCode7 = (iHashCode6 + (standardNameDto == null ? 0 : standardNameDto.hashCode())) * 31;
            WDPROCartPlusDto wDPROCartPlusDto = this.wDPROCartPlus;
            return iHashCode7 + (wDPROCartPlusDto != null ? wDPROCartPlusDto.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NamesDto(customerManagedRelationshipUsage=" + this.customerManagedRelationshipUsage + ", wdproMobileTicketBrickAgeGroupLabel=" + this.wdproMobileTicketBrickAgeGroupLabel + ", wdproName=" + this.wdproName + ", wdproMobileShortName=" + this.wdproMobileShortName + ", wDPROCartPlusTicketOnly=" + this.wDPROCartPlusTicketOnly + ", wdproMobileName=" + this.wdproMobileName + ", standardName=" + this.standardName + ", wDPROCartPlus=" + this.wDPROCartPlus + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$PricePerMonthDto;", "", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "value", "", "<init>", "(Lcom/disney/wdpro/bookingservices/model/Currency;Ljava/lang/String;)V", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PricePerMonthDto {

        @NotNull
        private final Currency currency;

        @NotNull
        private final String value;

        public PricePerMonthDto(@NotNull Currency currency, @NotNull String str) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(str, "value");
            this.currency = currency;
            this.value = str;
        }

        public static /* synthetic */ PricePerMonthDto copy$default(PricePerMonthDto pricePerMonthDto, Currency currency, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                currency = pricePerMonthDto.currency;
            }
            if ((i & 2) != 0) {
                str = pricePerMonthDto.value;
            }
            return pricePerMonthDto.copy(currency, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final PricePerMonthDto copy(@NotNull Currency currency, @NotNull String value) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(value, "value");
            return new PricePerMonthDto(currency, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PricePerMonthDto)) {
                return false;
            }
            PricePerMonthDto pricePerMonthDto = (PricePerMonthDto) other;
            return this.currency == pricePerMonthDto.currency && Intrinsics.areEqual(this.value, pricePerMonthDto.value);
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (this.currency.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePerMonthDto(currency=" + this.currency + ", value=" + this.value + ")";
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002)*B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData;", "", "unitPrice", "Lcom/disney/wdpro/bookingservices/dto/UnitPriceDto;", "deposit", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$DepositDto;", "pricePerMonth", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$PricePerMonthDto;", "credit", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData$CreditDto;", "ticketValue", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData$TicketValueDto;", "expirationDate", "", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/UnitPriceDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$DepositDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$PricePerMonthDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData$CreditDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData$TicketValueDto;Ljava/lang/String;)V", "getUnitPrice", "()Lcom/disney/wdpro/bookingservices/dto/UnitPriceDto;", "getDeposit", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$DepositDto;", "getPricePerMonth", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$PricePerMonthDto;", "getCredit", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData$CreditDto;", "getTicketValue", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData$TicketValueDto;", "getExpirationDate", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "CreditDto", "TicketValueDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TicketUpgradeData {

        @NotNull
        private final CreditDto credit;

        @NotNull
        private final DepositDto deposit;

        @NotNull
        private final String expirationDate;

        @NotNull
        private final PricePerMonthDto pricePerMonth;

        @NotNull
        private final TicketValueDto ticketValue;

        @NotNull
        private final UnitPriceDto unitPrice;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData$CreditDto;", "", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "value", "", "<init>", "(Lcom/disney/wdpro/bookingservices/model/Currency;Ljava/lang/String;)V", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CreditDto {

            @NotNull
            private final Currency currency;

            @NotNull
            private final String value;

            public CreditDto(@NotNull Currency currency, @NotNull String str) {
                Intrinsics.checkNotNullParameter(currency, "currency");
                Intrinsics.checkNotNullParameter(str, "value");
                this.currency = currency;
                this.value = str;
            }

            public static /* synthetic */ CreditDto copy$default(CreditDto creditDto, Currency currency, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    currency = creditDto.currency;
                }
                if ((i & 2) != 0) {
                    str = creditDto.value;
                }
                return creditDto.copy(currency, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Currency getCurrency() {
                return this.currency;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final CreditDto copy(@NotNull Currency currency, @NotNull String value) {
                Intrinsics.checkNotNullParameter(currency, "currency");
                Intrinsics.checkNotNullParameter(value, "value");
                return new CreditDto(currency, value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CreditDto)) {
                    return false;
                }
                CreditDto creditDto = (CreditDto) other;
                return this.currency == creditDto.currency && Intrinsics.areEqual(this.value, creditDto.value);
            }

            @NotNull
            public final Currency getCurrency() {
                return this.currency;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return (this.currency.hashCode() * 31) + this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "CreditDto(currency=" + this.currency + ", value=" + this.value + ")";
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData$TicketValueDto;", "", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "value", "", "<init>", "(Lcom/disney/wdpro/bookingservices/model/Currency;Ljava/lang/String;)V", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TicketValueDto {

            @NotNull
            private final Currency currency;

            @NotNull
            private final String value;

            public TicketValueDto(@NotNull Currency currency, @NotNull String str) {
                Intrinsics.checkNotNullParameter(currency, "currency");
                Intrinsics.checkNotNullParameter(str, "value");
                this.currency = currency;
                this.value = str;
            }

            public static /* synthetic */ TicketValueDto copy$default(TicketValueDto ticketValueDto, Currency currency, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    currency = ticketValueDto.currency;
                }
                if ((i & 2) != 0) {
                    str = ticketValueDto.value;
                }
                return ticketValueDto.copy(currency, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Currency getCurrency() {
                return this.currency;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final TicketValueDto copy(@NotNull Currency currency, @NotNull String value) {
                Intrinsics.checkNotNullParameter(currency, "currency");
                Intrinsics.checkNotNullParameter(value, "value");
                return new TicketValueDto(currency, value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TicketValueDto)) {
                    return false;
                }
                TicketValueDto ticketValueDto = (TicketValueDto) other;
                return this.currency == ticketValueDto.currency && Intrinsics.areEqual(this.value, ticketValueDto.value);
            }

            @NotNull
            public final Currency getCurrency() {
                return this.currency;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return (this.currency.hashCode() * 31) + this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "TicketValueDto(currency=" + this.currency + ", value=" + this.value + ")";
            }
        }

        public TicketUpgradeData(@NotNull UnitPriceDto unitPriceDto, @NotNull DepositDto depositDto, @NotNull PricePerMonthDto pricePerMonthDto, @NotNull CreditDto creditDto, @NotNull TicketValueDto ticketValueDto, @NotNull String str) {
            Intrinsics.checkNotNullParameter(unitPriceDto, "unitPrice");
            Intrinsics.checkNotNullParameter(depositDto, "deposit");
            Intrinsics.checkNotNullParameter(pricePerMonthDto, "pricePerMonth");
            Intrinsics.checkNotNullParameter(creditDto, "credit");
            Intrinsics.checkNotNullParameter(ticketValueDto, "ticketValue");
            Intrinsics.checkNotNullParameter(str, "expirationDate");
            this.unitPrice = unitPriceDto;
            this.deposit = depositDto;
            this.pricePerMonth = pricePerMonthDto;
            this.credit = creditDto;
            this.ticketValue = ticketValueDto;
            this.expirationDate = str;
        }

        public static /* synthetic */ TicketUpgradeData copy$default(TicketUpgradeData ticketUpgradeData, UnitPriceDto unitPriceDto, DepositDto depositDto, PricePerMonthDto pricePerMonthDto, CreditDto creditDto, TicketValueDto ticketValueDto, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                unitPriceDto = ticketUpgradeData.unitPrice;
            }
            if ((i & 2) != 0) {
                depositDto = ticketUpgradeData.deposit;
            }
            if ((i & 4) != 0) {
                pricePerMonthDto = ticketUpgradeData.pricePerMonth;
            }
            if ((i & 8) != 0) {
                creditDto = ticketUpgradeData.credit;
            }
            if ((i & 16) != 0) {
                ticketValueDto = ticketUpgradeData.ticketValue;
            }
            if ((i & 32) != 0) {
                str = ticketUpgradeData.expirationDate;
            }
            TicketValueDto ticketValueDto2 = ticketValueDto;
            String str2 = str;
            return ticketUpgradeData.copy(unitPriceDto, depositDto, pricePerMonthDto, creditDto, ticketValueDto2, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UnitPriceDto getUnitPrice() {
            return this.unitPrice;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DepositDto getDeposit() {
            return this.deposit;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PricePerMonthDto getPricePerMonth() {
            return this.pricePerMonth;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CreditDto getCredit() {
            return this.credit;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TicketValueDto getTicketValue() {
            return this.ticketValue;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getExpirationDate() {
            return this.expirationDate;
        }

        @NotNull
        public final TicketUpgradeData copy(@NotNull UnitPriceDto unitPrice, @NotNull DepositDto deposit, @NotNull PricePerMonthDto pricePerMonth, @NotNull CreditDto credit, @NotNull TicketValueDto ticketValue, @NotNull String expirationDate) {
            Intrinsics.checkNotNullParameter(unitPrice, "unitPrice");
            Intrinsics.checkNotNullParameter(deposit, "deposit");
            Intrinsics.checkNotNullParameter(pricePerMonth, "pricePerMonth");
            Intrinsics.checkNotNullParameter(credit, "credit");
            Intrinsics.checkNotNullParameter(ticketValue, "ticketValue");
            Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
            return new TicketUpgradeData(unitPrice, deposit, pricePerMonth, credit, ticketValue, expirationDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TicketUpgradeData)) {
                return false;
            }
            TicketUpgradeData ticketUpgradeData = (TicketUpgradeData) other;
            return Intrinsics.areEqual(this.unitPrice, ticketUpgradeData.unitPrice) && Intrinsics.areEqual(this.deposit, ticketUpgradeData.deposit) && Intrinsics.areEqual(this.pricePerMonth, ticketUpgradeData.pricePerMonth) && Intrinsics.areEqual(this.credit, ticketUpgradeData.credit) && Intrinsics.areEqual(this.ticketValue, ticketUpgradeData.ticketValue) && Intrinsics.areEqual(this.expirationDate, ticketUpgradeData.expirationDate);
        }

        @NotNull
        public final CreditDto getCredit() {
            return this.credit;
        }

        @NotNull
        public final DepositDto getDeposit() {
            return this.deposit;
        }

        @NotNull
        public final String getExpirationDate() {
            return this.expirationDate;
        }

        @NotNull
        public final PricePerMonthDto getPricePerMonth() {
            return this.pricePerMonth;
        }

        @NotNull
        public final TicketValueDto getTicketValue() {
            return this.ticketValue;
        }

        @NotNull
        public final UnitPriceDto getUnitPrice() {
            return this.unitPrice;
        }

        public int hashCode() {
            return (((((((((this.unitPrice.hashCode() * 31) + this.deposit.hashCode()) * 31) + this.pricePerMonth.hashCode()) * 31) + this.credit.hashCode()) * 31) + this.ticketValue.hashCode()) * 31) + this.expirationDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "TicketUpgradeData(unitPrice=" + this.unitPrice + ", deposit=" + this.deposit + ", pricePerMonth=" + this.pricePerMonth + ", credit=" + this.credit + ", ticketValue=" + this.ticketValue + ", expirationDate=" + this.expirationDate + ")";
        }
    }

    public AnnualPassDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, @NotNull String str2, int i, boolean z, @NotNull DepositDto depositDto, @NotNull PricePerMonthDto pricePerMonthDto, @Nullable NamesDto namesDto, @NotNull BaseUnitPriceDto baseUnitPriceDto, boolean z2, @Nullable HashMap<String, TicketUpgradeData> map2) {
        Intrinsics.checkNotNullParameter(map, "links");
        Intrinsics.checkNotNullParameter(str, "contextId");
        Intrinsics.checkNotNullParameter(str2, DineConstants.DEEP_LINK_PARAMETER_ID);
        Intrinsics.checkNotNullParameter(depositDto, "deposit");
        Intrinsics.checkNotNullParameter(pricePerMonthDto, "pricePerMonth");
        Intrinsics.checkNotNullParameter(baseUnitPriceDto, "baseUnitPrice");
        this.links = map;
        this.contextId = str;
        this.id = str2;
        this.quantity = i;
        this.paymentPlan = z;
        this.deposit = depositDto;
        this.pricePerMonth = pricePerMonthDto;
        this.names = namesDto;
        this.baseUnitPrice = baseUnitPriceDto;
        this.soCalAffiliation = z2;
        this.ticketUpgradeData = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnnualPassDto copy$default(AnnualPassDto annualPassDto, HashMap map, String str, String str2, int i, boolean z, DepositDto depositDto, PricePerMonthDto pricePerMonthDto, NamesDto namesDto, BaseUnitPriceDto baseUnitPriceDto, boolean z2, HashMap map2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = annualPassDto.links;
        }
        if ((i2 & 2) != 0) {
            str = annualPassDto.contextId;
        }
        if ((i2 & 4) != 0) {
            str2 = annualPassDto.id;
        }
        if ((i2 & 8) != 0) {
            i = annualPassDto.quantity;
        }
        if ((i2 & 16) != 0) {
            z = annualPassDto.paymentPlan;
        }
        if ((i2 & 32) != 0) {
            depositDto = annualPassDto.deposit;
        }
        if ((i2 & 64) != 0) {
            pricePerMonthDto = annualPassDto.pricePerMonth;
        }
        if ((i2 & 128) != 0) {
            namesDto = annualPassDto.names;
        }
        if ((i2 & 256) != 0) {
            baseUnitPriceDto = annualPassDto.baseUnitPrice;
        }
        if ((i2 & 512) != 0) {
            z2 = annualPassDto.soCalAffiliation;
        }
        if ((i2 & 1024) != 0) {
            map2 = annualPassDto.ticketUpgradeData;
        }
        boolean z3 = z2;
        HashMap map3 = map2;
        NamesDto namesDto2 = namesDto;
        BaseUnitPriceDto baseUnitPriceDto2 = baseUnitPriceDto;
        DepositDto depositDto2 = depositDto;
        PricePerMonthDto pricePerMonthDto2 = pricePerMonthDto;
        boolean z4 = z;
        String str3 = str2;
        return annualPassDto.copy(map, str, str3, i, z4, depositDto2, pricePerMonthDto2, namesDto2, baseUnitPriceDto2, z3, map3);
    }

    @NotNull
    public final HashMap<String, LinkDto> component1() {
        return this.links;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getSoCalAffiliation() {
        return this.soCalAffiliation;
    }

    @Nullable
    public final HashMap<String, TicketUpgradeData> component11() {
        return this.ticketUpgradeData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContextId() {
        return this.contextId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPaymentPlan() {
        return this.paymentPlan;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DepositDto getDeposit() {
        return this.deposit;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PricePerMonthDto getPricePerMonth() {
        return this.pricePerMonth;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final NamesDto getNames() {
        return this.names;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BaseUnitPriceDto getBaseUnitPrice() {
        return this.baseUnitPrice;
    }

    @NotNull
    public final AnnualPassDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String contextId, @NotNull String id, int quantity, boolean paymentPlan, @NotNull DepositDto deposit, @NotNull PricePerMonthDto pricePerMonth, @Nullable NamesDto names, @NotNull BaseUnitPriceDto baseUnitPrice, boolean soCalAffiliation, @Nullable HashMap<String, TicketUpgradeData> ticketUpgradeData) {
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(contextId, "contextId");
        Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
        Intrinsics.checkNotNullParameter(deposit, "deposit");
        Intrinsics.checkNotNullParameter(pricePerMonth, "pricePerMonth");
        Intrinsics.checkNotNullParameter(baseUnitPrice, "baseUnitPrice");
        return new AnnualPassDto(links, contextId, id, quantity, paymentPlan, deposit, pricePerMonth, names, baseUnitPrice, soCalAffiliation, ticketUpgradeData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnualPassDto)) {
            return false;
        }
        AnnualPassDto annualPassDto = (AnnualPassDto) other;
        return Intrinsics.areEqual(this.links, annualPassDto.links) && Intrinsics.areEqual(this.contextId, annualPassDto.contextId) && Intrinsics.areEqual(this.id, annualPassDto.id) && this.quantity == annualPassDto.quantity && this.paymentPlan == annualPassDto.paymentPlan && Intrinsics.areEqual(this.deposit, annualPassDto.deposit) && Intrinsics.areEqual(this.pricePerMonth, annualPassDto.pricePerMonth) && Intrinsics.areEqual(this.names, annualPassDto.names) && Intrinsics.areEqual(this.baseUnitPrice, annualPassDto.baseUnitPrice) && this.soCalAffiliation == annualPassDto.soCalAffiliation && Intrinsics.areEqual(this.ticketUpgradeData, annualPassDto.ticketUpgradeData);
    }

    @NotNull
    public final BaseUnitPriceDto getBaseUnitPrice() {
        return this.baseUnitPrice;
    }

    @NotNull
    public final String getContextId() {
        return this.contextId;
    }

    @NotNull
    public final DepositDto getDeposit() {
        return this.deposit;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final HashMap<String, LinkDto> getLinks() {
        return this.links;
    }

    @Nullable
    public final NamesDto getNames() {
        return this.names;
    }

    public final boolean getPaymentPlan() {
        return this.paymentPlan;
    }

    @NotNull
    public final PricePerMonthDto getPricePerMonth() {
        return this.pricePerMonth;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final boolean getSoCalAffiliation() {
        return this.soCalAffiliation;
    }

    @Nullable
    public final HashMap<String, TicketUpgradeData> getTicketUpgradeData() {
        return this.ticketUpgradeData;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.links.hashCode() * 31) + this.contextId.hashCode()) * 31) + this.id.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + Boolean.hashCode(this.paymentPlan)) * 31) + this.deposit.hashCode()) * 31) + this.pricePerMonth.hashCode()) * 31;
        NamesDto namesDto = this.names;
        int iHashCode2 = (((((iHashCode + (namesDto == null ? 0 : namesDto.hashCode())) * 31) + this.baseUnitPrice.hashCode()) * 31) + Boolean.hashCode(this.soCalAffiliation)) * 31;
        HashMap<String, TicketUpgradeData> map = this.ticketUpgradeData;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AnnualPassDto(links=" + this.links + ", contextId=" + this.contextId + ", id=" + this.id + ", quantity=" + this.quantity + ", paymentPlan=" + this.paymentPlan + ", deposit=" + this.deposit + ", pricePerMonth=" + this.pricePerMonth + ", names=" + this.names + ", baseUnitPrice=" + this.baseUnitPrice + ", soCalAffiliation=" + this.soCalAffiliation + ", ticketUpgradeData=" + this.ticketUpgradeData + ")";
    }
}
