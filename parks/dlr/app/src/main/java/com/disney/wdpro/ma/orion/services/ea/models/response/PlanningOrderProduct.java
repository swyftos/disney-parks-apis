package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;", "", "productId", "", "productContentId", "productType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct$ProductType;", "pricePer", "", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct$ProductType;Ljava/lang/Float;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getProductType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct$ProductType;", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getFacilityId", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct$ProductType;Ljava/lang/Float;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;", "equals", "", "other", "hashCode", "", "toString", "ProductType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOrderProduct {

    @Nullable
    private final String facilityId;

    @Nullable
    private final Float pricePer;

    @Nullable
    private final String productContentId;

    @Nullable
    private final String productId;

    @Nullable
    private final ProductType productType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct$ProductType;", "", "<init>", "(Ljava/lang/String;I)V", "ULTIMATE", "INDIVIDUAL", "MULTI_PASS", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ProductType {
        ULTIMATE,
        INDIVIDUAL,
        MULTI_PASS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ProductType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningOrderProduct(@Nullable String str, @Nullable String str2, @Nullable ProductType productType, @Nullable Float f, @Nullable String str3) {
        this.productId = str;
        this.productContentId = str2;
        this.productType = productType;
        this.pricePer = f;
        this.facilityId = str3;
    }

    public static /* synthetic */ PlanningOrderProduct copy$default(PlanningOrderProduct planningOrderProduct, String str, String str2, ProductType productType, Float f, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningOrderProduct.productId;
        }
        if ((i & 2) != 0) {
            str2 = planningOrderProduct.productContentId;
        }
        if ((i & 4) != 0) {
            productType = planningOrderProduct.productType;
        }
        if ((i & 8) != 0) {
            f = planningOrderProduct.pricePer;
        }
        if ((i & 16) != 0) {
            str3 = planningOrderProduct.facilityId;
        }
        String str4 = str3;
        ProductType productType2 = productType;
        return planningOrderProduct.copy(str, str2, productType2, f, str4);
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
    public final ProductType getProductType() {
        return this.productType;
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
    public final PlanningOrderProduct copy(@Nullable String productId, @Nullable String productContentId, @Nullable ProductType productType, @Nullable Float pricePer, @Nullable String facilityId) {
        return new PlanningOrderProduct(productId, productContentId, productType, pricePer, facilityId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOrderProduct)) {
            return false;
        }
        PlanningOrderProduct planningOrderProduct = (PlanningOrderProduct) other;
        return Intrinsics.areEqual(this.productId, planningOrderProduct.productId) && Intrinsics.areEqual(this.productContentId, planningOrderProduct.productContentId) && this.productType == planningOrderProduct.productType && Intrinsics.areEqual(this.pricePer, planningOrderProduct.pricePer) && Intrinsics.areEqual(this.facilityId, planningOrderProduct.facilityId);
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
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

    @Nullable
    public final ProductType getProductType() {
        return this.productType;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productContentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ProductType productType = this.productType;
        int iHashCode3 = (iHashCode2 + (productType == null ? 0 : productType.hashCode())) * 31;
        Float f = this.pricePer;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        String str3 = this.facilityId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOrderProduct(productId=" + this.productId + ", productContentId=" + this.productContentId + ", productType=" + this.productType + ", pricePer=" + this.pricePer + ", facilityId=" + this.facilityId + ")";
    }
}
