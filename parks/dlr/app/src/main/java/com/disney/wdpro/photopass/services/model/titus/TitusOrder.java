package com.disney.wdpro.photopass.services.model.titus;

import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bHÆ\u0003J\t\u0010.\u001a\u00020\u0012HÆ\u0003J\u0089\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusOrder;", "", "orderId", "", "orderCreationTime", "lastUpdatedTime", "status", "salesChannel", "bookingSource", "Lcom/disney/wdpro/photopass/services/model/titus/TitusTypeValue;", "items", "", "Lcom/disney/wdpro/photopass/services/model/titus/TitusItem;", "productType", "productSubtype", "payments", "Lcom/disney/wdpro/photopass/services/model/titus/TitusPayment;", "pricing", "Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/model/titus/TitusTypeValue;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;)V", "getOrderId", "()Ljava/lang/String;", "getOrderCreationTime", "getLastUpdatedTime", "getStatus", "getSalesChannel", "getBookingSource", "()Lcom/disney/wdpro/photopass/services/model/titus/TitusTypeValue;", "getItems", "()Ljava/util/List;", "getProductType", "getProductSubtype", "getPayments", "getPricing", "()Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusOrder {

    @NotNull
    private final TitusTypeValue bookingSource;

    @NotNull
    private final List<TitusItem> items;

    @NotNull
    private final String lastUpdatedTime;

    @NotNull
    private final String orderCreationTime;

    @NotNull
    private final String orderId;

    @Nullable
    private final List<TitusPayment> payments;

    @NotNull
    private final TitusPricing pricing;

    @Nullable
    private final String productSubtype;

    @Nullable
    private final String productType;

    @NotNull
    private final String salesChannel;

    @NotNull
    private final String status;

    public TitusOrder(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull TitusTypeValue titusTypeValue, @NotNull List<TitusItem> list, @Nullable String str6, @Nullable String str7, @Nullable List<TitusPayment> list2, @NotNull TitusPricing titusPricing) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "orderCreationTime");
        Intrinsics.checkNotNullParameter(str3, "lastUpdatedTime");
        Intrinsics.checkNotNullParameter(str4, "status");
        Intrinsics.checkNotNullParameter(str5, "salesChannel");
        Intrinsics.checkNotNullParameter(titusTypeValue, "bookingSource");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(titusPricing, "pricing");
        this.orderId = str;
        this.orderCreationTime = str2;
        this.lastUpdatedTime = str3;
        this.status = str4;
        this.salesChannel = str5;
        this.bookingSource = titusTypeValue;
        this.items = list;
        this.productType = str6;
        this.productSubtype = str7;
        this.payments = list2;
        this.pricing = titusPricing;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TitusOrder copy$default(TitusOrder titusOrder, String str, String str2, String str3, String str4, String str5, TitusTypeValue titusTypeValue, List list, String str6, String str7, List list2, TitusPricing titusPricing, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusOrder.orderId;
        }
        if ((i & 2) != 0) {
            str2 = titusOrder.orderCreationTime;
        }
        if ((i & 4) != 0) {
            str3 = titusOrder.lastUpdatedTime;
        }
        if ((i & 8) != 0) {
            str4 = titusOrder.status;
        }
        if ((i & 16) != 0) {
            str5 = titusOrder.salesChannel;
        }
        if ((i & 32) != 0) {
            titusTypeValue = titusOrder.bookingSource;
        }
        if ((i & 64) != 0) {
            list = titusOrder.items;
        }
        if ((i & 128) != 0) {
            str6 = titusOrder.productType;
        }
        if ((i & 256) != 0) {
            str7 = titusOrder.productSubtype;
        }
        if ((i & 512) != 0) {
            list2 = titusOrder.payments;
        }
        if ((i & 1024) != 0) {
            titusPricing = titusOrder.pricing;
        }
        List list3 = list2;
        TitusPricing titusPricing2 = titusPricing;
        String str8 = str6;
        String str9 = str7;
        TitusTypeValue titusTypeValue2 = titusTypeValue;
        List list4 = list;
        String str10 = str5;
        String str11 = str3;
        return titusOrder.copy(str, str2, str11, str4, str10, titusTypeValue2, list4, str8, str9, list3, titusPricing2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final List<TitusPayment> component10() {
        return this.payments;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TitusPricing getPricing() {
        return this.pricing;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderCreationTime() {
        return this.orderCreationTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSalesChannel() {
        return this.salesChannel;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TitusTypeValue getBookingSource() {
        return this.bookingSource;
    }

    @NotNull
    public final List<TitusItem> component7() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProductSubtype() {
        return this.productSubtype;
    }

    @NotNull
    public final TitusOrder copy(@NotNull String orderId, @NotNull String orderCreationTime, @NotNull String lastUpdatedTime, @NotNull String status, @NotNull String salesChannel, @NotNull TitusTypeValue bookingSource, @NotNull List<TitusItem> items, @Nullable String productType, @Nullable String productSubtype, @Nullable List<TitusPayment> payments, @NotNull TitusPricing pricing) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(orderCreationTime, "orderCreationTime");
        Intrinsics.checkNotNullParameter(lastUpdatedTime, "lastUpdatedTime");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(salesChannel, "salesChannel");
        Intrinsics.checkNotNullParameter(bookingSource, "bookingSource");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        return new TitusOrder(orderId, orderCreationTime, lastUpdatedTime, status, salesChannel, bookingSource, items, productType, productSubtype, payments, pricing);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusOrder)) {
            return false;
        }
        TitusOrder titusOrder = (TitusOrder) other;
        return Intrinsics.areEqual(this.orderId, titusOrder.orderId) && Intrinsics.areEqual(this.orderCreationTime, titusOrder.orderCreationTime) && Intrinsics.areEqual(this.lastUpdatedTime, titusOrder.lastUpdatedTime) && Intrinsics.areEqual(this.status, titusOrder.status) && Intrinsics.areEqual(this.salesChannel, titusOrder.salesChannel) && Intrinsics.areEqual(this.bookingSource, titusOrder.bookingSource) && Intrinsics.areEqual(this.items, titusOrder.items) && Intrinsics.areEqual(this.productType, titusOrder.productType) && Intrinsics.areEqual(this.productSubtype, titusOrder.productSubtype) && Intrinsics.areEqual(this.payments, titusOrder.payments) && Intrinsics.areEqual(this.pricing, titusOrder.pricing);
    }

    @NotNull
    public final TitusTypeValue getBookingSource() {
        return this.bookingSource;
    }

    @NotNull
    public final List<TitusItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    @NotNull
    public final String getOrderCreationTime() {
        return this.orderCreationTime;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final List<TitusPayment> getPayments() {
        return this.payments;
    }

    @NotNull
    public final TitusPricing getPricing() {
        return this.pricing;
    }

    @Nullable
    public final String getProductSubtype() {
        return this.productSubtype;
    }

    @Nullable
    public final String getProductType() {
        return this.productType;
    }

    @NotNull
    public final String getSalesChannel() {
        return this.salesChannel;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.orderId.hashCode() * 31) + this.orderCreationTime.hashCode()) * 31) + this.lastUpdatedTime.hashCode()) * 31) + this.status.hashCode()) * 31) + this.salesChannel.hashCode()) * 31) + this.bookingSource.hashCode()) * 31) + this.items.hashCode()) * 31;
        String str = this.productType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productSubtype;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TitusPayment> list = this.payments;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.pricing.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusOrder(orderId=" + this.orderId + ", orderCreationTime=" + this.orderCreationTime + ", lastUpdatedTime=" + this.lastUpdatedTime + ", status=" + this.status + ", salesChannel=" + this.salesChannel + ", bookingSource=" + this.bookingSource + ", items=" + this.items + ", productType=" + this.productType + ", productSubtype=" + this.productSubtype + ", payments=" + this.payments + ", pricing=" + this.pricing + ")";
    }
}
