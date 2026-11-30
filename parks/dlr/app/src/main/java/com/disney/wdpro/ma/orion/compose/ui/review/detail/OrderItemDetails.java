package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;", "", DistributedTracing.NR_ID_ATTRIBUTE, "", "productId", "productName", "date", "Ljava/time/LocalDate;", "totalPrice", "subTotalPrice", "guestSize", "", "productContentId", "productPricePer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getProductId", "getProductName", "getDate", "()Ljava/time/LocalDate;", "getTotalPrice", "getSubTotalPrice", "getGuestSize", "()I", "getProductContentId", "getProductPricePer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItemDetails {
    public static final int $stable = 8;

    @NotNull
    private final LocalDate date;
    private final int guestSize;

    @NotNull
    private final String id;

    @NotNull
    private final String productContentId;

    @NotNull
    private final String productId;

    @NotNull
    private final String productName;

    @NotNull
    private final String productPricePer;

    @NotNull
    private final String subTotalPrice;

    @NotNull
    private final String totalPrice;

    public OrderItemDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull LocalDate localDate, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(str3, "productName");
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(str4, "totalPrice");
        Intrinsics.checkNotNullParameter(str5, "subTotalPrice");
        Intrinsics.checkNotNullParameter(str6, "productContentId");
        Intrinsics.checkNotNullParameter(str7, "productPricePer");
        this.id = str;
        this.productId = str2;
        this.productName = str3;
        this.date = localDate;
        this.totalPrice = str4;
        this.subTotalPrice = str5;
        this.guestSize = i;
        this.productContentId = str6;
        this.productPricePer = str7;
    }

    public static /* synthetic */ OrderItemDetails copy$default(OrderItemDetails orderItemDetails, String str, String str2, String str3, LocalDate localDate, String str4, String str5, int i, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orderItemDetails.id;
        }
        if ((i2 & 2) != 0) {
            str2 = orderItemDetails.productId;
        }
        if ((i2 & 4) != 0) {
            str3 = orderItemDetails.productName;
        }
        if ((i2 & 8) != 0) {
            localDate = orderItemDetails.date;
        }
        if ((i2 & 16) != 0) {
            str4 = orderItemDetails.totalPrice;
        }
        if ((i2 & 32) != 0) {
            str5 = orderItemDetails.subTotalPrice;
        }
        if ((i2 & 64) != 0) {
            i = orderItemDetails.guestSize;
        }
        if ((i2 & Gestures.TYPE_LONG_PRESS) != 0) {
            str6 = orderItemDetails.productContentId;
        }
        if ((i2 & 256) != 0) {
            str7 = orderItemDetails.productPricePer;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        int i3 = i;
        String str11 = str4;
        String str12 = str3;
        return orderItemDetails.copy(str, str2, str12, localDate, str11, str10, i3, str8, str9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubTotalPrice() {
        return this.subTotalPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getGuestSize() {
        return this.guestSize;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProductPricePer() {
        return this.productPricePer;
    }

    @NotNull
    public final OrderItemDetails copy(@NotNull String id, @NotNull String productId, @NotNull String productName, @NotNull LocalDate date, @NotNull String totalPrice, @NotNull String subTotalPrice, int guestSize, @NotNull String productContentId, @NotNull String productPricePer) {
        Intrinsics.checkNotNullParameter(id, DistributedTracing.NR_ID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(subTotalPrice, "subTotalPrice");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(productPricePer, "productPricePer");
        return new OrderItemDetails(id, productId, productName, date, totalPrice, subTotalPrice, guestSize, productContentId, productPricePer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemDetails)) {
            return false;
        }
        OrderItemDetails orderItemDetails = (OrderItemDetails) other;
        return Intrinsics.areEqual(this.id, orderItemDetails.id) && Intrinsics.areEqual(this.productId, orderItemDetails.productId) && Intrinsics.areEqual(this.productName, orderItemDetails.productName) && Intrinsics.areEqual(this.date, orderItemDetails.date) && Intrinsics.areEqual(this.totalPrice, orderItemDetails.totalPrice) && Intrinsics.areEqual(this.subTotalPrice, orderItemDetails.subTotalPrice) && this.guestSize == orderItemDetails.guestSize && Intrinsics.areEqual(this.productContentId, orderItemDetails.productContentId) && Intrinsics.areEqual(this.productPricePer, orderItemDetails.productPricePer);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    public final int getGuestSize() {
        return this.guestSize;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getProductName() {
        return this.productName;
    }

    @NotNull
    public final String getProductPricePer() {
        return this.productPricePer;
    }

    @NotNull
    public final String getSubTotalPrice() {
        return this.subTotalPrice;
    }

    @NotNull
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.productId.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.date.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.subTotalPrice.hashCode()) * 31) + Integer.hashCode(this.guestSize)) * 31) + this.productContentId.hashCode()) * 31) + this.productPricePer.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderItemDetails(id=" + this.id + ", productId=" + this.productId + ", productName=" + this.productName + ", date=" + this.date + ", totalPrice=" + this.totalPrice + ", subTotalPrice=" + this.subTotalPrice + ", guestSize=" + this.guestSize + ", productContentId=" + this.productContentId + ", productPricePer=" + this.productPricePer + ")";
    }
}
