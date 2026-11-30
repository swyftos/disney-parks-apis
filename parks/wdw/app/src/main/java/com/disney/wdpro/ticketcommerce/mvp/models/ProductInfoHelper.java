package com.disney.wdpro.ticketcommerce.mvp.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003Jk\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0013¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInfoHelper;", "", "productName", "", "validityStartDate", "validityEndDate", "isFlex", "", "productInstanceMap", "", "productInstanceId", "isNonVariablePricing", "isPeachEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Ljava/lang/String;ZZ)V", "getProductName", "()Ljava/lang/String;", "getValidityStartDate", "getValidityEndDate", "()Z", "getProductInstanceMap", "()Ljava/util/Map;", "setProductInstanceMap", "(Ljava/util/Map;)V", "getProductInstanceId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductInfoHelper {
    private final boolean isFlex;
    private final boolean isNonVariablePricing;
    private final boolean isPeachEnabled;

    @NotNull
    private final String productInstanceId;

    @NotNull
    private Map<String, String> productInstanceMap;

    @Nullable
    private final String productName;

    @Nullable
    private final String validityEndDate;

    @Nullable
    private final String validityStartDate;

    public ProductInfoHelper(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, @NotNull Map<String, String> map, @NotNull String str4, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(map, "productInstanceMap");
        Intrinsics.checkNotNullParameter(str4, "productInstanceId");
        this.productName = str;
        this.validityStartDate = str2;
        this.validityEndDate = str3;
        this.isFlex = z;
        this.productInstanceMap = map;
        this.productInstanceId = str4;
        this.isNonVariablePricing = z2;
        this.isPeachEnabled = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductInfoHelper copy$default(ProductInfoHelper productInfoHelper, String str, String str2, String str3, boolean z, Map map, String str4, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productInfoHelper.productName;
        }
        if ((i & 2) != 0) {
            str2 = productInfoHelper.validityStartDate;
        }
        if ((i & 4) != 0) {
            str3 = productInfoHelper.validityEndDate;
        }
        if ((i & 8) != 0) {
            z = productInfoHelper.isFlex;
        }
        if ((i & 16) != 0) {
            map = productInfoHelper.productInstanceMap;
        }
        if ((i & 32) != 0) {
            str4 = productInfoHelper.productInstanceId;
        }
        if ((i & 64) != 0) {
            z2 = productInfoHelper.isNonVariablePricing;
        }
        if ((i & 128) != 0) {
            z3 = productInfoHelper.isPeachEnabled;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        Map map2 = map;
        String str5 = str4;
        return productInfoHelper.copy(str, str2, str3, z, map2, str5, z4, z5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsFlex() {
        return this.isFlex;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.productInstanceMap;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductInstanceId() {
        return this.productInstanceId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsNonVariablePricing() {
        return this.isNonVariablePricing;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsPeachEnabled() {
        return this.isPeachEnabled;
    }

    @NotNull
    public final ProductInfoHelper copy(@Nullable String productName, @Nullable String validityStartDate, @Nullable String validityEndDate, boolean isFlex, @NotNull Map<String, String> productInstanceMap, @NotNull String productInstanceId, boolean isNonVariablePricing, boolean isPeachEnabled) {
        Intrinsics.checkNotNullParameter(productInstanceMap, "productInstanceMap");
        Intrinsics.checkNotNullParameter(productInstanceId, "productInstanceId");
        return new ProductInfoHelper(productName, validityStartDate, validityEndDate, isFlex, productInstanceMap, productInstanceId, isNonVariablePricing, isPeachEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInfoHelper)) {
            return false;
        }
        ProductInfoHelper productInfoHelper = (ProductInfoHelper) other;
        return Intrinsics.areEqual(this.productName, productInfoHelper.productName) && Intrinsics.areEqual(this.validityStartDate, productInfoHelper.validityStartDate) && Intrinsics.areEqual(this.validityEndDate, productInfoHelper.validityEndDate) && this.isFlex == productInfoHelper.isFlex && Intrinsics.areEqual(this.productInstanceMap, productInfoHelper.productInstanceMap) && Intrinsics.areEqual(this.productInstanceId, productInfoHelper.productInstanceId) && this.isNonVariablePricing == productInfoHelper.isNonVariablePricing && this.isPeachEnabled == productInfoHelper.isPeachEnabled;
    }

    @NotNull
    public final String getProductInstanceId() {
        return this.productInstanceId;
    }

    @NotNull
    public final Map<String, String> getProductInstanceMap() {
        return this.productInstanceMap;
    }

    @Nullable
    public final String getProductName() {
        return this.productName;
    }

    @Nullable
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    @Nullable
    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    public int hashCode() {
        String str = this.productName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.validityStartDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.validityEndDate;
        return ((((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.isFlex)) * 31) + this.productInstanceMap.hashCode()) * 31) + this.productInstanceId.hashCode()) * 31) + Boolean.hashCode(this.isNonVariablePricing)) * 31) + Boolean.hashCode(this.isPeachEnabled);
    }

    public final boolean isFlex() {
        return this.isFlex;
    }

    public final boolean isNonVariablePricing() {
        return this.isNonVariablePricing;
    }

    public final boolean isPeachEnabled() {
        return this.isPeachEnabled;
    }

    public final void setProductInstanceMap(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.productInstanceMap = map;
    }

    @NotNull
    public String toString() {
        return "ProductInfoHelper(productName=" + this.productName + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ", isFlex=" + this.isFlex + ", productInstanceMap=" + this.productInstanceMap + ", productInstanceId=" + this.productInstanceId + ", isNonVariablePricing=" + this.isNonVariablePricing + ", isPeachEnabled=" + this.isPeachEnabled + ")";
    }
}
