package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningQuoteProduct;", "", "productId", "", "productContentId", "price", "", "pricePer", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getPricePer", "getFacilityId", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningQuoteProduct;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningQuoteProduct {

    @Nullable
    private final String facilityId;

    @Nullable
    private final Float price;

    @Nullable
    private final Float pricePer;

    @Nullable
    private final String productContentId;

    @Nullable
    private final String productId;

    public PlanningQuoteProduct(@Nullable String str, @Nullable String str2, @Nullable Float f, @Nullable Float f2, @Nullable String str3) {
        this.productId = str;
        this.productContentId = str2;
        this.price = f;
        this.pricePer = f2;
        this.facilityId = str3;
    }

    public static /* synthetic */ PlanningQuoteProduct copy$default(PlanningQuoteProduct planningQuoteProduct, String str, String str2, Float f, Float f2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningQuoteProduct.productId;
        }
        if ((i & 2) != 0) {
            str2 = planningQuoteProduct.productContentId;
        }
        if ((i & 4) != 0) {
            f = planningQuoteProduct.price;
        }
        if ((i & 8) != 0) {
            f2 = planningQuoteProduct.pricePer;
        }
        if ((i & 16) != 0) {
            str3 = planningQuoteProduct.facilityId;
        }
        String str4 = str3;
        Float f3 = f;
        return planningQuoteProduct.copy(str, str2, f3, f2, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final PlanningQuoteProduct copy(@Nullable String productId, @Nullable String productContentId, @Nullable Float price, @Nullable Float pricePer, @Nullable String facilityId) {
        return new PlanningQuoteProduct(productId, productContentId, price, pricePer, facilityId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningQuoteProduct)) {
            return false;
        }
        PlanningQuoteProduct planningQuoteProduct = (PlanningQuoteProduct) other;
        return Intrinsics.areEqual(this.productId, planningQuoteProduct.productId) && Intrinsics.areEqual(this.productContentId, planningQuoteProduct.productContentId) && Intrinsics.areEqual(this.price, planningQuoteProduct.price) && Intrinsics.areEqual(this.pricePer, planningQuoteProduct.pricePer) && Intrinsics.areEqual(this.facilityId, planningQuoteProduct.facilityId);
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productContentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.price;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.pricePer;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str3 = this.facilityId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningQuoteProduct(productId=" + this.productId + ", productContentId=" + this.productContentId + ", price=" + this.price + ", pricePer=" + this.pricePer + ", facilityId=" + this.facilityId + ")";
    }
}
