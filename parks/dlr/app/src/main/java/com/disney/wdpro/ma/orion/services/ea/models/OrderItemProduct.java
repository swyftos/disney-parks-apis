package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JF\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/OrderItemProduct;", "", "productId", "", "productDisplayName", "productContentId", "pricePer", "", "displayPricePer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getProductDisplayName", "getProductContentId", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayPricePer", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/ea/models/OrderItemProduct;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItemProduct {

    @Nullable
    private final String displayPricePer;

    @Nullable
    private final Float pricePer;

    @NotNull
    private final String productContentId;

    @Nullable
    private final String productDisplayName;

    @NotNull
    private final String productId;

    public OrderItemProduct(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable Float f, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str3, "productContentId");
        this.productId = str;
        this.productDisplayName = str2;
        this.productContentId = str3;
        this.pricePer = f;
        this.displayPricePer = str4;
    }

    public static /* synthetic */ OrderItemProduct copy$default(OrderItemProduct orderItemProduct, String str, String str2, String str3, Float f, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderItemProduct.productId;
        }
        if ((i & 2) != 0) {
            str2 = orderItemProduct.productDisplayName;
        }
        if ((i & 4) != 0) {
            str3 = orderItemProduct.productContentId;
        }
        if ((i & 8) != 0) {
            f = orderItemProduct.pricePer;
        }
        if ((i & 16) != 0) {
            str4 = orderItemProduct.displayPricePer;
        }
        String str5 = str4;
        String str6 = str3;
        return orderItemProduct.copy(str, str2, str6, f, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductDisplayName() {
        return this.productDisplayName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    public final OrderItemProduct copy(@NotNull String productId, @Nullable String productDisplayName, @NotNull String productContentId, @Nullable Float pricePer, @Nullable String displayPricePer) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        return new OrderItemProduct(productId, productDisplayName, productContentId, pricePer, displayPricePer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemProduct)) {
            return false;
        }
        OrderItemProduct orderItemProduct = (OrderItemProduct) other;
        return Intrinsics.areEqual(this.productId, orderItemProduct.productId) && Intrinsics.areEqual(this.productDisplayName, orderItemProduct.productDisplayName) && Intrinsics.areEqual(this.productContentId, orderItemProduct.productContentId) && Intrinsics.areEqual(this.pricePer, orderItemProduct.pricePer) && Intrinsics.areEqual(this.displayPricePer, orderItemProduct.displayPricePer);
    }

    @Nullable
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @Nullable
    public final Float getPricePer() {
        return this.pricePer;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final String getProductDisplayName() {
        return this.productDisplayName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        int iHashCode = this.productId.hashCode() * 31;
        String str = this.productDisplayName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.productContentId.hashCode()) * 31;
        Float f = this.pricePer;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.displayPricePer;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderItemProduct(productId=" + this.productId + ", productDisplayName=" + this.productDisplayName + ", productContentId=" + this.productContentId + ", pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ")";
    }
}
