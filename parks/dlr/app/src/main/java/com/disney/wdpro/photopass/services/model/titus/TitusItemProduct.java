package com.disney.wdpro.photopass.services.model.titus;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusItemProduct;", "", "productId", "", "productContentId", "productType", "productSubtype", "unitPrice", "Lcom/disney/wdpro/photopass/services/model/titus/TitusUnitPrice;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/model/titus/TitusUnitPrice;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getProductType", "getProductSubtype", "getUnitPrice", "()Lcom/disney/wdpro/photopass/services/model/titus/TitusUnitPrice;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusItemProduct {

    @NotNull
    private final String productContentId;

    @NotNull
    private final String productId;

    @Nullable
    private final String productSubtype;

    @Nullable
    private final String productType;

    @NotNull
    private final TitusUnitPrice unitPrice;

    public TitusItemProduct(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull TitusUnitPrice titusUnitPrice) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "productContentId");
        Intrinsics.checkNotNullParameter(titusUnitPrice, "unitPrice");
        this.productId = str;
        this.productContentId = str2;
        this.productType = str3;
        this.productSubtype = str4;
        this.unitPrice = titusUnitPrice;
    }

    public static /* synthetic */ TitusItemProduct copy$default(TitusItemProduct titusItemProduct, String str, String str2, String str3, String str4, TitusUnitPrice titusUnitPrice, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusItemProduct.productId;
        }
        if ((i & 2) != 0) {
            str2 = titusItemProduct.productContentId;
        }
        if ((i & 4) != 0) {
            str3 = titusItemProduct.productType;
        }
        if ((i & 8) != 0) {
            str4 = titusItemProduct.productSubtype;
        }
        if ((i & 16) != 0) {
            titusUnitPrice = titusItemProduct.unitPrice;
        }
        TitusUnitPrice titusUnitPrice2 = titusUnitPrice;
        String str5 = str3;
        return titusItemProduct.copy(str, str2, str5, str4, titusUnitPrice2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductSubtype() {
        return this.productSubtype;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TitusUnitPrice getUnitPrice() {
        return this.unitPrice;
    }

    @NotNull
    public final TitusItemProduct copy(@NotNull String productId, @NotNull String productContentId, @Nullable String productType, @Nullable String productSubtype, @NotNull TitusUnitPrice unitPrice) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(unitPrice, "unitPrice");
        return new TitusItemProduct(productId, productContentId, productType, productSubtype, unitPrice);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusItemProduct)) {
            return false;
        }
        TitusItemProduct titusItemProduct = (TitusItemProduct) other;
        return Intrinsics.areEqual(this.productId, titusItemProduct.productId) && Intrinsics.areEqual(this.productContentId, titusItemProduct.productContentId) && Intrinsics.areEqual(this.productType, titusItemProduct.productType) && Intrinsics.areEqual(this.productSubtype, titusItemProduct.productSubtype) && Intrinsics.areEqual(this.unitPrice, titusItemProduct.unitPrice);
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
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
    public final TitusUnitPrice getUnitPrice() {
        return this.unitPrice;
    }

    public int hashCode() {
        int iHashCode = ((this.productId.hashCode() * 31) + this.productContentId.hashCode()) * 31;
        String str = this.productType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productSubtype;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.unitPrice.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusItemProduct(productId=" + this.productId + ", productContentId=" + this.productContentId + ", productType=" + this.productType + ", productSubtype=" + this.productSubtype + ", unitPrice=" + this.unitPrice + ")";
    }
}
