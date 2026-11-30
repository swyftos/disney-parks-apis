package com.disney.wdpro.bookingservices.model.response;

import com.disney.wdpro.bookingservices.model.Price;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u000256Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u0017\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0085\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00100\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\bHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;", "Ljava/io/Serializable;", "productInstanceId", "", "name", "wdproName", "standardName", "quantity", "", "ticketUpgradeDataMap", "", "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$TicketUpgradeData;", "paymentPlan", "", "deposit", "Lcom/disney/wdpro/bookingservices/model/Price;", "pricePerMonth", "baseUnitPrice", "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$BaseUnitPrice;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;ZLcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$BaseUnitPrice;)V", "getProductInstanceId", "()Ljava/lang/String;", "getName", "getWdproName", "getStandardName", "getQuantity", "()I", "getTicketUpgradeDataMap", "()Ljava/util/Map;", "getPaymentPlan", "()Z", "getDeposit", "()Lcom/disney/wdpro/bookingservices/model/Price;", "getPricePerMonth", "getBaseUnitPrice", "()Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$BaseUnitPrice;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "toString", "BaseUnitPrice", "TicketUpgradeData", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnnualPass implements Serializable {

    @Nullable
    private final BaseUnitPrice baseUnitPrice;

    @Nullable
    private final Price deposit;

    @NotNull
    private final String name;
    private final boolean paymentPlan;

    @Nullable
    private final Price pricePerMonth;

    @NotNull
    private final String productInstanceId;
    private final int quantity;

    @Nullable
    private final String standardName;

    @Nullable
    private final Map<String, TicketUpgradeData> ticketUpgradeDataMap;

    @Nullable
    private final String wdproName;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$BaseUnitPrice;", "Ljava/io/Serializable;", "total", "Lcom/disney/wdpro/bookingservices/model/Price;", "subtotal", "<init>", "(Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;)V", "getTotal", "()Lcom/disney/wdpro/bookingservices/model/Price;", "getSubtotal", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BaseUnitPrice implements Serializable {

        @NotNull
        private final Price subtotal;

        @NotNull
        private final Price total;

        public BaseUnitPrice(@NotNull Price price, @NotNull Price price2) {
            Intrinsics.checkNotNullParameter(price, "total");
            Intrinsics.checkNotNullParameter(price2, "subtotal");
            this.total = price;
            this.subtotal = price2;
        }

        public static /* synthetic */ BaseUnitPrice copy$default(BaseUnitPrice baseUnitPrice, Price price, Price price2, int i, Object obj) {
            if ((i & 1) != 0) {
                price = baseUnitPrice.total;
            }
            if ((i & 2) != 0) {
                price2 = baseUnitPrice.subtotal;
            }
            return baseUnitPrice.copy(price, price2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Price getTotal() {
            return this.total;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Price getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        public final BaseUnitPrice copy(@NotNull Price total, @NotNull Price subtotal) {
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(subtotal, "subtotal");
            return new BaseUnitPrice(total, subtotal);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BaseUnitPrice)) {
                return false;
            }
            BaseUnitPrice baseUnitPrice = (BaseUnitPrice) other;
            return Intrinsics.areEqual(this.total, baseUnitPrice.total) && Intrinsics.areEqual(this.subtotal, baseUnitPrice.subtotal);
        }

        @NotNull
        public final Price getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        public final Price getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (this.total.hashCode() * 31) + this.subtotal.hashCode();
        }

        @NotNull
        public String toString() {
            return "BaseUnitPrice(total=" + this.total + ", subtotal=" + this.subtotal + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$TicketUpgradeData;", "", "unitPrice", "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$TicketUpgradeData$UnitPrice;", "deposit", "Lcom/disney/wdpro/bookingservices/model/Price;", "pricePerMonth", "ticketValue", "expirationDate", "", "<init>", "(Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$TicketUpgradeData$UnitPrice;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Ljava/lang/String;)V", "getUnitPrice", "()Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$TicketUpgradeData$UnitPrice;", "getDeposit", "()Lcom/disney/wdpro/bookingservices/model/Price;", "getPricePerMonth", "getTicketValue", "getExpirationDate", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "UnitPrice", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TicketUpgradeData {

        @NotNull
        private final Price deposit;

        @NotNull
        private final String expirationDate;

        @NotNull
        private final Price pricePerMonth;

        @NotNull
        private final Price ticketValue;

        @NotNull
        private final UnitPrice unitPrice;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$TicketUpgradeData$UnitPrice;", "", "total", "Lcom/disney/wdpro/bookingservices/model/Price;", "subtotal", "<init>", "(Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;)V", "getTotal", "()Lcom/disney/wdpro/bookingservices/model/Price;", "getSubtotal", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnitPrice {

            @NotNull
            private final Price subtotal;

            @NotNull
            private final Price total;

            public UnitPrice(@NotNull Price price, @NotNull Price price2) {
                Intrinsics.checkNotNullParameter(price, "total");
                Intrinsics.checkNotNullParameter(price2, "subtotal");
                this.total = price;
                this.subtotal = price2;
            }

            public static /* synthetic */ UnitPrice copy$default(UnitPrice unitPrice, Price price, Price price2, int i, Object obj) {
                if ((i & 1) != 0) {
                    price = unitPrice.total;
                }
                if ((i & 2) != 0) {
                    price2 = unitPrice.subtotal;
                }
                return unitPrice.copy(price, price2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Price getTotal() {
                return this.total;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Price getSubtotal() {
                return this.subtotal;
            }

            @NotNull
            public final UnitPrice copy(@NotNull Price total, @NotNull Price subtotal) {
                Intrinsics.checkNotNullParameter(total, "total");
                Intrinsics.checkNotNullParameter(subtotal, "subtotal");
                return new UnitPrice(total, subtotal);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UnitPrice)) {
                    return false;
                }
                UnitPrice unitPrice = (UnitPrice) other;
                return Intrinsics.areEqual(this.total, unitPrice.total) && Intrinsics.areEqual(this.subtotal, unitPrice.subtotal);
            }

            @NotNull
            public final Price getSubtotal() {
                return this.subtotal;
            }

            @NotNull
            public final Price getTotal() {
                return this.total;
            }

            public int hashCode() {
                return (this.total.hashCode() * 31) + this.subtotal.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnitPrice(total=" + this.total + ", subtotal=" + this.subtotal + ")";
            }
        }

        public TicketUpgradeData(@NotNull UnitPrice unitPrice, @NotNull Price price, @NotNull Price price2, @NotNull Price price3, @NotNull String str) {
            Intrinsics.checkNotNullParameter(unitPrice, "unitPrice");
            Intrinsics.checkNotNullParameter(price, "deposit");
            Intrinsics.checkNotNullParameter(price2, "pricePerMonth");
            Intrinsics.checkNotNullParameter(price3, "ticketValue");
            Intrinsics.checkNotNullParameter(str, "expirationDate");
            this.unitPrice = unitPrice;
            this.deposit = price;
            this.pricePerMonth = price2;
            this.ticketValue = price3;
            this.expirationDate = str;
        }

        public static /* synthetic */ TicketUpgradeData copy$default(TicketUpgradeData ticketUpgradeData, UnitPrice unitPrice, Price price, Price price2, Price price3, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                unitPrice = ticketUpgradeData.unitPrice;
            }
            if ((i & 2) != 0) {
                price = ticketUpgradeData.deposit;
            }
            if ((i & 4) != 0) {
                price2 = ticketUpgradeData.pricePerMonth;
            }
            if ((i & 8) != 0) {
                price3 = ticketUpgradeData.ticketValue;
            }
            if ((i & 16) != 0) {
                str = ticketUpgradeData.expirationDate;
            }
            String str2 = str;
            Price price4 = price2;
            return ticketUpgradeData.copy(unitPrice, price, price4, price3, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UnitPrice getUnitPrice() {
            return this.unitPrice;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Price getDeposit() {
            return this.deposit;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Price getPricePerMonth() {
            return this.pricePerMonth;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Price getTicketValue() {
            return this.ticketValue;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getExpirationDate() {
            return this.expirationDate;
        }

        @NotNull
        public final TicketUpgradeData copy(@NotNull UnitPrice unitPrice, @NotNull Price deposit, @NotNull Price pricePerMonth, @NotNull Price ticketValue, @NotNull String expirationDate) {
            Intrinsics.checkNotNullParameter(unitPrice, "unitPrice");
            Intrinsics.checkNotNullParameter(deposit, "deposit");
            Intrinsics.checkNotNullParameter(pricePerMonth, "pricePerMonth");
            Intrinsics.checkNotNullParameter(ticketValue, "ticketValue");
            Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
            return new TicketUpgradeData(unitPrice, deposit, pricePerMonth, ticketValue, expirationDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TicketUpgradeData)) {
                return false;
            }
            TicketUpgradeData ticketUpgradeData = (TicketUpgradeData) other;
            return Intrinsics.areEqual(this.unitPrice, ticketUpgradeData.unitPrice) && Intrinsics.areEqual(this.deposit, ticketUpgradeData.deposit) && Intrinsics.areEqual(this.pricePerMonth, ticketUpgradeData.pricePerMonth) && Intrinsics.areEqual(this.ticketValue, ticketUpgradeData.ticketValue) && Intrinsics.areEqual(this.expirationDate, ticketUpgradeData.expirationDate);
        }

        @NotNull
        public final Price getDeposit() {
            return this.deposit;
        }

        @NotNull
        public final String getExpirationDate() {
            return this.expirationDate;
        }

        @NotNull
        public final Price getPricePerMonth() {
            return this.pricePerMonth;
        }

        @NotNull
        public final Price getTicketValue() {
            return this.ticketValue;
        }

        @NotNull
        public final UnitPrice getUnitPrice() {
            return this.unitPrice;
        }

        public int hashCode() {
            return (((((((this.unitPrice.hashCode() * 31) + this.deposit.hashCode()) * 31) + this.pricePerMonth.hashCode()) * 31) + this.ticketValue.hashCode()) * 31) + this.expirationDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "TicketUpgradeData(unitPrice=" + this.unitPrice + ", deposit=" + this.deposit + ", pricePerMonth=" + this.pricePerMonth + ", ticketValue=" + this.ticketValue + ", expirationDate=" + this.expirationDate + ")";
        }
    }

    public AnnualPass(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, int i, @Nullable Map<String, TicketUpgradeData> map, boolean z, @Nullable Price price, @Nullable Price price2, @Nullable BaseUnitPrice baseUnitPrice) {
        Intrinsics.checkNotNullParameter(str, "productInstanceId");
        Intrinsics.checkNotNullParameter(str2, "name");
        this.productInstanceId = str;
        this.name = str2;
        this.wdproName = str3;
        this.standardName = str4;
        this.quantity = i;
        this.ticketUpgradeDataMap = map;
        this.paymentPlan = z;
        this.deposit = price;
        this.pricePerMonth = price2;
        this.baseUnitPrice = baseUnitPrice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnnualPass copy$default(AnnualPass annualPass, String str, String str2, String str3, String str4, int i, Map map, boolean z, Price price, Price price2, BaseUnitPrice baseUnitPrice, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = annualPass.productInstanceId;
        }
        if ((i2 & 2) != 0) {
            str2 = annualPass.name;
        }
        if ((i2 & 4) != 0) {
            str3 = annualPass.wdproName;
        }
        if ((i2 & 8) != 0) {
            str4 = annualPass.standardName;
        }
        if ((i2 & 16) != 0) {
            i = annualPass.quantity;
        }
        if ((i2 & 32) != 0) {
            map = annualPass.ticketUpgradeDataMap;
        }
        if ((i2 & 64) != 0) {
            z = annualPass.paymentPlan;
        }
        if ((i2 & 128) != 0) {
            price = annualPass.deposit;
        }
        if ((i2 & 256) != 0) {
            price2 = annualPass.pricePerMonth;
        }
        if ((i2 & 512) != 0) {
            baseUnitPrice = annualPass.baseUnitPrice;
        }
        Price price3 = price2;
        BaseUnitPrice baseUnitPrice2 = baseUnitPrice;
        boolean z2 = z;
        Price price4 = price;
        int i3 = i;
        Map map2 = map;
        return annualPass.copy(str, str2, str3, str4, i3, map2, z2, price4, price3, baseUnitPrice2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductInstanceId() {
        return this.productInstanceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final BaseUnitPrice getBaseUnitPrice() {
        return this.baseUnitPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWdproName() {
        return this.wdproName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStandardName() {
        return this.standardName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @Nullable
    public final Map<String, TicketUpgradeData> component6() {
        return this.ticketUpgradeDataMap;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPaymentPlan() {
        return this.paymentPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Price getDeposit() {
        return this.deposit;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Price getPricePerMonth() {
        return this.pricePerMonth;
    }

    @NotNull
    public final AnnualPass copy(@NotNull String productInstanceId, @NotNull String name, @Nullable String wdproName, @Nullable String standardName, int quantity, @Nullable Map<String, TicketUpgradeData> ticketUpgradeDataMap, boolean paymentPlan, @Nullable Price deposit, @Nullable Price pricePerMonth, @Nullable BaseUnitPrice baseUnitPrice) {
        Intrinsics.checkNotNullParameter(productInstanceId, "productInstanceId");
        Intrinsics.checkNotNullParameter(name, "name");
        return new AnnualPass(productInstanceId, name, wdproName, standardName, quantity, ticketUpgradeDataMap, paymentPlan, deposit, pricePerMonth, baseUnitPrice);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnualPass)) {
            return false;
        }
        AnnualPass annualPass = (AnnualPass) other;
        return Intrinsics.areEqual(this.productInstanceId, annualPass.productInstanceId) && Intrinsics.areEqual(this.name, annualPass.name) && Intrinsics.areEqual(this.wdproName, annualPass.wdproName) && Intrinsics.areEqual(this.standardName, annualPass.standardName) && this.quantity == annualPass.quantity && Intrinsics.areEqual(this.ticketUpgradeDataMap, annualPass.ticketUpgradeDataMap) && this.paymentPlan == annualPass.paymentPlan && Intrinsics.areEqual(this.deposit, annualPass.deposit) && Intrinsics.areEqual(this.pricePerMonth, annualPass.pricePerMonth) && Intrinsics.areEqual(this.baseUnitPrice, annualPass.baseUnitPrice);
    }

    @Nullable
    public final BaseUnitPrice getBaseUnitPrice() {
        return this.baseUnitPrice;
    }

    @Nullable
    public final Price getDeposit() {
        return this.deposit;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getPaymentPlan() {
        return this.paymentPlan;
    }

    @Nullable
    public final Price getPricePerMonth() {
        return this.pricePerMonth;
    }

    @NotNull
    public final String getProductInstanceId() {
        return this.productInstanceId;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @Nullable
    public final String getStandardName() {
        return this.standardName;
    }

    @Nullable
    public final Map<String, TicketUpgradeData> getTicketUpgradeDataMap() {
        return this.ticketUpgradeDataMap;
    }

    @Nullable
    public final String getWdproName() {
        return this.wdproName;
    }

    public int hashCode() {
        int iHashCode = ((this.productInstanceId.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.wdproName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.standardName;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31;
        Map<String, TicketUpgradeData> map = this.ticketUpgradeDataMap;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + Boolean.hashCode(this.paymentPlan)) * 31;
        Price price = this.deposit;
        int iHashCode5 = (iHashCode4 + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.pricePerMonth;
        int iHashCode6 = (iHashCode5 + (price2 == null ? 0 : price2.hashCode())) * 31;
        BaseUnitPrice baseUnitPrice = this.baseUnitPrice;
        return iHashCode6 + (baseUnitPrice != null ? baseUnitPrice.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AnnualPass(productInstanceId=" + this.productInstanceId + ", name=" + this.name + ", wdproName=" + this.wdproName + ", standardName=" + this.standardName + ", quantity=" + this.quantity + ", ticketUpgradeDataMap=" + this.ticketUpgradeDataMap + ", paymentPlan=" + this.paymentPlan + ", deposit=" + this.deposit + ", pricePerMonth=" + this.pricePerMonth + ", baseUnitPrice=" + this.baseUnitPrice + ")";
    }
}
